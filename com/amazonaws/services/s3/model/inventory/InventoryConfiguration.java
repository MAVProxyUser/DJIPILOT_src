package com.amazonaws.services.s3.model.inventory;

import java.io.Serializable;
import java.util.List;

public class InventoryConfiguration implements Serializable {
    private InventoryDestination destination;
    private String id;
    private String includedObjectVersions;
    private InventoryFilter inventoryFilter;
    private Boolean isEnabled;
    private List optionalFields;
    private InventorySchedule schedule;

    public void addOptionalField(InventoryOptionalField inventoryOptionalField0) {
    }

    public void addOptionalField(String s) {
    }

    public InventoryDestination getDestination() {
    }

    public String getId() {
    }

    public String getIncludedObjectVersions() {
    }

    public InventoryFilter getInventoryFilter() {
    }

    public List getOptionalFields() {
    }

    public InventorySchedule getSchedule() {
        return this.schedule;
    }

    public Boolean isEnabled() {
    }

    public void setDestination(InventoryDestination inventoryDestination0) {
    }

    public void setEnabled(Boolean boolean0) {
    }

    public void setId(String s) {
    }

    public void setIncludedObjectVersions(InventoryIncludedObjectVersions inventoryIncludedObjectVersions0) {
    }

    public void setIncludedObjectVersions(String s) {
    }

    public void setInventoryFilter(InventoryFilter inventoryFilter0) {
    }

    public void setOptionalFields(List list0) {
    }

    public void setSchedule(InventorySchedule inventorySchedule0) {
        this.schedule = inventorySchedule0;
    }

    public InventoryConfiguration withDestination(InventoryDestination inventoryDestination0) {
    }

    public InventoryConfiguration withEnabled(Boolean boolean0) {
    }

    public InventoryConfiguration withFilter(InventoryFilter inventoryFilter0) {
    }

    public InventoryConfiguration withId(String s) {
    }

    public InventoryConfiguration withIncludedObjectVersions(InventoryIncludedObjectVersions inventoryIncludedObjectVersions0) {
    }

    public InventoryConfiguration withIncludedObjectVersions(String s) {
    }

    public InventoryConfiguration withOptionalFields(List list0) {
    }

    public InventoryConfiguration withSchedule(InventorySchedule inventorySchedule0) {
        this.setSchedule(inventorySchedule0);
        return this;
    }
}

