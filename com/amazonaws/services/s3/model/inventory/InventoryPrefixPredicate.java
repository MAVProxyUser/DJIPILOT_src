package com.amazonaws.services.s3.model.inventory;

public final class InventoryPrefixPredicate extends InventoryFilterPredicate {
    private final String prefix;

    public InventoryPrefixPredicate(String s) {
    }

    @Override  // com.amazonaws.services.s3.model.inventory.InventoryFilterPredicate
    public void accept(InventoryPredicateVisitor inventoryPredicateVisitor0) {
    }

    public String getPrefix() {
        return this.prefix;
    }
}

