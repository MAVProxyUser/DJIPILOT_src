package dji.midware.liveview;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CodecFormat extends Enum {
    public static final enum CodecFormat DEFAULT;
    public static final enum CodecFormat H264;
    public static final enum CodecFormat H265;
    public static final enum CodecFormat RAW;
    public static final enum CodecFormat UNKNOWN;
    private static final CodecFormat[] kLm;
    private int mValue;

    static {
    }

    private CodecFormat(String s, int v, int v1) {
    }

    public static CodecFormat find(int v) {
    }

    public int value() {
    }

    public static CodecFormat valueOf(String s) {
    }

    public static CodecFormat[] values() {
    }
}

