package dji.midware.ar.min3d.vos;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ShadeModel extends Enum {
    public static final enum ShadeModel FLAT;
    public static final enum ShadeModel SMOOTH;
    private final int _glConstant;
    private static final ShadeModel[] kbc;

    static {
        ShadeModel.SMOOTH = new ShadeModel("SMOOTH", 0, 0x1D01);
        ShadeModel.FLAT = new ShadeModel("FLAT", 1, 0x1D00);
        ShadeModel.kbc = new ShadeModel[]{ShadeModel.SMOOTH, ShadeModel.FLAT};
    }

    private ShadeModel(String s, int v, int v1) {
    }

    public int glConstant() {
    }

    public static ShadeModel valueOf(String s) {
    }

    public static ShadeModel[] values() {
        return (ShadeModel[])ShadeModel.kbc.clone();
    }
}

