package dji.common.healthmanager;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WarningLevel extends Enum {
    private static final WarningLevel[] $VALUES;
    public static final enum WarningLevel CAUTION;
    public static final enum WarningLevel NONE;
    public static final enum WarningLevel NOTICE;
    public static final enum WarningLevel SERIOUS_WARNING;
    public static final enum WarningLevel UNKNOWN;
    public static final enum WarningLevel WARNING;
    private int value;
    private static volatile WarningLevel[] values;

    static {
    }

    private WarningLevel(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static WarningLevel fromValue(int v) {
        if(WarningLevel.values == null) {
            WarningLevel.values = WarningLevel.values();
        }
        WarningLevel warningLevel0 = WarningLevel.NONE;
        for(int v1 = 0; v1 < WarningLevel.values.length; ++v1) {
            if(WarningLevel.values[v1]._equals(v)) {
                return WarningLevel.values[v1];
            }
        }
        return warningLevel0;
    }

    public int getValue() {
    }

    public static WarningLevel valueOf(String s) {
        return (WarningLevel)Enum.valueOf(WarningLevel.class, s);
    }

    public static WarningLevel[] values() {
    }
}

