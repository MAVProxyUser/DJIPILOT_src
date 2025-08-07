package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MasterSlaverVersion extends Enum {
    public static final enum MasterSlaverVersion UNKNOWN;
    public static final enum MasterSlaverVersion V1;
    public static final enum MasterSlaverVersion V2;
    public static final enum MasterSlaverVersion V3;
    public static final enum MasterSlaverVersion V4;
    private static final MasterSlaverVersion[] dnd;

    static {
        MasterSlaverVersion.V1 = new MasterSlaverVersion("V1", 0);
        MasterSlaverVersion.V2 = new MasterSlaverVersion("V2", 1);
        MasterSlaverVersion.V3 = new MasterSlaverVersion("V3", 2);
        MasterSlaverVersion.V4 = new MasterSlaverVersion("V4", 3);
        MasterSlaverVersion.UNKNOWN = new MasterSlaverVersion("UNKNOWN", 4);
        MasterSlaverVersion.dnd = new MasterSlaverVersion[]{MasterSlaverVersion.V1, MasterSlaverVersion.V2, MasterSlaverVersion.V3, MasterSlaverVersion.V4, MasterSlaverVersion.UNKNOWN};
    }

    private MasterSlaverVersion(String s, int v) {
    }

    public static MasterSlaverVersion valueOf(String s) {
    }

    public static MasterSlaverVersion[] values() {
        return (MasterSlaverVersion[])MasterSlaverVersion.dnd.clone();
    }
}

