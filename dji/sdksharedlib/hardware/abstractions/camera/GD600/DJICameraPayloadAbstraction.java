package dji.sdksharedlib.hardware.abstractions.camera.GD600;

import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.common.camera.SettingsDefinitions.OpticalZoomSpec;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushShotInfo;
import dji.midware.data.model.P3.DataPayloadGetCameraFeatureState;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class DJICameraPayloadAbstraction extends DJICameraGD600Abstraction {
    private static final String TAG;
    private int ejf;
    private static final int jOG;
    private static final int lSS;
    private static final int lST;
    private boolean lSU;
    private boolean lSV;
    private boolean lSW;
    private boolean lSX;
    private boolean lSY;
    private long lastUpdateTime;

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraPayloadAbstraction.3 implements DJIDataCallBack {
            final DJICameraPayloadAbstraction lTa;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraPayloadAbstraction.3(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, boolean z) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, int v) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, boolean z) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!CameraMode.RECORD_VIDEO.equals(settingsDefinitions$CameraMode0) && !CameraMode.SHOOT_PHOTO.equals(settingsDefinitions$CameraMode0) && !CameraMode.MEDIA_DOWNLOAD.equals(settingsDefinitions$CameraMode0)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$CameraMode0, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean byF() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean dSX() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void dSh() {
    }

    private void dTL() {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraPayloadAbstraction.1 implements DJIDataCallBack {
            final DataPayloadGetCameraFeatureState lSZ;
            final DJICameraPayloadAbstraction lTa;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraPayloadAbstraction.1(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0, DataPayloadGetCameraFeatureState dataPayloadGetCameraFeatureState0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                boolean z = this.lSZ.isDigitalZoomSupported();
                DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, z);
                boolean z1 = this.lSZ.isOpticalZoomSupported();
                DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, z1);
                boolean z2 = this.lSZ.isAdjustableFocalPointSupported();
                DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, z2);
                boolean z3 = this.lSZ.isMeteringSupported();
                DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, z3);
                boolean z4 = this.lSZ.isDownloadPaybackSupported();
                DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, z4);
                DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, Boolean.valueOf(DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa)), "IsDigitalZoomSupported");
                DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, Boolean.valueOf(this.lTa.lSV), "IsOpticalZoomSupported");
                DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, Boolean.valueOf(DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa)), "IsAdjustableFocalPointSupported");
                DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, Boolean.valueOf(DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa)), "IsMeteringModeSupported");
                this.lTa.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.lTa.lSY), "IsMediaDownloadModeSupported");
                if(!DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa)) {
                    DJISDKCacheKey dJISDKCacheKey0 = DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, "MeteringMode");
                    DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, MeteringMode.UNKNOWN, dJISDKCacheKey0);
                }
                if((DataCameraGetPushShotInfo.getInstance().isGetted()) && (this.lTa.dTz())) {
                    DataCameraGetPushShotInfo dataCameraGetPushShotInfo0 = DataCameraGetPushShotInfo.getInstance();
                    OpticalZoomSpec settingsDefinitions$OpticalZoomSpec0 = new OpticalZoomSpec(dataCameraGetPushShotInfo0.getMaxFocusDistance(DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa)), dataCameraGetPushShotInfo0.getMinFocusDistance(DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa)), dataCameraGetPushShotInfo0.getMinFocusDistanceStep(DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa)));
                    DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, settingsDefinitions$OpticalZoomSpec0, "OpticalZoomSpec");
                }
                DJICameraPayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTa, 0);
            }
        }

    }

    private void dTM() {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraPayloadAbstraction.2 implements Runnable {
            final DJICameraPayloadAbstraction lTa;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraPayloadAbstraction.2(DJICameraPayloadAbstraction dJICameraPayloadAbstraction0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean dTb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean dTz() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void destroy() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean dj(int v, int v1) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraZ3Abstraction
    public boolean isAdjustableFocalPointSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean isMediaDownloadModeSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean isOpticalZoomSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean isPlaybackSupported() {
        return false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean isTapZoomSupported() {
    }
}

