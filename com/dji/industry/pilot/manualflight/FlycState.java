package com.dji.industry.pilot.manualflight;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlycState extends Enum {
    public static final enum FlycState AssitedTakeoff;
    public static final enum FlycState Atti;
    public static final enum FlycState AttiLangding;
    public static final enum FlycState Atti_CL;
    public static final enum FlycState Atti_Hover;
    public static final enum FlycState Atti_Limited;
    public static final enum FlycState AutoLanding;
    public static final enum FlycState AutoTakeoff;
    public static final enum FlycState Cinematic;
    public static final enum FlycState ClickGo;
    public static final enum FlycState DETOUR;
    public static final enum FlycState ENGINE_START;
    public static final enum FlycState FORCE_LANDING;
    public static final enum FlycState FPV;
    public static final enum FlycState Farming;
    public static final enum FlycState GPS_Atti;
    public static final enum FlycState GPS_Blake;
    public static final enum FlycState GPS_CL;
    public static final enum FlycState GPS_HomeLock;
    public static final enum FlycState GPS_HotPoint;
    public static final enum FlycState GoHome;
    public static final enum FlycState Hover;
    public static final enum FlycState Joystick;
    public static final enum FlycState MOTOR_STOP_LANDING;
    public static final enum FlycState Manula;
    public static final enum FlycState NOVICE;
    public static final enum FlycState NaviGo;
    public static final enum FlycState NaviMissionFollow;
    public static final enum FlycState NaviSubMode_Draw;
    public static final enum FlycState NaviSubMode_Pointing;
    public static final enum FlycState NaviSubMode_Tracking;
    public static final enum FlycState OMNI_MOVING;
    public static final enum FlycState OTHER;
    public static final enum FlycState PALM_CONTROL;
    public static final enum FlycState PANO;
    public static final enum FlycState POI_WITH_VISION;
    public static final enum FlycState QUICK_SHOT;
    public static final enum FlycState SMART_TRACK;
    public static final enum FlycState SPORT;
    public static final enum FlycState TERRAIN_TRACKING;
    public static final enum FlycState TIME_LAPSE;
    public static final enum FlycState TRACK_HEADLOCK;
    public static final enum FlycState TRIPOD_GPS;
    private int data;
    private static volatile FlycState[] eSA;
    private static final FlycState[] eSB;

    static {
    }

    private FlycState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static FlycState find(int v) {
    }

    public int value() {
    }

    public static FlycState valueOf(String s) {
        return (FlycState)Enum.valueOf(FlycState.class, s);
    }

    public static FlycState[] values() {
    }
}

