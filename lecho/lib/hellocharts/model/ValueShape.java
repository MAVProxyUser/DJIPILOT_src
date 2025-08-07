package lecho.lib.hellocharts.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ValueShape extends Enum {
    public static final enum ValueShape CIRCLE;
    public static final enum ValueShape DIAMOND;
    public static final enum ValueShape SQUARE;
    private static final ValueShape[] nGI;

    static {
    }

    private ValueShape(String s, int v) {
    }

    public static ValueShape valueOf(String s) {
    }

    public static ValueShape[] values() {
    }
}

