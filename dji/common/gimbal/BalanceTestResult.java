package dji.common.gimbal;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BalanceTestResult extends Enum {
    private static final BalanceTestResult[] $VALUES;
    public static final enum BalanceTestResult FAIL;
    public static final enum BalanceTestResult MARGINAL;
    public static final enum BalanceTestResult PASS;
    public static final enum BalanceTestResult UNKNOWN;

    static {
    }

    private BalanceTestResult(String s, int v) {
        super(s, v);
    }

    public static BalanceTestResult valueOf(String s) {
    }

    public static BalanceTestResult[] values() {
    }
}

