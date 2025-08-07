package dji.common.gimbal.XPortState;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AxialStiffnessState extends Enum {
    private static final AxialStiffnessState[] $VALUES;
    public static final enum AxialStiffnessState LOW;
    public static final enum AxialStiffnessState NORMAL;
    public static final enum AxialStiffnessState UNKNOWN;
    private final int data;

    static {
        AxialStiffnessState.NORMAL = new AxialStiffnessState("NORMAL", 0, 0);
        AxialStiffnessState.LOW = new AxialStiffnessState("LOW", 1, 1);
        AxialStiffnessState.UNKNOWN = new AxialStiffnessState("UNKNOWN", 2, 100);
        AxialStiffnessState.$VALUES = new AxialStiffnessState[]{AxialStiffnessState.NORMAL, AxialStiffnessState.LOW, AxialStiffnessState.UNKNOWN};
    }

    private AxialStiffnessState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static AxialStiffnessState find(int v) {
    }

    public int value() {
    }

    public static AxialStiffnessState valueOf(String s) {
    }

    public static AxialStiffnessState[] values() {
    }
}

