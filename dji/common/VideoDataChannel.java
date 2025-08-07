package dji.common;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class VideoDataChannel extends Enum {
    private static final VideoDataChannel[] $VALUES;
    public static final enum VideoDataChannel AV;
    public static final enum VideoDataChannel FPV_CAMERA;
    public static final enum VideoDataChannel HDMI;
    public static final enum VideoDataChannel HD_GIMBAL;
    public static final enum VideoDataChannel UNKNOWN;
    private int value;

    static {
    }

    private VideoDataChannel(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static VideoDataChannel find(int v) {
    }

    public int value() {
    }

    public static VideoDataChannel valueOf(String s) {
    }

    public static VideoDataChannel[] values() {
    }
}

