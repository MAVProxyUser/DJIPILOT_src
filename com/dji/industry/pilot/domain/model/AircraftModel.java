package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AircraftModel extends Enum {
    public static final enum AircraftModel A3;
    public static final enum AircraftModel INSPIRE_1;
    public static final enum AircraftModel INSPIRE_1_PRO;
    public static final enum AircraftModel INSPIRE_1_RAW;
    public static final enum AircraftModel INSPIRE_2;
    public static final enum AircraftModel M200;
    public static final enum AircraftModel M210;
    public static final enum AircraftModel M210RTK;
    public static final enum AircraftModel MATRICE_100;
    public static final enum AircraftModel MATRICE_600;
    public static final enum AircraftModel MATRICE_600_PRO;
    public static final enum AircraftModel MAVIC_2;
    public static final enum AircraftModel MAVIC_2_ENTERPRISE;
    public static final enum AircraftModel MAVIC_2_ENTERPRISE_ADVANCED;
    public static final enum AircraftModel MAVIC_2_ENTERPRISE_DUAL;
    public static final enum AircraftModel MAVIC_2_PRO;
    public static final enum AircraftModel MAVIC_2_ZOOM;
    public static final enum AircraftModel MAVIC_PRO;
    public static final enum AircraftModel N3;
    public static final enum AircraftModel OSMO;
    public static final enum AircraftModel OSMO_MOBILE;
    public static final enum AircraftModel OSMO_PLUS;
    public static final enum AircraftModel OSMO_PRO;
    public static final enum AircraftModel OSMO_RAW;
    public static final enum AircraftModel PHANTOM_3_ADVANCED;
    public static final enum AircraftModel PHANTOM_3_PROFESSIONAL;
    public static final enum AircraftModel PHANTOM_3_STANDARD;
    public static final enum AircraftModel PHANTOM_4;
    public static final enum AircraftModel PHANTOM_4_ADVANCED;
    public static final enum AircraftModel PHANTOM_4_PRO;
    public static final enum AircraftModel PHANTOM_4_PRO_V2;
    public static final enum AircraftModel PHANTOM_4_RTK;
    public static final enum AircraftModel PM420;
    public static final enum AircraftModel PM420PRO;
    public static final enum AircraftModel PM420PRO_RTK;
    public static final enum AircraftModel PM430PRO_RTK;
    public static final enum AircraftModel Phantom_3_4K;
    public static final enum AircraftModel UNKNOWN_AIRCRAFT;
    public static final enum AircraftModel UNKNOWN_HANDHELD;
    public static final enum AircraftModel ZENMUSE_Z3;
    private static final AircraftModel[] dkQ;
    private String value;

    static {
    }

    private AircraftModel(String s, int v, String s1) {
    }

    public static AircraftModel find(String s) {
        AircraftModel[] arr_aircraftModel = AircraftModel.values();
        for(int v = 0; v < arr_aircraftModel.length; ++v) {
            if(arr_aircraftModel[v].value.equals(s)) {
                return arr_aircraftModel[v];
            }
        }
        return AircraftModel.UNKNOWN_AIRCRAFT;
    }

    public String getDisplayName() {
        return this.value;
    }

    public static AircraftModel valueOf(String s) {
    }

    public static AircraftModel[] values() {
        return (AircraftModel[])AircraftModel.dkQ.clone();
    }
}

