package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSetPseudoCameraControl extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PseudoCameraCmd extends Enum {
        public static final enum PseudoCameraCmd OTHER;
        public static final enum PseudoCameraCmd PSEUDO_CAMERA_CMD_ABORT;
        public static final enum PseudoCameraCmd PSEUDO_CAMERA_CMD_CAPTURE;
        public static final enum PseudoCameraCmd PSEUDO_CAMERA_CMD_RELEASE;
        public static final enum PseudoCameraCmd PSEUDO_CAMERA_CMD_SET_MODE_BOKEH;
        public static final enum PseudoCameraCmd PSEUDO_CAMERA_CMD_SET_MODE_GESTURE;
        public static final enum PseudoCameraCmd PSEUDO_CAMERA_CMD_SET_MODE_PANO_180;
        public static final enum PseudoCameraCmd PSEUDO_CAMERA_CMD_SET_MODE_PANO_1x3;
        public static final enum PseudoCameraCmd PSEUDO_CAMERA_CMD_SET_MODE_PANO_3x1;
        public static final enum PseudoCameraCmd PSEUDO_CAMERA_CMD_SET_MODE_PANO_3x3;
        public static final enum PseudoCameraCmd PSEUDO_CAMERA_CMD_SET_MODE_PANO_SPHERE;
        public static final enum PseudoCameraCmd PSEUDO_CAMERA_CMD_SET_MODE_PANO_SR;
        private int data;
        private static final PseudoCameraCmd[] krH;

        static {
            PseudoCameraCmd.PSEUDO_CAMERA_CMD_ABORT = new PseudoCameraCmd("PSEUDO_CAMERA_CMD_ABORT", 0, 0);
            PseudoCameraCmd.PSEUDO_CAMERA_CMD_CAPTURE = new PseudoCameraCmd("PSEUDO_CAMERA_CMD_CAPTURE", 1, 1);
            PseudoCameraCmd.PSEUDO_CAMERA_CMD_RELEASE = new PseudoCameraCmd("PSEUDO_CAMERA_CMD_RELEASE", 2, PseudoCameraMode.PSEUDO_CAMERA_MODE_NONE.value());
            PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_1x3 = new PseudoCameraCmd("PSEUDO_CAMERA_CMD_SET_MODE_PANO_1x3", 3, PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_1x3.value());
            PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_BOKEH = new PseudoCameraCmd("PSEUDO_CAMERA_CMD_SET_MODE_BOKEH", 4, PseudoCameraMode.PSEUDO_CAMERA_MODE_BOKEH.value());
            PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_GESTURE = new PseudoCameraCmd("PSEUDO_CAMERA_CMD_SET_MODE_GESTURE", 5, PseudoCameraMode.PSEUDO_CAMERA_MODE_GESTURE.value());
            PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_3x1 = new PseudoCameraCmd("PSEUDO_CAMERA_CMD_SET_MODE_PANO_3x1", 6, PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_3x1.value());
            PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_3x3 = new PseudoCameraCmd("PSEUDO_CAMERA_CMD_SET_MODE_PANO_3x3", 7, PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_3x3.value());
            PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_180 = new PseudoCameraCmd("PSEUDO_CAMERA_CMD_SET_MODE_PANO_180", 8, PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_180.value());
            PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_SPHERE = new PseudoCameraCmd("PSEUDO_CAMERA_CMD_SET_MODE_PANO_SPHERE", 9, PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_SPHERE.value());
            PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_SR = new PseudoCameraCmd("PSEUDO_CAMERA_CMD_SET_MODE_PANO_SR", 10, PseudoCameraMode.PSEUDO_CAMERA_MODE_PANO_SUPER_RESOLUTION.value());
            PseudoCameraCmd.OTHER = new PseudoCameraCmd("OTHER", 11, 0xFF);
            PseudoCameraCmd.krH = new PseudoCameraCmd[]{PseudoCameraCmd.PSEUDO_CAMERA_CMD_ABORT, PseudoCameraCmd.PSEUDO_CAMERA_CMD_CAPTURE, PseudoCameraCmd.PSEUDO_CAMERA_CMD_RELEASE, PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_1x3, PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_BOKEH, PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_GESTURE, PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_3x1, PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_3x3, PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_180, PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_SPHERE, PseudoCameraCmd.PSEUDO_CAMERA_CMD_SET_MODE_PANO_SR, PseudoCameraCmd.OTHER};
        }

        private PseudoCameraCmd(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static PseudoCameraCmd find(int v) {
        }

        public byte value() {
        }

        public static PseudoCameraCmd valueOf(String s) {
        }

        public static PseudoCameraCmd[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PseudoCameraCmdResult extends Enum {
        public static final enum PseudoCameraCmdResult OTHER;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_ABORT;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_BUSY;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_CAMERA_ERROR;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_CANT_TAKE_CONTROL;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_DISTANCE_RESTRICT;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_DRONE_MOVING_FORBIDDEN;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_FORBID;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_GIMBAL_MOVING_FORBIDDEN;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_HEIGHT_RESTRICT;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_INVALID_REQUEST;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_NOT_SUPPORTED;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_ON_GROUND;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_STORAGE_NOT_ENOUGH;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_TIMEOUT;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_FAIL_USER_STICK;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACK_SUCCESS;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACT_FAIL_GIMBAL_STUCK;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACT_FAIL_IN_ADJUSTING_CAMERA_PARAMETER;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACT_FAIL_IN_LOADING_CALIBRATION;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACT_FAIL_IN_PHOTO_STITCHING;
        public static final enum PseudoCameraCmdResult PSEUDO_CAMERA_ACT_FAIL_IN_TAKING_PHOTO;
        private int data;
        private static final PseudoCameraCmdResult[] krI;

        static {
        }

        private PseudoCameraCmdResult(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static PseudoCameraCmdResult find(int v) {
        }

        public byte value() {
        }

        public static PseudoCameraCmdResult valueOf(String s) {
            return (PseudoCameraCmdResult)Enum.valueOf(PseudoCameraCmdResult.class, s);
        }

        public static PseudoCameraCmdResult[] values() {
        }
    }

    private PseudoCameraCmd krG;
    private int mTimeOut;

    public DataEyeSetPseudoCameraControl LZ(int v) {
        this.mTimeOut = v;
        return this;
    }

    public DataEyeSetPseudoCameraControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PseudoCameraCmd dataEyeSetPseudoCameraControl$PseudoCameraCmd0) {
        this.krG = dataEyeSetPseudoCameraControl$PseudoCameraCmd0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public PseudoCameraCmdResult getPseudoCameraCmdResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

