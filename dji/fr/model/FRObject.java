package dji.fr.model;

import android.graphics.Bitmap;
import dji.common.flightcontroller.DJIVisionTrackMode;

public interface FRObject {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AppBehavior extends Enum {
        public static final enum AppBehavior OTHER;
        public static final enum AppBehavior USER_CHANGE;
        private static final AppBehavior[] jdQ;

        static {
        }

        private AppBehavior(String s, int v) {
        }

        public static AppBehavior valueOf(String s) {
        }

        public static AppBehavior[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AppDeviceType extends Enum {
        public static final enum AppDeviceType AG405;
        public static final enum AppDeviceType ANDROID;
        public static final enum AppDeviceType GL300E;
        public static final enum AppDeviceType IOS;
        public static final enum AppDeviceType ZS600;
        private static final AppDeviceType[] jdR;
        int value;

        static {
        }

        private AppDeviceType(String s, int v, int v1) {
        }

        public int value() {
        }

        public static AppDeviceType valueOf(String s) {
        }

        public static AppDeviceType[] values() {
            return (AppDeviceType[])AppDeviceType.jdR.clone();
        }
    }

    public static class CameraBehaviorEvent {
        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class EventType extends Enum {
            public static final enum EventType CAPTURE;
            public static final enum EventType OTHER;
            public static final enum EventType RECORD;
            public static final enum EventType SNAPSHOT;
            public static final enum EventType STOP;
            private static final EventType[] jdY;

            static {
            }

            private EventType(String s, int v) {
                super(s, v);
            }

            public static EventType valueOf(String s) {
            }

            public static EventType[] values() {
            }
        }

        public static final int jdS;
        public static final int jdT;
        public EventType jdU;
        public int jdV;
        public int jdW;
        public Bitmap jdX;

        public CameraBehaviorEvent(EventType fRObject$CameraBehaviorEvent$EventType0) {
        }
    }

    public static class FRFirmwareVersionData {
        public int senderType;
        public int subSenderType;
        public int[] version;

    }

    public interface IFRNavigationMode {
        public static final byte jdZ;
        public static final byte jea;
        public static final byte jeb;

    }

    public static class NavigationGroupData {
        public DJIVisionTrackMode jec;
        public boolean jed;
        public float jee;
        public float jef;

    }

}

