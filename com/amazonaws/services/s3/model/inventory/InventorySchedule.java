package com.amazonaws.services.s3.model.inventory;

import java.io.Serializable;

public class InventorySchedule implements Serializable {
    private String frequency;

    public String getFrequency() {
    }

    public void setFrequency(InventoryFrequency inventoryFrequency0) {
        this.setFrequency((inventoryFrequency0 == null ? ((String)0) : inventoryFrequency0.toString()));
    }

    public void setFrequency(String s) {
    }

    public InventorySchedule withFrequency(InventoryFrequency inventoryFrequency0) {
    }

    public InventorySchedule withFrequency(String s) {
    }
}

