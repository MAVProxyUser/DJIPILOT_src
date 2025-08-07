package dji.sdksharedlib.hardware.module.camera.capability;

import dji.common.camera.SettingsDefinitions.Aperture;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class ApertureRangeModule extends BaseCameraModule {
    private static final String TAG;
    private Aperture[] mgx;

    static {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ApertureRangeModule apertureRangeModule0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    private void addListenersForApertureRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        this.addListener(new DJIParamAccessListener() {
            final ApertureRangeModule mgy;

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }, arr_dJISDKCacheKey);
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dSh() {
        super.dSh();
        this.updateApertureRange();
    }

    private Aperture[] dWq() {
    }

    private void updateApertureRange() {
    }
}

