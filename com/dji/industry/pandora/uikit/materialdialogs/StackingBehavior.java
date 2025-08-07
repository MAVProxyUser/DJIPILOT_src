package com.dji.industry.pandora.uikit.materialdialogs;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class StackingBehavior extends Enum {
    public static final enum StackingBehavior ADAPTIVE;
    public static final enum StackingBehavior ALWAYS;
    public static final enum StackingBehavior NEVER;
    private static final StackingBehavior[] ckL;

    static {
    }

    private StackingBehavior(String s, int v) {
    }

    public static StackingBehavior valueOf(String s) {
        return (StackingBehavior)Enum.valueOf(StackingBehavior.class, s);
    }

    public static StackingBehavior[] values() {
    }
}

