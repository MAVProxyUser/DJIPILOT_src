package com.facebook.stetho.inspector.network;

import com.facebook.stetho.inspector.protocol.module.Page.ResourceType;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PrettyPrinterDisplayType extends Enum {
    private static final PrettyPrinterDisplayType[] $VALUES;
    public static final enum PrettyPrinterDisplayType HTML;
    public static final enum PrettyPrinterDisplayType JSON;
    public static final enum PrettyPrinterDisplayType TEXT;
    private final ResourceType mResourceType;

    static {
    }

    private PrettyPrinterDisplayType(String s, int v, ResourceType page$ResourceType0) {
    }

    public ResourceType getResourceType() {
        return this.mResourceType;
    }

    public static PrettyPrinterDisplayType valueOf(String s) {
    }

    public static PrettyPrinterDisplayType[] values() {
        return (PrettyPrinterDisplayType[])PrettyPrinterDisplayType.$VALUES.clone();
    }
}

