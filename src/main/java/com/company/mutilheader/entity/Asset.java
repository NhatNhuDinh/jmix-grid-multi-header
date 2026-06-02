package com.company.mutilheader.entity;

import io.jmix.core.annotation.DeletedBy;
import io.jmix.core.annotation.DeletedDate;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.OffsetDateTime;
import java.util.UUID;

@JmixEntity
@Table(name = "ASSET")
@Entity
public class Asset {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @Column(name = "VERSION", nullable = false)
    @Version
    private Integer version;

    @InstanceName
    @Column(name = "NAME")
    private String name;

    @Column(name = "IDENTIFIER_CODE", length = 100)
    private String identifierCode;

    @JoinColumn(name = "CATEGORY_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private AssetCategory category;

    @JoinColumn(name = "CONDITION_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private AssetCondition condition;

    @Column(name = "QUANTITY")
    private Double quantity;

    @Column(name = "UNIT_PRICE")
    private Double unitPrice;

    @JoinColumn(name = "DEPRECIATION_METHOD_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private DepreciationMethod depreciationMethod;

    @JoinColumn(name = "DEPRECIATION_SKIP_REASON_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private DepreciationSkipReason depreciationSkipReason;

    @Column(name = "ORIGINAL_COST")
    private Double originalCost;

    @Column(name = "DEPRECIATION_COST")
    private Double depreciationCost;

    @Column(name = "DEPRECIATION_TIME")
    private Double depreciationTime;

    @JoinColumn(name = "DEPRECIATION_TIME_UNIT_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private DepreciationTimeUnit depreciationTimeUnit;

    @JoinColumn(name = "DEPARTMENT_USING_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Department departmentUsing;

    @JoinColumn(name = "EMPLOYEE_USING_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Employee employeeUsing;

    @Column(name = "NOTE", length = 1000)
    private String note;

    @CreatedBy
    @Column(name = "CREATED_BY")
    private String createdBy;

    @CreatedDate
    @Column(name = "CREATED_DATE")
    private OffsetDateTime createdDate;

    @LastModifiedBy
    @Column(name = "LAST_MODIFIED_BY")
    private String lastModifiedBy;

    @LastModifiedDate
    @Column(name = "LAST_MODIFIED_DATE")
    private OffsetDateTime lastModifiedDate;

    @DeletedBy
    @Column(name = "DELETED_BY")
    private String deletedBy;

    @DeletedDate
    @Column(name = "DELETED_DATE")
    private OffsetDateTime deletedDate;

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Employee getEmployeeUsing() {
        return employeeUsing;
    }

    public void setEmployeeUsing(Employee employeeUsing) {
        this.employeeUsing = employeeUsing;
    }

    public Department getDepartmentUsing() {
        return departmentUsing;
    }

    public void setDepartmentUsing(Department departmentUsing) {
        this.departmentUsing = departmentUsing;
    }

    public DepreciationTimeUnit getDepreciationTimeUnit() {
        return depreciationTimeUnit;
    }

    public void setDepreciationTimeUnit(DepreciationTimeUnit depreciationTimeUnit) {
        this.depreciationTimeUnit = depreciationTimeUnit;
    }

    public Double getDepreciationTime() {
        return depreciationTime;
    }

    public void setDepreciationTime(Double depreciationTime) {
        this.depreciationTime = depreciationTime;
    }

    public Double getDepreciationCost() {
        return depreciationCost;
    }

    public void setDepreciationCost(Double depreciationCost) {
        this.depreciationCost = depreciationCost;
    }

    public Double getOriginalCost() {
        return originalCost;
    }

    public void setOriginalCost(Double originalCost) {
        this.originalCost = originalCost;
    }

    public DepreciationSkipReason getDepreciationSkipReason() {
        return depreciationSkipReason;
    }

    public void setDepreciationSkipReason(DepreciationSkipReason depreciationSkipReason) {
        this.depreciationSkipReason = depreciationSkipReason;
    }

    public DepreciationMethod getDepreciationMethod() {
        return depreciationMethod;
    }

    public void setDepreciationMethod(DepreciationMethod depreciationMethod) {
        this.depreciationMethod = depreciationMethod;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public AssetCondition getCondition() {
        return condition;
    }

    public void setCondition(AssetCondition condition) {
        this.condition = condition;
    }

    public AssetCategory getCategory() {
        return category;
    }

    public void setCategory(AssetCategory category) {
        this.category = category;
    }

    public String getIdentifierCode() {
        return identifierCode;
    }

    public void setIdentifierCode(String identifierCode) {
        this.identifierCode = identifierCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public OffsetDateTime getDeletedDate() {
        return deletedDate;
    }

    public void setDeletedDate(OffsetDateTime deletedDate) {
        this.deletedDate = deletedDate;
    }

    public String getDeletedBy() {
        return deletedBy;
    }

    public void setDeletedBy(String deletedBy) {
        this.deletedBy = deletedBy;
    }

    public OffsetDateTime getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(OffsetDateTime lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public OffsetDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(OffsetDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}
