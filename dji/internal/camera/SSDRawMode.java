package dji.internal.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SSDRawMode extends Enum {
    public static final enum SSDRawMode DRAW;
    public static final enum SSDRawMode JPEG_LOSSLESS;
    public static final enum SSDRawMode PRORES_HQ422;
    public static final enum SSDRawMode PRORES_HQ444;
    public static final enum SSDRawMode PRORES_RAW_HQ;
    public static final enum SSDRawMode PRORSE_OFF;
    public static final enum SSDRawMode PRORSE_RAW;
    public static final enum SSDRawMode UNKNOW;
    private int data;
    private static final SSDRawMode[] jsC;

    static {
    }

    private SSDRawMode(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.data == v;
    }

    public static SSDRawMode find(int v) {
    }

    public int value() {
    }

    public static SSDRawMode valueOf(String s) {
    }

    public static SSDRawMode[] values() {
    }
}

