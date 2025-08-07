package com.amazonaws.services.s3.model.inventory;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class InventoryOptionalField extends Enum {
    private static final InventoryOptionalField[] $VALUES;
    public static final enum InventoryOptionalField ETag;
    public static final enum InventoryOptionalField IsMultipartUploaded;
    public static final enum InventoryOptionalField LastModifiedDate;
    public static final enum InventoryOptionalField ReplicationStatus;
    public static final enum InventoryOptionalField Size;
    public static final enum InventoryOptionalField StorageClass;
    private final String field;

    static {
    }

    private InventoryOptionalField(String s, int v, String s1) {
    }

    @Override
    public String toString() {
        return this.field;
    }

    public static InventoryOptionalField valueOf(String s) {
    }

    public static InventoryOptionalField[] values() {
    }
}

