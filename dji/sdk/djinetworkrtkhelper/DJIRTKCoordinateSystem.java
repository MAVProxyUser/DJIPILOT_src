package dji.sdk.djinetworkrtkhelper;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIRTKCoordinateSystem extends Enum {
    public static final enum DJIRTKCoordinateSystem CGCS2000;
    public static final enum DJIRTKCoordinateSystem UNKNOWN;
    public static final enum DJIRTKCoordinateSystem WGS84;
    private static volatile DJIRTKCoordinateSystem[] lEg;
    private static final DJIRTKCoordinateSystem[] lEh;
    private final int value;

    static {
    }

    private DJIRTKCoordinateSystem(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static DJIRTKCoordinateSystem find(int v) {
        if(DJIRTKCoordinateSystem.lEg == null) {
            DJIRTKCoordinateSystem.lEg = DJIRTKCoordinateSystem.values();
        }
        DJIRTKCoordinateSystem dJIRTKCoordinateSystem0 = DJIRTKCoordinateSystem.UNKNOWN;
        for(int v1 = 0; v1 < DJIRTKCoordinateSystem.lEg.length; ++v1) {
            if(DJIRTKCoordinateSystem.lEg[v1]._equals(v)) {
                return DJIRTKCoordinateSystem.lEg[v1];
            }
        }
        return dJIRTKCoordinateSystem0;
    }

    public static DJIRTKCoordinateSystem[] getValues() {
    }

    public int value() {
    }

    public static DJIRTKCoordinateSystem valueOf(String s) {
    }

    public static DJIRTKCoordinateSystem[] values() {
    }
}

