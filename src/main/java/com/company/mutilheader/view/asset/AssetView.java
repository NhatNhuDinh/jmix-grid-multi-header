package com.company.mutilheader.view.asset;


import com.company.mutilheader.entity.Asset;
import com.company.mutilheader.view.main.MainView;
import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.grid.dataview.GridListDataView;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.data.renderer.Renderer;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.UiComponents;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.model.CollectionContainer;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.model.DataContext;
import io.jmix.flowui.view.StandardView;
import io.jmix.flowui.view.Subscribe;
import io.jmix.flowui.view.Supply;
import io.jmix.flowui.view.Target;
import io.jmix.flowui.view.ViewComponent;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Route(value = "asset-view", layout = MainView.class)
@ViewController(id = "AssetView")
@ViewDescriptor(path = "asset-view.xml")
public class AssetView extends StandardView {

    private final Map<String, Component> fieldCache = new HashMap<>();

    @ViewComponent
    private DataContext dataContext;
    @ViewComponent
    private CollectionContainer<Asset> assetsDc;
    @ViewComponent
    private CollectionLoader<Asset> assetsDl;
    @ViewComponent
    private DataGrid<Asset> assetsDataGrid;
    @ViewComponent
    private TextField searchField;
    @Autowired
    private UiComponents uiComponents;
    @Autowired
    private Notifications notifications;

    private GridListDataView<Asset> dataView;

    @Subscribe
    public void onReady(final ReadyEvent event) {
        generateGridHeaders();
        rebindGrid();
    }

    @Subscribe(id = "assetsDc", target = Target.DATA_CONTAINER)
    public void onAssetsDcCollectionChange(final CollectionContainer.CollectionChangeEvent<Asset> event) {
        rebindGrid();
    }

    @Subscribe("searchField")
    public void onSearchFieldValueChange(
            final AbstractField.ComponentValueChangeEvent<TextField, String> event) {
        applyFilter();
    }

    @Subscribe("addButton")
    public void onAddButtonClick(final ClickEvent<Button> event) {
        Asset asset = dataContext.create(Asset.class);
        asset.setQuantity(1.0);
        asset.setUnitPrice(0.0);
        asset.setOriginalCost(0.0);
        asset.setDepreciationCost(0.0);
        asset.setDepreciationTimeUnit("Tháng");

        assetsDc.getMutableItems().add(asset);
        assetsDataGrid.scrollToEnd();
        assetsDataGrid.select(asset);
    }

    @Subscribe("copyButton")
    public void onCopyButtonClick(final ClickEvent<Button> event) {
        Asset selected = assetsDataGrid.getSingleSelectedItem();
        if (selected == null) {
            notifications.show("Chọn một dòng để sao chép.");
            return;
        }

        Asset copy = dataContext.create(Asset.class);
        copyAssetFields(selected, copy);
        if (copy.getName() != null && !copy.getName().isBlank()) {
            copy.setName(copy.getName() + " - Copy");
        }

        assetsDc.getMutableItems().add(copy);
        assetsDataGrid.scrollToEnd();
        assetsDataGrid.select(copy);
    }

    @Subscribe("removeButton")
    public void onRemoveButtonClick(final ClickEvent<Button> event) {
        Asset selected = assetsDataGrid.getSingleSelectedItem();
        if (selected == null) {
            notifications.show("Chọn một dòng để xóa.");
            return;
        }

        removeAsset(selected);
    }

    @Subscribe("saveButton")
    public void onSaveButtonClick(final ClickEvent<Button> event) {
        if (!dataContext.hasChanges()) {
            notifications.show("Không có thay đổi cần lưu.");
            return;
        }

        dataContext.save();
        clearComponentCache();
        assetsDl.load();
        notifications.show("Đã lưu dữ liệu.");
    }

    @Subscribe("reloadButton")
    public void onReloadButtonClick(final ClickEvent<Button> event) {
        dataContext.clear();
        clearComponentCache();
        assetsDl.load();
        notifications.show("Đã tải lại dữ liệu.");
    }

    @Supply(to = "assetsDataGrid.lineNumber", subject = "renderer")
    private Renderer<Asset> assetsDataGridLineNumberRenderer() {
        return new ComponentRenderer<>(item -> {
            Span span = new Span(String.valueOf(assetsDc.getItemIndex(item) + 1));
            span.addClassName("asset-row-number");
            return span;
        });
    }

    @Supply(to = "assetsDataGrid.assetInfo", subject = "renderer")
    private Renderer<Asset> assetsDataGridAssetInfoRenderer() {
        return new ComponentRenderer<>(item ->
                cachedCell("assetInfo", item, () -> createAssetInfoCell(item)));
    }

    @Supply(to = "assetsDataGrid.quantity", subject = "renderer")
    private Renderer<Asset> assetsDataGridQuantityRenderer() {
        return new ComponentRenderer<>(item ->
                cachedCell("quantity", item,
                        () -> numberField("Số lượng", item.getQuantity(), 1.0, item::setQuantity, item)));
    }

    @Supply(to = "assetsDataGrid.unitPrice", subject = "renderer")
    private Renderer<Asset> assetsDataGridUnitPriceRenderer() {
        return new ComponentRenderer<>(item ->
                cachedCell("unitPrice", item,
                        () -> numberField("Đơn giá", item.getUnitPrice(), 1000.0, item::setUnitPrice, item)));
    }

    @Supply(to = "assetsDataGrid.depreciationPolicy", subject = "renderer")
    private Renderer<Asset> assetsDataGridDepreciationPolicyRenderer() {
        return new ComponentRenderer<>(item ->
                cachedCell("depreciationPolicy", item, () -> createDepreciationPolicyCell(item)));
    }

    @Supply(to = "assetsDataGrid.depreciationValue", subject = "renderer")
    private Renderer<Asset> assetsDataGridDepreciationValueRenderer() {
        return new ComponentRenderer<>(item ->
                cachedCell("depreciationValue", item, () -> createDepreciationValueCell(item)));
    }

    @Supply(to = "assetsDataGrid.depreciationTimeInfo", subject = "renderer")
    private Renderer<Asset> assetsDataGridDepreciationTimeInfoRenderer() {
        return new ComponentRenderer<>(item ->
                cachedCell("depreciationTimeInfo", item, () -> createDepreciationTimeCell(item)));
    }

    @Supply(to = "assetsDataGrid.usageInfo", subject = "renderer")
    private Renderer<Asset> assetsDataGridUsageInfoRenderer() {
        return new ComponentRenderer<>(item ->
                cachedCell("usageInfo", item, () -> createUsageInfoCell(item)));
    }

    @Supply(to = "assetsDataGrid.note", subject = "renderer")
    private Renderer<Asset> assetsDataGridNoteRenderer() {
        return new ComponentRenderer<>(item ->
                cachedCell("note", item,
                        () -> textField("Nhập ghi chú", item.getNote(), item::setNote, item)));
    }

    @Supply(to = "assetsDataGrid.columnAction", subject = "renderer")
    private Renderer<Asset> assetsDataGridColumnActionRenderer() {
        return new ComponentRenderer<>(item -> cachedCell("columnAction", item, () -> {
            Button deleteButton = uiComponents.create(Button.class);
            deleteButton.setIcon(VaadinIcon.TRASH.create());
            deleteButton.getElement().setAttribute("title", "Xóa");
            deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE);
            deleteButton.addClickListener(event -> removeAsset(item));
            return deleteButton;
        }));
    }

    private Component createAssetInfoCell(Asset item) {
        VerticalLayout layout = cellStack();
        layout.add(textField("Tên tài sản", item.getName(), item::setName, item));

        HorizontalLayout subRow = cellRow();
        subRow.add(
                textField("Mã định danh", item.getIdentifierCode(), item::setIdentifierCode, item),
                textField("Tình trạng", item.getStatusText(), item::setStatusText, item)
        );
        layout.add(subRow);

        return layout;
    }

    private Component createDepreciationPolicyCell(Asset item) {
        VerticalLayout layout = cellStack();
        layout.add(
                textField("Phương pháp tính KH", item.getDepreciationMethod(), item::setDepreciationMethod, item),
                textField("Không tính KH", item.getNonDepreciationReason(), item::setNonDepreciationReason, item)
        );

        return layout;
    }

    private Component createDepreciationValueCell(Asset item) {
        VerticalLayout layout = cellStack();
        layout.add(
                numberField("Nguyên giá", item.getOriginalCost(), 1000.0, item::setOriginalCost, item),
                numberField("Giá trị tính KH", item.getDepreciationCost(), 1000.0, item::setDepreciationCost, item)
        );

        return layout;
    }

    private Component createDepreciationTimeCell(Asset item) {
        VerticalLayout layout = cellStack();
        layout.add(
                numberField("Thời gian tính KH", item.getDepreciationTime(), 1.0, item::setDepreciationTime, item),
                textField("Đơn vị tính", item.getDepreciationTimeUnit(), item::setDepreciationTimeUnit, item)
        );

        return layout;
    }

    private Component createUsageInfoCell(Asset item) {
        VerticalLayout layout = cellStack();
        layout.add(
                textField("Bộ phận sử dụng", item.getDepartmentUsing(), item::setDepartmentUsing, item),
                textField("Người sử dụng", item.getUserUsing(), item::setUserUsing, item)
        );

        return layout;
    }

    private TextField textField(String placeholder, String value, Consumer<String> setter, Asset item) {
        TextField field = uiComponents.create(TextField.class);
        field.setPlaceholder(placeholder);
        field.setWidthFull();
        field.addThemeName("small");
        field.addClassName("asset-inline-field");
        field.setClearButtonVisible(true);
        field.setValue(value != null ? value : "");
        field.addValueChangeListener(event -> {
            String nextValue = emptyToNull(event.getValue());
            if (!Objects.equals(emptyToNull(event.getOldValue()), nextValue)) {
                setter.accept(nextValue);
                dataContext.setModified(item, true);
                applyFilter();
            }
        });

        return field;
    }

    private NumberField numberField(String placeholder, Double value, double step, Consumer<Double> setter, Asset item) {
        NumberField field = uiComponents.create(NumberField.class);
        field.setPlaceholder(placeholder);
        field.setWidthFull();
        field.addThemeName("small");
        field.addClassName("asset-inline-field");
        field.setStep(step);
        if (value != null) {
            field.setValue(value);
        }
        field.addValueChangeListener(event -> {
            if (!Objects.equals(event.getOldValue(), event.getValue())) {
                setter.accept(event.getValue());
                dataContext.setModified(item, true);
            }
        });

        return field;
    }

    private VerticalLayout cellStack() {
        VerticalLayout layout = uiComponents.create(VerticalLayout.class);
        layout.setWidthFull();
        layout.setPadding(false);
        layout.setSpacing(false);
        layout.addClassName("asset-cell-stack");

        return layout;
    }

    private HorizontalLayout cellRow() {
        HorizontalLayout layout = uiComponents.create(HorizontalLayout.class);
        layout.setWidthFull();
        layout.setPadding(false);
        layout.setSpacing(false);
        layout.addClassName("asset-cell-row");

        return layout;
    }

    private void generateGridHeaders() {
        setSimpleHeader("lineNumber", "STT");
        setGroupedHeader("assetInfo", "Tài sản", "Mã định danh", "Tình trạng");
        setSimpleHeader("quantity", "Số lượng");
        setSimpleHeader("unitPrice", "Đơn giá");
        setGroupedHeader("depreciationPolicy", "Phương pháp tính KH", "Không tính KH");
        setGroupedHeader("depreciationValue", "Nguyên giá", "Giá trị tính KH");
        setGroupedHeader("depreciationTimeInfo", "Thời gian tính KH", "Đơn vị tính");
        setGroupedHeader("usageInfo", "Bộ phận sử dụng", "Người sử dụng");
        setSimpleHeader("note", "Ghi chú");
        setSimpleHeader("columnAction", "");
    }

    private void setSimpleHeader(String columnKey, String label) {
        Span span = new Span(label);
        span.addClassName("asset-header-single");
        setHeaderComponent(columnKey, span);
    }

    private void setGroupedHeader(String columnKey, String title, String... children) {
        VerticalLayout layout = uiComponents.create(VerticalLayout.class);
        layout.setWidthFull();
        layout.setPadding(false);
        layout.setSpacing(false);
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.addClassName("asset-multi-header");

        Span titleSpan = new Span(title);
        titleSpan.addClassName("asset-header-title");
        layout.add(titleSpan);

        HorizontalLayout childRow = uiComponents.create(HorizontalLayout.class);
        childRow.setWidthFull();
        childRow.setPadding(false);
        childRow.setSpacing(false);
        childRow.addClassName("asset-header-subrow");
        for (String child : children) {
            Span childSpan = new Span(child);
            childSpan.addClassName("asset-header-child");
            childRow.add(childSpan);
            childRow.setFlexGrow(1, childSpan);
        }
        layout.add(childRow);

        setHeaderComponent(columnKey, layout);
    }

    private void setHeaderComponent(String columnKey, Component component) {
        Grid.Column<Asset> column = assetsDataGrid.getColumnByKey(columnKey);
        if (column == null) {
            return;
        }

        HeaderRow headerRow = assetsDataGrid.getDefaultHeaderRow();
        HeaderRow.HeaderCell headerCell = headerRow.getCell(column);
        headerCell.setComponent(component);
    }

    private void rebindGrid() {
        dataView = assetsDataGrid.setItems(new ArrayList<>(assetsDc.getItems()));
        applyFilter();
    }

    private void applyFilter() {
        if (dataView == null) {
            return;
        }

        String value = searchField != null ? searchField.getValue() : null;
        if (value == null || value.isBlank()) {
            dataView.removeFilters();
            return;
        }

        String lower = value.trim().toLowerCase(Locale.ROOT);
        dataView.setFilter(item -> contains(item.getName(), lower)
                || contains(item.getIdentifierCode(), lower)
                || contains(item.getStatusText(), lower)
                || contains(item.getDepartmentUsing(), lower)
                || contains(item.getUserUsing(), lower)
                || contains(item.getNote(), lower));
    }

    private boolean contains(String value, String lowerSearchText) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(lowerSearchText);
    }

    private void removeAsset(Asset asset) {
        dataContext.remove(asset);
        assetsDc.getMutableItems().remove(asset);
        removeComponentCache(asset);
    }

    private Component cachedCell(String columnKey, Asset item, Supplier<Component> componentFactory) {
        String cacheKey = generateCacheKey(columnKey, item);
        Component cachedComponent = fieldCache.get(cacheKey);
        if (cachedComponent != null) {
            return cachedComponent;
        }

        Component component = componentFactory.get();
        fieldCache.put(cacheKey, component);
        return component;
    }

    private String generateCacheKey(String columnKey, Asset item) {
        Object itemKey = item.getId() != null ? item.getId() : System.identityHashCode(item);
        return columnKey + ":" + itemKey;
    }

    private void removeComponentCache(Asset item) {
        String itemKey = item.getId() != null ? item.getId().toString() : String.valueOf(System.identityHashCode(item));
        fieldCache.keySet().removeIf(cacheKey -> cacheKey.endsWith(":" + itemKey));
    }

    private void clearComponentCache() {
        fieldCache.clear();
    }

    private void copyAssetFields(Asset source, Asset target) {
        target.setName(source.getName());
        target.setIdentifierCode(source.getIdentifierCode());
        target.setStatusText(source.getStatusText());
        target.setQuantity(source.getQuantity());
        target.setUnitPrice(source.getUnitPrice());
        target.setDepreciationMethod(source.getDepreciationMethod());
        target.setNonDepreciationReason(source.getNonDepreciationReason());
        target.setOriginalCost(source.getOriginalCost());
        target.setDepreciationCost(source.getDepreciationCost());
        target.setDepreciationTime(source.getDepreciationTime());
        target.setDepreciationTimeUnit(source.getDepreciationTimeUnit());
        target.setDepartmentUsing(source.getDepartmentUsing());
        target.setUserUsing(source.getUserUsing());
        target.setNote(source.getNote());
    }

    private String emptyToNull(String value) {
        return value == null || value.isBlank() ? null : value;
    }
}
