package com.dji.industry.pilot.data.cache.converter;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CameraActionMode extends Enum {
    public static final enum CameraActionMode FixedDistance;
    public static final enum CameraActionMode FixedTime;
    public static final enum CameraActionMode NoAction;
    private static final CameraActionMode[] cCM;
    private int value;

    static {
        CameraActionMode.NoAction = new CameraActionMode("NoAction", 0, 0);
        CameraActionMode.FixedDistance = new CameraActionMode("FixedDistance", 1, 1);
        CameraActionMode.FixedTime = new CameraActionMode("FixedTime", 2, 2);
        CameraActionMode.cCM = new CameraActionMode[]{CameraActionMode.NoAction, CameraActionMode.FixedDistance, CameraActionMode.FixedTime};
    }

    private CameraActionMode(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static CameraActionMode find(int v) {
    }

    public int value() {
    }

    public static CameraActionMode valueOf(String s) {
    }

    public static CameraActionMode[] values() {
    }
}

