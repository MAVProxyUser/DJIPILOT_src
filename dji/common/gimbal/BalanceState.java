package dji.common.gimbal;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BalanceState extends Enum {
    private static final BalanceState[] $VALUES;
    public static final enum BalanceState BALANCED;
    public static final enum BalanceState TILTING_LEFT;
    public static final enum BalanceState TILTING_RIGHT;
    public static final enum BalanceState UNKNOWN;

    static {
    }

    private BalanceState(String s, int v) {
    }

    public static BalanceState valueOf(String s) {
    }

    public static BalanceState[] values() {
    }
}

