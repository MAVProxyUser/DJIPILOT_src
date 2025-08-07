package dji.common.gimbal.XPortState;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BalanceDetectionProgressStatus extends Enum {
    private static final BalanceDetectionProgressStatus[] $VALUES;
    public static final enum BalanceDetectionProgressStatus ERROR;
    public static final enum BalanceDetectionProgressStatus FINISHED;
    public static final enum BalanceDetectionProgressStatus IN_PROCESS;
    public static final enum BalanceDetectionProgressStatus UNKNOWN;
    private final int data;

    static {
    }

    private BalanceDetectionProgressStatus(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static BalanceDetectionProgressStatus find(int v) {
        BalanceDetectionProgressStatus balanceDetectionProgressStatus0 = BalanceDetectionProgressStatus.UNKNOWN;
        BalanceDetectionProgressStatus[] arr_balanceDetectionProgressStatus = BalanceDetectionProgressStatus.values();
        for(int v1 = 0; v1 < arr_balanceDetectionProgressStatus.length; ++v1) {
            BalanceDetectionProgressStatus balanceDetectionProgressStatus1 = arr_balanceDetectionProgressStatus[v1];
            if(balanceDetectionProgressStatus1._equals(v)) {
                return balanceDetectionProgressStatus1;
            }
        }
        return balanceDetectionProgressStatus0;
    }

    public int value() {
    }

    public static BalanceDetectionProgressStatus valueOf(String s) {
        return (BalanceDetectionProgressStatus)Enum.valueOf(BalanceDetectionProgressStatus.class, s);
    }

    public static BalanceDetectionProgressStatus[] values() {
    }
}

