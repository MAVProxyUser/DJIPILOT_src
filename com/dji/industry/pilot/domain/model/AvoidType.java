package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AvoidType extends Enum {
    public static final enum AvoidType NON;
    public static final enum AvoidType RADAR;
    public static final enum AvoidType TOF;
    public static final enum AvoidType TOF_MAMMOTH;
    private static final AvoidType[] dkU;
    private final boolean mHasAss;
    private final boolean mHasMultiAngle;
    private final boolean mbSensor;

    static {
    }

    private AvoidType(String s, int v, boolean z, boolean z1, boolean z2) {
        super(s, v);
        this.mHasAss = z;
        this.mbSensor = z1;
        this.mHasMultiAngle = z2;
    }

    public boolean hasAss() {
    }

    public boolean hasSensor() {
    }

    public boolean supportMultiAngle() {
    }

    public static AvoidType valueOf(String s) {
    }

    public static AvoidType[] values() {
    }
}

