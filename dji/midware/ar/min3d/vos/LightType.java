package dji.midware.ar.min3d.vos;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LightType extends Enum {
    public static final enum LightType DIRECTIONAL;
    public static final enum LightType POSITIONAL;
    private final float _glValue;
    private static final LightType[] kaW;

    static {
    }

    private LightType(String s, int v, float f) {
    }

    public float glValue() {
    }

    public static LightType valueOf(String s) {
        return (LightType)Enum.valueOf(LightType.class, s);
    }

    public static LightType[] values() {
    }
}

