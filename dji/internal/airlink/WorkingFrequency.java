package dji.internal.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WorkingFrequency extends Enum {
    public static final enum WorkingFrequency FREQUENCY_2_4G;
    public static final enum WorkingFrequency FREQUENCY_5_1G;
    public static final enum WorkingFrequency FREQUENCY_5_8G;
    private static final WorkingFrequency[] jmm;
    private int value;

    static {
    }

    private WorkingFrequency(String s, int v, int v1) {
    }

    public static WorkingFrequency find(int v) {
    }

    public int value() {
    }

    public static WorkingFrequency valueOf(String s) {
    }

    public static WorkingFrequency[] values() {
    }
}

