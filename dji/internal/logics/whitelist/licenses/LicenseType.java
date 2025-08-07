package dji.internal.logics.whitelist.licenses;

import dji.flysafe.v3.LicenseData;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LicenseType extends Enum {
    public static final enum LicenseType CIRCLE_UNLOCK_AREA;
    public static final enum LicenseType COUNTRY_UNLOCK;
    public static final enum LicenseType GEO_UNLOCK;
    public static final enum LicenseType PARAMETER_CONFIGURATION;
    public static final enum LicenseType PENTAGON_UNLOCK_AREA;
    public static final enum LicenseType UNKNOWN;
    private static final LicenseType[] jBs;
    private Class mMatchClass;
    private int value;

    static {
        LicenseType.GEO_UNLOCK = new LicenseType("GEO_UNLOCK", 0, 0, GeoUnlockLicense.class);
        LicenseType.CIRCLE_UNLOCK_AREA = new LicenseType("CIRCLE_UNLOCK_AREA", 1, 1, CircleUnlockAreaLicense.class);
        LicenseType.COUNTRY_UNLOCK = new LicenseType("COUNTRY_UNLOCK", 2, 2, CountryUnlockLicense.class);
        LicenseType.PARAMETER_CONFIGURATION = new LicenseType("PARAMETER_CONFIGURATION", 3, 3, HeightUnlockLicense.class);
        LicenseType.PENTAGON_UNLOCK_AREA = new LicenseType("PENTAGON_UNLOCK_AREA", 4, 4, PentagonUnlockAreaLicense.class);
        LicenseType.UNKNOWN = new LicenseType("UNKNOWN", 5, 0xFF);
        LicenseType.jBs = new LicenseType[]{LicenseType.GEO_UNLOCK, LicenseType.CIRCLE_UNLOCK_AREA, LicenseType.COUNTRY_UNLOCK, LicenseType.PARAMETER_CONFIGURATION, LicenseType.PENTAGON_UNLOCK_AREA, LicenseType.UNKNOWN};
    }

    private LicenseType(String s, int v, int v1) {
    }

    private LicenseType(String s, int v, int v1, Class class0) {
    }

    public boolean _equals(int v) {
    }

    public static LicenseType find(int v) {
    }

    public static LicenseType find(LicenseData licenseData0) {
    }

    public Class getMatchClass() {
    }

    public int value() {
    }

    public static LicenseType valueOf(String s) {
    }

    public static LicenseType[] values() {
    }
}

