package dji.midware.data.config.Dpad;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DpadProductType extends Enum {
    public static final enum DpadProductType CrystalSkyA;
    public static final enum DpadProductType CrystalSkyB;
    public static final enum DpadProductType Mg1S;
    public static final enum DpadProductType None;
    public static final enum DpadProductType PM430;
    public static final enum DpadProductType Pomato;
    public static final enum DpadProductType PomatoRTK;
    public static final enum DpadProductType PomatoSdr;
    public static final enum DpadProductType RM500;
    private static final DpadProductType[] kcS;
    private String mName;
    private int mTag;

    static {
    }

    private DpadProductType(String s, int v, int v1, String s1) {
    }

    public static DpadProductType find(String s) {
    }

    public String getName() {
    }

    public int getTag() {
        return this.mTag;
    }

    public static boolean isValidType(DpadProductType dpadProductType0) {
    }

    @Override
    public String toString() {
    }

    public static DpadProductType valueOf(String s) {
    }

    public static DpadProductType[] values() {
    }

    private boolean xH(String s) {
        return this.mName != null && (this.mName.equalsIgnoreCase(s));
    }
}

