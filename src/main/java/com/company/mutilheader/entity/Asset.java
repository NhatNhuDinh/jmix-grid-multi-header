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

    @Column(name = "STATUS_TEXT", length = 100)
    private String statusText;

    @Column(name = "QUANTITY")
    private Double quantity;

    @Column(name = "UNIT_PRICE")
    private Double unitPrice;

    @Column(name = "DEPRECIATION_METHOD")
    private String depreciationMethod;

    @Column(name = "NON_DEPRECIATION_REASON")
    private String nonDepreciationReason;

    @Column(name = "ORIGINAL_COST")
    private Double originalCost;

    @Column(name = "DEPRECIATION_COST")
    private Double depreciationCost;

    @Column(name = "DEPRECIATION_TIME")
    private Double depreciationTime;

    @Column(name = "DEPRECIATION_TIME_UNIT", length = 50)
    private String depreciationTimeUnit;

    @Column(name = "DEPARTMENT_USING")
    private String departmentUsing;

    @Column(name = "USER_USING")
    private String userUsing;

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

    public String getUserUsing() {
        return userUsing;
    }

    public void setUserUsing(String userUsing) {
        this.userUsing = userUsing;
    }

    public String getDepartmentUsing() {
        return departmentUsing;
    }

    public void setDepartmentUsing(String departmentUsing) {
        this.departmentUsing = departmentUsing;
    }

    public String getDepreciationTimeUnit() {
        return depreciationTimeUnit;
    }

    public void setDepreciationTimeUnit(String depreciationTimeUnit) {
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

    public String getNonDepreciationReason() {
        return nonDepreciationReason;
    }

    public void setNonDepreciationReason(String nonDepreciationReason) {
        this.nonDepreciationReason = nonDepreciationReason;
    }

    public String getDepreciationMethod() {
        return depreciationMethod;
    }

    public void setDepreciationMethod(String depreciationMethod) {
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

    public String getStatusText() {
        return statusText;
    }

    public void setStatusText(String statusText) {
        this.statusText = statusText;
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
