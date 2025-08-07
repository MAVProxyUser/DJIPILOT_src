package com.dji.industry.pandora.uikit.materialdialogs;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DialogAction extends Enum {
    public static final enum DialogAction NEGATIVE;
    public static final enum DialogAction NEUTRAL;
    public static final enum DialogAction POSITIVE;
    private static final DialogAction[] ciE;

    static {
    }

    private DialogAction(String s, int v) {
    }

    public static DialogAction valueOf(String s) {
        return (DialogAction)Enum.valueOf(DialogAction.class, s);
    }

    public static DialogAction[] values() {
    }
}

