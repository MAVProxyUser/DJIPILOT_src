package com.amazonaws.services.s3.model.inventory;

import java.io.Serializable;

public class InventoryFilter implements Serializable {
    private InventoryFilterPredicate predicate;

    public InventoryFilter() {
    }

    public InventoryFilter(InventoryFilterPredicate inventoryFilterPredicate0) {
    }

    public InventoryFilterPredicate getPredicate() {
        return this.predicate;
    }

    public void setPredicate(InventoryFilterPredicate inventoryFilterPredicate0) {
        this.predicate = inventoryFilterPredicate0;
    }

    public InventoryFilter withPredicate(InventoryFilterPredicate inventoryFilterPredicate0) {
    }
}

