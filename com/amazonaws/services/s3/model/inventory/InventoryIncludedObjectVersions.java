package com.amazonaws.services.s3.model.inventory;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class InventoryIncludedObjectVersions extends Enum {
    private static final InventoryIncludedObjectVersions[] $VALUES;
    public static final enum InventoryIncludedObjectVersions All;
    public static final enum InventoryIncludedObjectVersions Current;
    private final String name;

    static {
        InventoryIncludedObjectVersions.All = new InventoryIncludedObjectVersions("All", 0, "All");
        InventoryIncludedObjectVersions.Current = new InventoryIncludedObjectVersions("Current", 1, "Current");
        InventoryIncludedObjectVersions.$VALUES = new InventoryIncludedObjectVersions[]{InventoryIncludedObjectVersions.All, InventoryIncludedObjectVersions.Current};
    }

    private InventoryIncludedObjectVersions(String s, int v, String s1) {
    }

    @Override
    public String toString() {
    }

    public static InventoryIncludedObjectVersions valueOf(String s) {
    }

    public static InventoryIncludedObjectVersions[] values() {
    }
}

