package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class AntiFlickerModule extends BaseCameraModule {
    private static final String TAG;

    static {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        DJIEventBusUtil.register(this);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.AntiFlickerModule.1 implements DJIDataCallBack {
            final AntiFlickerModule mfp;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.AntiFlickerModule.1(AntiFlickerModule antiFlickerModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }
}

