package dji.mop.common;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PipelineDeviceType extends Enum {
    private static final PipelineDeviceType[] $VALUES;
    public static final enum PipelineDeviceType ON_BOARD;
    public static final enum PipelineDeviceType PAYLOAD;
    public static final enum PipelineDeviceType UNKNOWN;
    private int value;

    static {
    }

    private PipelineDeviceType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static PipelineDeviceType find(int v) {
    }

    public int getValue() {
    }

    public static PipelineDeviceType valueOf(String s) {
    }

    public static PipelineDeviceType[] values() {
        return (PipelineDeviceType[])PipelineDeviceType.$VALUES.clone();
    }
}

