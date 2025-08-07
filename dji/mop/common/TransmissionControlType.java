package dji.mop.common;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TransmissionControlType extends Enum {
    private static final TransmissionControlType[] $VALUES;
    public static final enum TransmissionControlType PUSH;
    public static final enum TransmissionControlType STABLE;
    private int value;

    static {
        TransmissionControlType.STABLE = new TransmissionControlType("STABLE", 0, 0);
        TransmissionControlType.PUSH = new TransmissionControlType("PUSH", 1, 1);
        TransmissionControlType.$VALUES = new TransmissionControlType[]{TransmissionControlType.STABLE, TransmissionControlType.PUSH};
    }

    private TransmissionControlType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static TransmissionControlType find(int v) {
        TransmissionControlType transmissionControlType0 = TransmissionControlType.STABLE;
        for(int v1 = 0; v1 < TransmissionControlType.values().length; ++v1) {
            if(TransmissionControlType.values()[v1]._equals(v)) {
                return TransmissionControlType.values()[v1];
            }
        }
        return transmissionControlType0;
    }

    public int getValue() {
        return this.value;
    }

    public static TransmissionControlType valueOf(String s) {
    }

    public static TransmissionControlType[] values() {
    }
}

