package com.amazonaws.services.s3.model.inventory;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class InventoryFormat extends Enum {
    private static final InventoryFormat[] $VALUES;
    public static final enum InventoryFormat CSV;
    private final String format;

    static {
        InventoryFormat.CSV = new InventoryFormat("CSV", 0, "CSV");
        InventoryFormat.$VALUES = new InventoryFormat[]{InventoryFormat.CSV};
    }

    private InventoryFormat(String s, int v, String s1) {
        super(s, v);
        this.format = s1;
    }

    @Override
    public String toString() {
        return this.format;
    }

    public static InventoryFormat valueOf(String s) {
        return (InventoryFormat)Enum.valueOf(InventoryFormat.class, s);
    }

    public static InventoryFormat[] values() {
    }
}

