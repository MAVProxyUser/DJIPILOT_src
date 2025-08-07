package dji.internal.narrowband;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NarrowBandSlaveMode extends Enum {
    public static final enum NarrowBandSlaveMode ASSISTANT_1;
    public static final enum NarrowBandSlaveMode ASSISTANT_2;
    public static final enum NarrowBandSlaveMode GIMBAL_CONTROLLER;
    public static final enum NarrowBandSlaveMode MASTER;
    public static final enum NarrowBandSlaveMode UNKNOWN;
    private int data;
    private static final NarrowBandSlaveMode[] jGi;

    static {
    }

    private NarrowBandSlaveMode(String s, int v, int v1) {
    }

    public static NarrowBandSlaveMode find(int v) {
        NarrowBandSlaveMode narrowBandSlaveMode0 = NarrowBandSlaveMode.UNKNOWN;
        for(int v1 = 0; v1 < NarrowBandSlaveMode.values().length; ++v1) {
            if(NarrowBandSlaveMode.values()[v1].getValue() == v) {
                return NarrowBandSlaveMode.values()[v1];
            }
        }
        return narrowBandSlaveMode0;
    }

    public int getValue() {
    }

    public static NarrowBandSlaveMode valueOf(String s) {
    }

    public static NarrowBandSlaveMode[] values() {
    }
}

