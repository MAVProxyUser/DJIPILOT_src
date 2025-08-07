package dji.common.flightcontroller.flyzone;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlyZoneReason extends Enum {
    private static final FlyZoneReason[] $VALUES;
    public static final enum FlyZoneReason AIRPORT;
    public static final enum FlyZoneReason CLASS_B_AIR_SPACE;
    public static final enum FlyZoneReason CLASS_C_AIR_SPACE;
    public static final enum FlyZoneReason CLASS_D_AIR_SPACE;
    public static final enum FlyZoneReason CLASS_E_AIR_SPACE;
    public static final enum FlyZoneReason COMMERCIAL_AIRPORTS;
    public static final enum FlyZoneReason HELIPORT;
    public static final enum FlyZoneReason MILITARY;
    public static final enum FlyZoneReason NATIONAL_PARKS;
    public static final enum FlyZoneReason NOAA;
    public static final enum FlyZoneReason PARCEL;
    public static final enum FlyZoneReason POWER_PLANT;
    public static final enum FlyZoneReason PRISON;
    public static final enum FlyZoneReason PRIVATE_COMMERCIAL_AIRPORTS;
    public static final enum FlyZoneReason PROHIBITED_SPECIAL_USE;
    public static final enum FlyZoneReason RECREATIONAL_AIRPORTS;
    public static final enum FlyZoneReason RESTRICTED_SPECIAL_USE;
    public static final enum FlyZoneReason SCHOOL;
    public static final enum FlyZoneReason SPECIAL;
    public static final enum FlyZoneReason STADIUM;
    public static final enum FlyZoneReason TEMPORARY_FLIGHT_RESTRICTIONS;
    public static final enum FlyZoneReason UNKNOWN;
    public static final enum FlyZoneReason UNPAVED_AIRPORT;
    private int data;

    static {
    }

    private FlyZoneReason(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static FlyZoneReason find(int v) {
    }

    public static int getResId(FlyZoneReason flyZoneReason0) {
    }

    public int value() {
    }

    public static FlyZoneReason valueOf(String s) {
    }

    public static FlyZoneReason[] values() {
    }

    class dji.common.flightcontroller.flyzone.FlyZoneReason.1 {
        static final int[] $SwitchMap$dji$common$flightcontroller$flyzone$FlyZoneReason;

        static {
        }
    }

}

