package dji.liveviewar;

import dji.common.airlink.PhysicalSource;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.ThermalDigitalZoomFactor;
import dji.common.error.DJIError;
import dji.internal.PackInfo.PackType;
import dji.liveviewar.jni.CameraFov;
import dji.liveviewar.jni.EulerAngle;
import dji.liveviewar.jni.GPSPos;
import dji.liveviewar.jni.PinPointJniImp;
import dji.liveviewar.jni.Quaternion;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class PinArImp implements PinAr {
    private float HC(int v) {
        CameraMode settingsDefinitions$CameraMode0 = (CameraMode)CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "Mode");
        if(settingsDefinitions$CameraMode0 == CameraMode.SHOOT_PHOTO) {
            return 1.333333f;
        }
        return settingsDefinitions$CameraMode0 == CameraMode.RECORD_VIDEO ? 1.777778f : 0.0f;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
    }

    private Quaternion Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
        float[] arr_f;
        Quaternion quaternion0;
        Boolean boolean1;
        int v = this.Wwwwwwwwwwwwwwwwwwwwwwwwww(physicalSource0);
        if(!DataGimbalGetPushParams.getInstance().isGetted(v)) {
            return null;
        }
        Boolean boolean0 = Boolean.valueOf(false);
        try {
            boolean1 = (Boolean)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("IsSimulatorStarted", Boolean.valueOf(false));
        }
        catch(Exception unused_ex) {
            quaternion0 = null;
            boolean1 = boolean0;
            goto label_21;
        }
        try {
            arr_f = DataGimbalGetPushParams.getInstance().getQuaternionMeas(v);
            quaternion0 = new Quaternion();
        }
        catch(Exception unused_ex) {
            quaternion0 = null;
            goto label_21;
        }
        try {
            quaternion0.w = arr_f[0];
            quaternion0.x = arr_f[1];
            quaternion0.y = arr_f[2];
            quaternion0.z = arr_f[3];
            if(physicalSource0 == PhysicalSource.TOP_CAM) {
                quaternion0.rotate180OnRoll();
            }
        }
        catch(Exception unused_ex) {
        }
    label_21:
        if(quaternion0 != null && (quaternion0.checkValid()) && !boolean1.booleanValue()) {
            return quaternion0;
        }
        EulerAngle eulerAngle0 = new EulerAngle();
        eulerAngle0.pitch = (float)(((double)DataGimbalGetPushParams.getInstance().getPitch(v)) * 0.1);
        eulerAngle0.roll = (float)(((double)DataGimbalGetPushParams.getInstance().getRoll(v)) * 0.1);
        eulerAngle0.yaw = (float)(((double)DataGimbalGetPushParams.getInstance().getYaw(v)) * 0.1);
        return PinPointJniImp.getInstance().nativeGimbalEulerAngleToQuaternion(eulerAngle0);
    }

    private CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
    }

    private PinPoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPSPos gPSPos0, PhysicalSource physicalSource0) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalDigitalZoomFactor settingsDefinitions$ThermalDigitalZoomFactor0) {
    }

    private PinPoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, float f, float f1, CameraFov cameraFov0, GPSPos gPSPos0, GPSPos gPSPos1, Quaternion quaternion0) {
    }

    private PinPoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPSPos gPSPos0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinArImp pinArImp0) {
        pinArImp0.dhx();
    }

    @Override  // dji.liveviewar.PinAr
    public PinPoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPSPos gPSPos0, PhysicalSource physicalSource0) {
    }

    @Override  // dji.liveviewar.PinAr
    public void destroy() {
    }

    private Quaternion dhw() {
    }

    private void dhx() {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, "SubscribePack", new DJIActionCallback() {
            final PinArImp jOT;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[]{PackType.IMU_COORDINATE_TRAN});
    }

    private void dhy() {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, "UnsubscribePack", new DJIActionCallback() {
            final PinArImp jOT;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[]{PackType.IMU_COORDINATE_TRAN});
    }

    private void init() {

        class dji.liveviewar.PinArImp.1 implements DJIParamAccessListener {
            final PinArImp jOT;

            dji.liveviewar.PinArImp.1() {
                PinArImp.this = pinArImp0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    class dji.liveviewar.PinArImp.4 {
        static final int[] jOU;
        static final int[] jOV;

        static {
            dji.liveviewar.PinArImp.4.jOV = new int[ThermalDigitalZoomFactor.values().length];
            try {
                dji.liveviewar.PinArImp.4.jOV[ThermalDigitalZoomFactor.X_1.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.liveviewar.PinArImp.4.jOV[ThermalDigitalZoomFactor.X_2.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.liveviewar.PinArImp.4.jOV[ThermalDigitalZoomFactor.X_4.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.liveviewar.PinArImp.4.jOV[ThermalDigitalZoomFactor.X_8.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.liveviewar.PinArImp.4.jOU = new int[PhysicalSource.values().length];
            try {
                dji.liveviewar.PinArImp.4.jOU[PhysicalSource.FPV_CAM.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.liveviewar.PinArImp.4.jOU[PhysicalSource.LEFT_CAM.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.liveviewar.PinArImp.4.jOU[PhysicalSource.RIGHT_CAM.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.liveviewar.PinArImp.4.jOU[PhysicalSource.TOP_CAM.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

