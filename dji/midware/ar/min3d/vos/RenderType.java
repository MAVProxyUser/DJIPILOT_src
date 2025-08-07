package dji.midware.ar.min3d.vos;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RenderType extends Enum {
    public static final enum RenderType LINES;
    public static final enum RenderType LINE_LOOP;
    public static final enum RenderType LINE_STRIP;
    public static final enum RenderType POINTS;
    public static final enum RenderType TRIANGLES;
    public static final enum RenderType TRIANGLE_FAN;
    public static final enum RenderType TRIANGLE_STRIP;
    private final int _glValue;
    private static final RenderType[] kbb;

    static {
    }

    private RenderType(String s, int v, int v1) {
    }

    public int glValue() {
        return this._glValue;
    }

    public static RenderType valueOf(String s) {
        return (RenderType)Enum.valueOf(RenderType.class, s);
    }

    public static RenderType[] values() {
    }
}

