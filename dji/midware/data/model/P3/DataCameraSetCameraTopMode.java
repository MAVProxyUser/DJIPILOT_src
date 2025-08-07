package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetCameraTopMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraTopMode extends Enum {
        public static final enum CameraTopMode PHOTO_AEB;
        public static final enum CameraTopMode PHOTO_ASTEROID;
        public static final enum CameraTopMode PHOTO_BURST;
        public static final enum CameraTopMode PHOTO_COUNTDOWN;
        public static final enum CameraTopMode PHOTO_EHDR;
        public static final enum CameraTopMode PHOTO_HDR;
        public static final enum CameraTopMode PHOTO_HIGH_RESOLUTION;
        public static final enum CameraTopMode PHOTO_HYPER_LAPSE;
        public static final enum CameraTopMode PHOTO_HYPER_LIGHT;
        public static final enum CameraTopMode PHOTO_INTERVAL;
        public static final enum CameraTopMode PHOTO_NORMAL;
        public static final enum CameraTopMode PHOTO_PANORAMA;
        public static final enum CameraTopMode PHOTO_REGIONAL_SR;
        public static final enum CameraTopMode PHOTO_TIME_LAPSE;
        public static final enum CameraTopMode SLOW_MOTION;
        public static final enum CameraTopMode UNKNOWN;
        public static final enum CameraTopMode VIDEO_BOOMERANG;
        public static final enum CameraTopMode VIDEO_CIRCLE;
        public static final enum CameraTopMode VIDEO_DOLLY_ZOOM;
        public static final enum CameraTopMode VIDEO_DRONIE;
        public static final enum CameraTopMode VIDEO_HDR;
        public static final enum CameraTopMode VIDEO_HELIX;
        public static final enum CameraTopMode VIDEO_NORMAL;
        public static final enum CameraTopMode VIDEO_ROCKET;
        private static final CameraTopMode[] kjS;
        private final int value;

        static {
            CameraTopMode.SLOW_MOTION = new CameraTopMode("SLOW_MOTION", 0, 0);
            CameraTopMode.VIDEO_NORMAL = new CameraTopMode("VIDEO_NORMAL", 1, 1);
            CameraTopMode.PHOTO_TIME_LAPSE = new CameraTopMode("PHOTO_TIME_LAPSE", 2, 2);
            CameraTopMode.VIDEO_HDR = new CameraTopMode("VIDEO_HDR", 3, 3);
            CameraTopMode.PHOTO_AEB = new CameraTopMode("PHOTO_AEB", 4, 4);
            CameraTopMode.PHOTO_NORMAL = new CameraTopMode("PHOTO_NORMAL", 5, 5);
            CameraTopMode.PHOTO_BURST = new CameraTopMode("PHOTO_BURST", 6, 6);
            CameraTopMode.PHOTO_HDR = new CameraTopMode("PHOTO_HDR", 7, 7);
            CameraTopMode.PHOTO_INTERVAL = new CameraTopMode("PHOTO_INTERVAL", 8, 8);
            CameraTopMode.PHOTO_COUNTDOWN = new CameraTopMode("PHOTO_COUNTDOWN", 9, 9);
            CameraTopMode.PHOTO_HYPER_LAPSE = new CameraTopMode("PHOTO_HYPER_LAPSE", 10, 10);
            CameraTopMode.PHOTO_HYPER_LIGHT = new CameraTopMode("PHOTO_HYPER_LIGHT", 11, 11);
            CameraTopMode.PHOTO_PANORAMA = new CameraTopMode("PHOTO_PANORAMA", 12, 12);
            CameraTopMode.PHOTO_ASTEROID = new CameraTopMode("PHOTO_ASTEROID", 13, 13);
            CameraTopMode.PHOTO_EHDR = new CameraTopMode("PHOTO_EHDR", 14, 14);
            CameraTopMode.VIDEO_ROCKET = new CameraTopMode("VIDEO_ROCKET", 15, 15);
            CameraTopMode.VIDEO_DRONIE = new CameraTopMode("VIDEO_DRONIE", 16, 16);
            CameraTopMode.VIDEO_CIRCLE = new CameraTopMode("VIDEO_CIRCLE", 17, 17);
            CameraTopMode.VIDEO_HELIX = new CameraTopMode("VIDEO_HELIX", 18, 18);
            CameraTopMode.VIDEO_BOOMERANG = new CameraTopMode("VIDEO_BOOMERANG", 19, 19);
            CameraTopMode.VIDEO_DOLLY_ZOOM = new CameraTopMode("VIDEO_DOLLY_ZOOM", 20, 20);
            CameraTopMode.PHOTO_HIGH_RESOLUTION = new CameraTopMode("PHOTO_HIGH_RESOLUTION", 21, 21);
            CameraTopMode.PHOTO_REGIONAL_SR = new CameraTopMode("PHOTO_REGIONAL_SR", 22, 22);
            CameraTopMode.UNKNOWN = new CameraTopMode("UNKNOWN", 23, 0xFF);
            CameraTopMode.kjS = new CameraTopMode[]{CameraTopMode.SLOW_MOTION, CameraTopMode.VIDEO_NORMAL, CameraTopMode.PHOTO_TIME_LAPSE, CameraTopMode.VIDEO_HDR, CameraTopMode.PHOTO_AEB, CameraTopMode.PHOTO_NORMAL, CameraTopMode.PHOTO_BURST, CameraTopMode.PHOTO_HDR, CameraTopMode.PHOTO_INTERVAL, CameraTopMode.PHOTO_COUNTDOWN, CameraTopMode.PHOTO_HYPER_LAPSE, CameraTopMode.PHOTO_HYPER_LIGHT, CameraTopMode.PHOTO_PANORAMA, CameraTopMode.PHOTO_ASTEROID, CameraTopMode.PHOTO_EHDR, CameraTopMode.VIDEO_ROCKET, CameraTopMode.VIDEO_DRONIE, CameraTopMode.VIDEO_CIRCLE, CameraTopMode.VIDEO_HELIX, CameraTopMode.VIDEO_BOOMERANG, CameraTopMode.VIDEO_DOLLY_ZOOM, CameraTopMode.PHOTO_HIGH_RESOLUTION, CameraTopMode.PHOTO_REGIONAL_SR, CameraTopMode.UNKNOWN};
        }

        private CameraTopMode(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraTopMode dataCameraSetCameraTopMode$CameraTopMode0) {
        }

        private boolean _equals(int v) {
        }

        public static CameraTopMode find(int v) {
            CameraTopMode dataCameraSetCameraTopMode$CameraTopMode0 = CameraTopMode.UNKNOWN;
            for(int v1 = 0; v1 < CameraTopMode.values().length; ++v1) {
                if(CameraTopMode.values()[v1]._equals(v)) {
                    return CameraTopMode.values()[v1];
                }
            }
            return dataCameraSetCameraTopMode$CameraTopMode0;
        }

        public int value() {
            return this.value;
        }

        public static CameraTopMode valueOf(String s) {
        }

        public static CameraTopMode[] values() {
        }
    }

    private CameraTopMode kjR;

    public DataCameraSetCameraTopMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraTopMode dataCameraSetCameraTopMode$CameraTopMode0) {
        this.kjR = dataCameraSetCameraTopMode$CameraTopMode0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

