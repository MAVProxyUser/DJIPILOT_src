package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SmartTrackTrackingObjType extends Enum {
    private static final SmartTrackTrackingObjType[] $VALUES;
    public static final enum SmartTrackTrackingObjType ANIMAL;
    public static final enum SmartTrackTrackingObjType BIKE;
    public static final enum SmartTrackTrackingObjType BOAT;
    public static final enum SmartTrackTrackingObjType CAR;
    public static final enum SmartTrackTrackingObjType FACE;
    public static final enum SmartTrackTrackingObjType HEAD_SHOULDER;
    public static final enum SmartTrackTrackingObjType PERSON;
    public static final enum SmartTrackTrackingObjType UNKNOWN;
    public static final enum SmartTrackTrackingObjType VAN;
    int data;

    static {
    }

    private SmartTrackTrackingObjType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static SmartTrackTrackingObjType find(int v) {
        SmartTrackTrackingObjType smartTrackTrackingObjType0 = SmartTrackTrackingObjType.UNKNOWN;
        SmartTrackTrackingObjType[] arr_smartTrackTrackingObjType = SmartTrackTrackingObjType.values();
        for(int v1 = 0; v1 < arr_smartTrackTrackingObjType.length; ++v1) {
            SmartTrackTrackingObjType smartTrackTrackingObjType1 = arr_smartTrackTrackingObjType[v1];
            if(smartTrackTrackingObjType1._equals(v)) {
                return smartTrackTrackingObjType1;
            }
        }
        return smartTrackTrackingObjType0;
    }

    public int value() {
    }

    public static SmartTrackTrackingObjType valueOf(String s) {
    }

    public static SmartTrackTrackingObjType[] values() {
    }
}

