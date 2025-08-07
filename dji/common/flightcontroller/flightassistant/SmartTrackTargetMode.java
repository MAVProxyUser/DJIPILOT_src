package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SmartTrackTargetMode extends Enum {
    private static final SmartTrackTargetMode[] $VALUES;
    public static final enum SmartTrackTargetMode EXCEPTION;
    public static final enum SmartTrackTargetMode LOST;
    public static final enum SmartTrackTargetMode MODE_TO_SELECT;
    public static final enum SmartTrackTargetMode NORMAL;
    public static final enum SmartTrackTargetMode TO_CONFIRM;
    public static final enum SmartTrackTargetMode UNCERTAIN;
    public static final enum SmartTrackTargetMode UNKNOWN;
    public static final enum SmartTrackTargetMode VIRTUAL_POINT;
    int data;

    static {
    }

    private SmartTrackTargetMode(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static SmartTrackTargetMode find(int v) {
        SmartTrackTargetMode smartTrackTargetMode0 = SmartTrackTargetMode.UNKNOWN;
        SmartTrackTargetMode[] arr_smartTrackTargetMode = SmartTrackTargetMode.values();
        for(int v1 = 0; v1 < arr_smartTrackTargetMode.length; ++v1) {
            SmartTrackTargetMode smartTrackTargetMode1 = arr_smartTrackTargetMode[v1];
            if(smartTrackTargetMode1._equals(v)) {
                return smartTrackTargetMode1;
            }
        }
        return smartTrackTargetMode0;
    }

    public int value() {
        return this.data;
    }

    public static SmartTrackTargetMode valueOf(String s) {
        return (SmartTrackTargetMode)Enum.valueOf(SmartTrackTargetMode.class, s);
    }

    public static SmartTrackTargetMode[] values() {
    }
}

