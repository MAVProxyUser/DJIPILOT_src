package dji.common.flightcontroller.accesslocker;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FormattingProgressState extends Enum {
    private static final FormattingProgressState[] $VALUES;
    public static final enum FormattingProgressState FAILURE;
    public static final enum FormattingProgressState FORMATTING;
    public static final enum FormattingProgressState NONE;
    public static final enum FormattingProgressState SUCCESSFUL;
    private final int data;

    static {
    }

    private FormattingProgressState(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.data == v;
    }

    public static FormattingProgressState find(int v) {
    }

    public int value() {
    }

    public static FormattingProgressState valueOf(String s) {
    }

    public static FormattingProgressState[] values() {
        return (FormattingProgressState[])FormattingProgressState.$VALUES.clone();
    }
}

