package dji.common.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LonLatFormat extends Enum {
    private static final LonLatFormat[] $VALUES;
    public static final enum LonLatFormat DECIMAL_DEGREE;
    public static final enum LonLatFormat DEGREES_DECIMAL_MINUTES;
    public static final enum LonLatFormat SEXAGESIMAL_DEGREE;
    private int value;

    static {
        LonLatFormat.DECIMAL_DEGREE = new LonLatFormat("DECIMAL_DEGREE", 0, 0);
        LonLatFormat.DEGREES_DECIMAL_MINUTES = new LonLatFormat("DEGREES_DECIMAL_MINUTES", 1, 1);
        LonLatFormat.SEXAGESIMAL_DEGREE = new LonLatFormat("SEXAGESIMAL_DEGREE", 2, 2);
        LonLatFormat.$VALUES = new LonLatFormat[]{LonLatFormat.DECIMAL_DEGREE, LonLatFormat.DEGREES_DECIMAL_MINUTES, LonLatFormat.SEXAGESIMAL_DEGREE};
    }

    private LonLatFormat(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public boolean _equals(int v) {
    }

    public static LonLatFormat find(int v) {
        LonLatFormat lonLatFormat0 = LonLatFormat.DECIMAL_DEGREE;
        for(int v1 = 0; v1 < LonLatFormat.values().length; ++v1) {
            if(LonLatFormat.values()[v1]._equals(v)) {
                return LonLatFormat.values()[v1];
            }
        }
        return lonLatFormat0;
    }

    public int value() {
    }

    public static LonLatFormat valueOf(String s) {
    }

    public static LonLatFormat[] values() {
    }
}

