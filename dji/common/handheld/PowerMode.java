package dji.common.handheld;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PowerMode extends Enum {
    public interface Callback {
        void onUpdate(PowerMode arg1);
    }

    private static final PowerMode[] $VALUES;
    public static final enum PowerMode OFF;
    public static final enum PowerMode ON;
    public static final enum PowerMode SLEEPING;
    public static final enum PowerMode UNKNOWN;
    private int value;

    static {
    }

    private PowerMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static PowerMode find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static PowerMode valueOf(String s) {
    }

    public static PowerMode[] values() {
    }
}

