package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class DataEyeGetPushPseudoCameraParams extends DJICommonDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PseudoCameraMissionState extends Enum {
        private static final PseudoCameraMissionState[] $VALUES;
        public static final enum PseudoCameraMissionState OTHER;
        public static final enum PseudoCameraMissionState PSEUDO_CAMERA_MISSION_STATE_FORBIDDEN;
        public static final enum PseudoCameraMissionState PSEUDO_CAMERA_MISSION_STATE_IDLE;
        public static final enum PseudoCameraMissionState PSEUDO_CAMERA_MISSION_STATE_PREPARE;
        public static final enum PseudoCameraMissionState PSEUDO_CAMERA_MISSION_STATE_PROCESSING;
        public static final enum PseudoCameraMissionState PSEUDO_CAMERA_MISSION_STATE_RELEASE;
        public static final enum PseudoCameraMissionState PSEUDO_CAMERA_MISSION_STATE_RUNNING;
        private final int data;

        static {
        }

        private PseudoCameraMissionState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static PseudoCameraMissionState find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static PseudoCameraMissionState valueOf(String s) {
            return (PseudoCameraMissionState)Enum.valueOf(PseudoCameraMissionState.class, s);
        }

        public static PseudoCameraMissionState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PseudoCameraMode extends Enum {
        private static final PseudoCameraMode[] $VALUES;
        public static final enum PseudoCameraMode OTHER;
        public static final enum PseudoCameraMode PSEUDO_CAMERA_MODE_BOKEH;
        public static final enum PseudoCameraMode PSEUDO_CAMERA_MODE_GESTURE;
        public static final enum PseudoCameraMode PSEUDO_CAMERA_MODE_NONE;
        public static final enum PseudoCameraMode PSEUDO_CAMERA_MODE_PANO_180;
        public static final enum PseudoCameraMode PSEUDO_CAMERA_MODE_PANO_1x3;
        public static final enum PseudoCameraMode PSEUDO_CAMERA_MODE_PANO_3x1;
        public static final enum PseudoCameraMode PSEUDO_CAMERA_MODE_PANO_3x3;
        public static final enum PseudoCameraMode PSEUDO_CAMERA_MODE_PANO_SPHERE;
        public static final enum PseudoCameraMode PSEUDO_CAMERA_MODE_PANO_SUPER_RESOLUTION;
        private final int data;

        static {
        }

        private PseudoCameraMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static PseudoCameraMode find(int v) {
        }

        public int value() {
        }

        public static PseudoCameraMode valueOf(String s) {
        }

        public static PseudoCameraMode[] values() {
        }
    }

    private static DataEyeGetPushPseudoCameraParams instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public PseudoCameraMode getCameraMode() {
    }

    public PseudoCameraMode getCameraMode(int v) {
    }

    public int getCaptureDone() {
    }

    public int getCaptureTotal() {
        return this.isInPanoCapture() ? ((int)(((Integer)this.get(7, 1, Integer.class)))) : -1;
    }

    public static DataEyeGetPushPseudoCameraParams getInstance() {
    }

    public int getMissionId() {
    }

    public PseudoCameraMissionState getMissionState() {
    }

    public PseudoCameraMissionState getMissionState(int v) {
        return PseudoCameraMissionState.find(((Integer)this.get(2, 1, Integer.class, v)).intValue());
    }

    public int getProcessProgress() {
    }

    public int getVersion() {
        return this.getVersion(-1);
    }

    public int getVersion(int v) {
    }

    public boolean isInPanoCapture() {
        PseudoCameraMode dataEyeGetPushPseudoCameraParams$PseudoCameraMode0 = this.getCameraMode();
        return (dataEyeGetPushPseudoCameraParams$PseudoCameraMode0 == PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_3x3 || dataEyeGetPushPseudoCameraParams$PseudoCameraMode0 == PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_1x3 || dataEyeGetPushPseudoCameraParams$PseudoCameraMode0 == PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_3x1 || dataEyeGetPushPseudoCameraParams$PseudoCameraMode0 == PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_180 || dataEyeGetPushPseudoCameraParams$PseudoCameraMode0 == PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_SUPER_RESOLUTION || dataEyeGetPushPseudoCameraParams$PseudoCameraMode0 == PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_SPHERE) && this.getRecDataLen() >= 9 && (this.getMissionState() == PseudoCameraMissionState.PSEUDO_CAMERA_MISSION_STATE_RUNNING || this.getMissionState() == PseudoCameraMissionState.PSEUDO_CAMERA_MISSION_STATE_PROCESSING);
    }
}

