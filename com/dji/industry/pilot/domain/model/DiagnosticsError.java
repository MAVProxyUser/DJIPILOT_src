package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DiagnosticsError extends Enum {
    public static final enum DiagnosticsError AIRCRAFT_COMPARE_CAMERA;
    public static final enum DiagnosticsError AIRCRAFT_MAX_HEIGHT;
    public static final enum DiagnosticsError AIRCRAFT_MAX_RADIUS;
    public static final enum DiagnosticsError AIRCRAFT_OPEN_MULTI_FLIGHT_MODE;
    public static final enum DiagnosticsError AIRCRAFT_OTHER_AIRCRAFT_NEARBY;
    public static final enum DiagnosticsError AIRCRAFT_RTK_BS_ANTENNA_ERROR;
    public static final enum DiagnosticsError AIRCRAFT_RTK_BS_COORDINATE_RESET;
    public static final enum DiagnosticsError AIRCRAFT_RTK_CANNOT_START;
    public static final enum DiagnosticsError AIRCRAFT_RTK_CONNECTION_BROKEN;
    public static final enum DiagnosticsError AIRCRAFT_RTK_GROUND_SYSTEM_FELL;
    public static final enum DiagnosticsError AIRCRAFT_RTK_GROUND_SYSTEM_MOVED;
    public static final enum DiagnosticsError AIRCRAFT_RTK_INITING;
    public static final enum DiagnosticsError AIRCRAFT_RTK_NOT_ACTIVATED;
    public static final enum DiagnosticsError AIRCRAFT_RTK_RTCM_TYPE_CHANGE;
    public static final enum DiagnosticsError AIRCRAFT_RTK_STATION_OBLIQUE;
    public static final enum DiagnosticsError AIRCRAFT_RTK_STATION_POSITON_CHANGE;
    public static final enum DiagnosticsError AIRCRAFT_TAKE_OFF_FAILED;
    public static final enum DiagnosticsError AIRCRAFT_UNBOUND;
    public static final enum DiagnosticsError AIRCRAFT_UNKNOWN;
    public static final enum DiagnosticsError BATTERY_SMALL_DUAL_GIMBAL;
    public static final enum DiagnosticsError BATTERY_VERSION_LOW;
    public static final enum DiagnosticsError CAMERA_FRAME_RATE_UPPER_BOUND;
    public static final enum DiagnosticsError CAMERA_NOT_SD_CARD;
    public static final enum DiagnosticsError CAMERA_NOT_SD_CARD_CAPACITY_NOT_ENOUGH;
    public static final enum DiagnosticsError CAMERA_NOT_SD_CARD_ERROR;
    public static final enum DiagnosticsError CAMERA_NOT_SD_CARD_FULL;
    public static final enum DiagnosticsError CAMERA_NOT_SD_CARD_READ_ONLY;
    public static final enum DiagnosticsError CAMERA_NOT_SWITCH;
    public static final enum DiagnosticsError CAMERA_SAME_TYPE;
    public static final enum DiagnosticsError CAMERA_SDCARD;
    public static final enum DiagnosticsError CAMERA_SD_CARD_STATE;
    public static final enum DiagnosticsError CAMERA_TAP_ZOOM_FAILED;
    public static final enum DiagnosticsError CUSTOMER_USE_ERROR;
    public static final enum DiagnosticsError FLIGHT_MOTOR_STOP_LANDING_MODE;
    public static final enum DiagnosticsError GIMBAL_CANNOT_CHANGE_MODE_IN_SPOTLIGHT;
    public static final enum DiagnosticsError GIMBAL_HAS_NOT_GIMBAL_CONTROLLABLE;
    public static final enum DiagnosticsError GIMBAL_NOT_ENABLE_LEFT_STICKY_SETTING;
    public static final enum DiagnosticsError GIMBAL_NOT_ENABLE_LEFT_WHEEL_SETTING;
    public static final enum DiagnosticsError GIMBAL_SET_MODE_FAILED;
    public static final enum DiagnosticsError GIMBAL_SPOTLIGHT_DUAL_GIMBAL;
    public static final enum DiagnosticsError GIMBAL_ZOOM_EXPOSE_DUAL_GIMBAL;
    public static final enum DiagnosticsError LTE_CAMERA_CHANGE;
    public static final enum DiagnosticsError SDCARD_FILE_INDEX_MAX;
    public static final enum DiagnosticsError UNKNOWN;
    public static final enum DiagnosticsError VISION_AVOID;
    public static final enum DiagnosticsError VISION_CAMERA_CHANGING;
    public static final enum DiagnosticsError VISION_DRONE_MOVING;
    public static final enum DiagnosticsError VISION_GIMBAL_MOVING;
    public static final enum DiagnosticsError VISION_MISSION_GPS;
    public static final enum DiagnosticsError VISION_OTHER;
    public static final enum DiagnosticsError VISION_STABILIZATION;
    public static final enum DiagnosticsError VISION_STALE_RESUME;
    public static final enum DiagnosticsError VISION_TAP_GO;
    public static final enum DiagnosticsError VISION_TAP_STALE_FAIL;
    public static final enum DiagnosticsError VISION_TRACKING;
    public static final enum DiagnosticsError VISION_TRACKING_CONFIRM;
    public static final enum DiagnosticsError VISION_UNCHARACTERISTIC;
    public static final enum DiagnosticsError Z30_MAIN_GIMBAL;
    private static final DiagnosticsError[] dme;
    private int value;

    static {
    }

    private DiagnosticsError(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static DiagnosticsError find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static DiagnosticsError valueOf(String s) {
    }

    public static DiagnosticsError[] values() {
        return (DiagnosticsError[])DiagnosticsError.dme.clone();
    }
}

