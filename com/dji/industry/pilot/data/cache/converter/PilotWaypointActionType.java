package com.dji.industry.pilot.data.cache.converter;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PilotWaypointActionType extends Enum {
    public static final enum PilotWaypointActionType CAMERA_FOCUS;
    public static final enum PilotWaypointActionType CAMERA_MKDIR;
    public static final enum PilotWaypointActionType CAMERA_ZOOM;
    public static final enum PilotWaypointActionType GIMBAL_PITCH;
    public static final enum PilotWaypointActionType GIMBAL_YAW;
    public static final enum PilotWaypointActionType PAYLOAD_BUTTON;
    public static final enum PilotWaypointActionType PAYLOAD_SEEK_VALUE;
    public static final enum PilotWaypointActionType PAYLOAD_SWITCH_OFF;
    public static final enum PilotWaypointActionType PAYLOAD_SWITCH_ON;
    public static final enum PilotWaypointActionType PRECISE_SHOT;
    public static final enum PilotWaypointActionType ROTATE_AIRCRAFT;
    public static final enum PilotWaypointActionType START_DISTANCE_INTERVAL_SHOT;
    public static final enum PilotWaypointActionType START_RECORD;
    public static final enum PilotWaypointActionType START_TAKE_PHOTO;
    public static final enum PilotWaypointActionType START_TIME_INTERVAL_SHOT;
    public static final enum PilotWaypointActionType STAY;
    public static final enum PilotWaypointActionType STOP_INTERVAL_SHOT;
    public static final enum PilotWaypointActionType STOP_RECORD;
    private static final PilotWaypointActionType[] cCT;
    private int value;

    static {
    }

    private PilotWaypointActionType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public boolean _equals(int v) {
    }

    public static PilotWaypointActionType find(int v) {
    }

    public int value() {
    }

    public static PilotWaypointActionType valueOf(String s) {
    }

    public static PilotWaypointActionType[] values() {
    }
}

