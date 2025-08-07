package dji.common.flightcontroller.flightassistant;

import dji.midware.data.model.P3.DataEyeGetPushPalmControlNotification;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SmartCaptureSystemStatus extends Enum {
    private static final SmartCaptureSystemStatus[] $VALUES;
    public static final enum SmartCaptureSystemStatus CAMERA_CAPTURE_ACTION;
    public static final enum SmartCaptureSystemStatus FLYING_AND_FACE_AWARE_ACTIVATED;
    public static final enum SmartCaptureSystemStatus FLYING_AND_FACE_AWARE_ACTIVATING;
    public static final enum SmartCaptureSystemStatus FOLLOWING;
    public static final enum SmartCaptureSystemStatus GESTURE_LAND;
    public static final enum SmartCaptureSystemStatus GESTURE_LAUNCH;
    public static final enum SmartCaptureSystemStatus INITIALIZING;
    public static final enum SmartCaptureSystemStatus NOT_FLYING_AND_FACE_AWARE_ACTIVATED;
    public static final enum SmartCaptureSystemStatus NOT_FLYING_AND_FACE_AWARE_ACTIVATING;
    public static final enum SmartCaptureSystemStatus PALM_CONTROL;
    public static final enum SmartCaptureSystemStatus UNKNOWN;

    static {
    }

    private SmartCaptureSystemStatus(String s, int v) {
    }

    public static SmartCaptureSystemStatus convertNotificationToSystemStatus(DataEyeGetPushPalmControlNotification dataEyeGetPushPalmControlNotification0) {
    }

    public static SmartCaptureSystemStatus getActionState(int v) {
        switch(v) {
            case 0: {
                return SmartCaptureSystemStatus.INITIALIZING;
            }
            case 1: {
                return SmartCaptureSystemStatus.NOT_FLYING_AND_FACE_AWARE_ACTIVATING;
            }
            case 2: {
                return SmartCaptureSystemStatus.NOT_FLYING_AND_FACE_AWARE_ACTIVATED;
            }
            case 3: {
                return SmartCaptureSystemStatus.GESTURE_LAUNCH;
            }
            case 4: {
                return SmartCaptureSystemStatus.FLYING_AND_FACE_AWARE_ACTIVATING;
            }
            case 5: {
                return SmartCaptureSystemStatus.FLYING_AND_FACE_AWARE_ACTIVATED;
            }
            case 6: {
                return SmartCaptureSystemStatus.PALM_CONTROL;
            }
            case 7: {
                return SmartCaptureSystemStatus.GESTURE_LAND;
            }
            default: {
                return SmartCaptureSystemStatus.INITIALIZING;
            }
        }
    }

    public static SmartCaptureSystemStatus valueOf(String s) {
    }

    public static SmartCaptureSystemStatus[] values() {
        return (SmartCaptureSystemStatus[])SmartCaptureSystemStatus.$VALUES.clone();
    }
}

