package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSetNavigationMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NavigationMode extends Enum {
        public static final enum NavigationMode ACTIVE_TRACK;
        public static final enum NavigationMode APAS;
        public static final enum NavigationMode GO_HOME;
        public static final enum NavigationMode HYPER_LAPSE;
        public static final enum NavigationMode NONE;
        public static final enum NavigationMode PANORAMA;
        public static final enum NavigationMode POI;
        public static final enum NavigationMode PRECISE_LANDING;
        public static final enum NavigationMode QUICK_SHOT;
        public static final enum NavigationMode SMART_TRACK;
        public static final enum NavigationMode TAP_FLY;
        public static final enum NavigationMode UNKNOWN;
        int data;
        private static final NavigationMode[] krr;

        static {
        }

        private NavigationMode(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static NavigationMode find(int v) {
        }

        public int value() {
        }

        public static NavigationMode valueOf(String s) {
        }

        public static NavigationMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NavigationParamType extends Enum {
        public static final enum NavigationParamType DJI_NULL;
        public static final enum NavigationParamType DJI_SMART_EYE_DRAW_BOX;
        public static final enum NavigationParamType DJI_TARGET_GPS;
        public static final enum NavigationParamType DJI_TRACKING_MODE;
        public static final enum NavigationParamType DJI_VIDEO_STREAM_UUID;
        int data;
        private static final NavigationParamType[] krs;

        static {
        }

        private NavigationParamType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static NavigationParamType find(int v) {
        }

        public int value() {
        }

        public static NavigationParamType valueOf(String s) {
        }

        public static NavigationParamType[] values() {
        }
    }

    private boolean isEnabled;
    private CameraTopMode kjR;
    private NavigationMode kro;
    private TrackGpsInfo krp;
    private TrackingMode krq;

    public DataEyeSetNavigationMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraTopMode dataCameraSetCameraTopMode$CameraTopMode0) {
    }

    public DataEyeSetNavigationMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NavigationMode dataEyeSetNavigationMode$NavigationMode0) {
    }

    public DataEyeSetNavigationMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackGpsInfo dataEyeSmartTrackSelectTarget$TrackGpsInfo0) {
    }

    public DataEyeSetNavigationMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMode dataEyeSmartTrackSelectTarget$TrackingMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private byte[] dtz() {
    }

    public DataEyeSetNavigationMode se(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

