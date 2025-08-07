package dji.common.flightcontroller.flightassistant;

import dji.midware.data.model.P3.DataEyeGetPushPalmControlNotification;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SmartCaptureAction extends Enum {
    private static final SmartCaptureAction[] $VALUES;
    public static final enum SmartCaptureAction ADJUSTING_DISTANCE;
    public static final enum SmartCaptureAction ADJUSTING_POSITION;
    public static final enum SmartCaptureAction NONE;
    public static final enum SmartCaptureAction RECORDING_VIDEO;
    public static final enum SmartCaptureAction SHOOTING_PHOTO;
    public static final enum SmartCaptureAction SWITCHING_CONTROL;
    public static final enum SmartCaptureAction UNKNOWN;

    static {
    }

    private SmartCaptureAction(String s, int v) {
    }

    public static SmartCaptureAction convertNotificationToAction(DataEyeGetPushPalmControlNotification dataEyeGetPushPalmControlNotification0) {
        if(dataEyeGetPushPalmControlNotification0.getPalmControlActionState() != 6) {
            return SmartCaptureAction.NONE;
        }
        switch(dataEyeGetPushPalmControlNotification0.getCameraAction()) {
            case 1: {
                return SmartCaptureAction.SHOOTING_PHOTO;
            }
            case 2: {
                return SmartCaptureAction.RECORDING_VIDEO;
            }
            default: {
                switch(dataEyeGetPushPalmControlNotification0.getPalmControlControlMode()) {
                    case 1: {
                        return SmartCaptureAction.ADJUSTING_POSITION;
                    }
                    case 2: {
                        return SmartCaptureAction.ADJUSTING_DISTANCE;
                    }
                    case 0: 
                    case 3: {
                        return SmartCaptureAction.NONE;
                    }
                    case 4: {
                        break;
                    }
                    default: {
                        return SmartCaptureAction.UNKNOWN;
                    }
                }
                return SmartCaptureAction.SWITCHING_CONTROL;
            }
        }
    }

    public static SmartCaptureAction valueOf(String s) {
    }

    public static SmartCaptureAction[] values() {
    }
}

