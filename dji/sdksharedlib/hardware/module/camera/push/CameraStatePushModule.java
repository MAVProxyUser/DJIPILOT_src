package dji.sdksharedlib.hardware.module.camera.push;

import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SystemState.Builder;
import dji.common.error.DJIError;
import dji.internal.version.DJIVersionCamera;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushRecordingName;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataEyeGetPushPseudoCameraParams;
import dji.midware.data.model.P3.DataEyeGetPushPseudoCameraShotState;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.media.event.BokehEvent;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class CameraStatePushModule extends BaseCameraModule {
    private Builder jqa;
    private boolean lRB;
    private static final int mgR;

    protected CameraMode Tj(int v) {
    }

    protected PhotoPanoramaMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStatePushModule cameraStatePushModule0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStatePushModule cameraStatePushModule0, boolean z) {
    }

    protected ShootPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {
    }

    protected ShootPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {
    }

    private boolean dTq() {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DJIVersionCamera dJIVersionCamera0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushRecordingName dataCameraGetPushRecordingName0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {
        if(dataEyeGetPushPseudoCameraParams0 != null && (dataEyeGetPushPseudoCameraParams0.isGetted())) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataEyeGetPushPseudoCameraParams0);
        }
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPseudoCameraShotState dataEyeGetPushPseudoCameraShotState0) {
    }

    public void onEvent3BackgroundThread(BokehEvent bokehEvent0) {
    }

    protected void updateCameraStateInfo(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    private void vM(boolean z) {

        class dji.sdksharedlib.hardware.module.camera.push.CameraStatePushModule.2 implements DJIDataCallBack {
            final CameraStatePushModule mgS;

            dji.sdksharedlib.hardware.module.camera.push.CameraStatePushModule.2(CameraStatePushModule cameraStatePushModule0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.sdksharedlib.hardware.module.camera.push.CameraStatePushModule.1 implements DJIGetCallback {
            final CameraStatePushModule mgS;

            dji.sdksharedlib.hardware.module.camera.push.CameraStatePushModule.1(CameraStatePushModule cameraStatePushModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {

                class dji.sdksharedlib.hardware.module.camera.push.CameraStatePushModule.1.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.module.camera.push.CameraStatePushModule.1 mgT;

                    dji.sdksharedlib.hardware.module.camera.push.CameraStatePushModule.1.1(dji.sdksharedlib.hardware.module.camera.push.CameraStatePushModule.1 cameraStatePushModule$10) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }

    }
}

