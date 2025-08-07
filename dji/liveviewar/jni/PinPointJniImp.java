package dji.liveviewar.jni;

import dji.liveviewar.PinPoint;

public class PinPointJniImp {
    static final class LazyHolder {
        private static final PinPointJniImp INSTANCE;

        static {
        }

        static PinPointJniImp access$100() {
            return LazyHolder.INSTANCE;
        }
    }

    static {
    }

    private PinPointJniImp() {
    }

    PinPointJniImp(dji.liveviewar.jni.PinPointJniImp.1 pinPointJniImp$10) {
    }

    public static PinPointJniImp getInstance() {
    }

    public native CameraIntrinsics nativeCalculateCameraIntrinsics(int arg1, int arg2, int arg3, float arg4, float arg5, CameraFov arg6) {
    }

    public native Quaternion nativeGimbalEulerAngleToQuaternion(EulerAngle arg1) {
    }

    public native GPSPos nativePredictDronePos(GPSPos arg1, Vector3 arg2, float arg3) {
    }

    public native PinPoint nativeProjectGpsPointToLiveview(GPSPos arg1, GPSPos arg2, Quaternion arg3, CameraIntrinsics arg4) {
    }

    public native Quaternion nativeQNaviToGGround(float arg1, Quaternion arg2) {
    }

    class dji.liveviewar.jni.PinPointJniImp.1 {
    }

}

