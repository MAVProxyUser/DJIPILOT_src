package dji.liveviewar.jni;

import dji.common.camera.CameraVideoStreamSource;

public class Lens {
    public static final int IR;
    public static final int WIDE;
    public static final int ZOOM;

    public static int getJniLens(CameraVideoStreamSource cameraVideoStreamSource0) {
        switch(dji.liveviewar.jni.Lens.1.$SwitchMap$dji$common$camera$CameraVideoStreamSource[cameraVideoStreamSource0.ordinal()]) {
            case 1: {
                return 0;
            }
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
            default: {
                return 0;
            }
        }
    }

    class dji.liveviewar.jni.Lens.1 {
        static final int[] $SwitchMap$dji$common$camera$CameraVideoStreamSource;

        static {
            dji.liveviewar.jni.Lens.1.$SwitchMap$dji$common$camera$CameraVideoStreamSource = new int[CameraVideoStreamSource.values().length];
            try {
                dji.liveviewar.jni.Lens.1.$SwitchMap$dji$common$camera$CameraVideoStreamSource[CameraVideoStreamSource.ZOOM.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.liveviewar.jni.Lens.1.$SwitchMap$dji$common$camera$CameraVideoStreamSource[CameraVideoStreamSource.WIDE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.liveviewar.jni.Lens.1.$SwitchMap$dji$common$camera$CameraVideoStreamSource[CameraVideoStreamSource.INFRARED_THERMAL.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

