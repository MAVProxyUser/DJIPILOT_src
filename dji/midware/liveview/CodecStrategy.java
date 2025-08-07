package dji.midware.liveview;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CodecStrategy extends Enum {
    public static final enum CodecStrategy GDR;
    public static final enum CodecStrategy ON_DEMAND_I;
    public static final enum CodecStrategy PERIOD_I;
    private static final CodecStrategy[] kLn;
    private int mValue;

    static {
    }

    private CodecStrategy(String s, int v, int v1) {
    }

    public int value() {
        return this.mValue;
    }

    public static CodecStrategy valueOf(String s) {
    }

    public static CodecStrategy[] values() {
    }
}

