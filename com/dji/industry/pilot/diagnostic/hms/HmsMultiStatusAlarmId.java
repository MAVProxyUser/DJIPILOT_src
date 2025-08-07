package com.dji.industry.pilot.diagnostic.hms;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HmsMultiStatusAlarmId extends Enum {
    public static final enum HmsMultiStatusAlarmId FLIGHT_STATUS;
    private static final String dcI;
    private static final HmsMultiStatusAlarmId[] dcJ;
    private final String[] mAlarmIds;
    private final String[] mAlarmSource;
    private final String mSuffix;

    static {
        HmsMultiStatusAlarmId.FLIGHT_STATUS = new HmsMultiStatusAlarmId("FLIGHT_STATUS", 0, "_in_the_sky", new String[]{"0x1C001003", "0x1C101003", "0x1C201003", "0x1C002003", "0x1C102003", "0x1C202003"}, new String[]{"0x1601", "0x1602", "0x1603", "0x1604", "0x1605", "0x1606", "0x1610"});
        HmsMultiStatusAlarmId.dcJ = new HmsMultiStatusAlarmId[]{HmsMultiStatusAlarmId.FLIGHT_STATUS};
    }

    private HmsMultiStatusAlarmId(String s, int v, String s1, String[] arr_s, String[] arr_s1) {
    }

    public boolean contains(String s) {
    }

    public String getFpvTipResourceKey(String s) {
    }

    public String getSuffix() {
    }

    public static HmsMultiStatusAlarmId valueOf(String s) {
    }

    public static HmsMultiStatusAlarmId[] values() {
    }
}

