package dji.midware.data.config.P3;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RCMode extends Enum {
    public static final enum RCMode CHANNEL_A;
    public static final enum RCMode CHANNEL_B;
    public static final enum RCMode MASTER;
    public static final enum RCMode MASTER_SUB;
    public static final enum RCMode NORMAL;
    public static final enum RCMode SLAVE;
    public static final enum RCMode SLAVE_SUB;
    public static final enum RCMode UNKNOWN;
    private static final RCMode[] kej;
    private int value;

    static {
    }

    private RCMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static RCMode find(int v) {
    }

    public int value() {
    }

    public static RCMode valueOf(String s) {
    }

    public static RCMode[] values() {
    }
}

