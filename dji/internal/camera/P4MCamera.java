package dji.internal.camera;

import dji.common.camera.MultispectralExposureState.Callback;
import dji.common.camera.MultispectralStoragePhotoSettings;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.common.camera.SettingsDefinitions.MultispectralDisplayMode;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class P4MCamera extends BaseCamera implements DJIParamAccessListener {
    private DJISDKCacheKey jrP;

    public P4MCamera() {
        this.jrP = KeyHelper.getCameraKey(this.index, "MultispectralExposureStates");
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, false, new DJISDKCacheKey[]{this.jrP});
    }

    private void cYu() {
    }

    @Override  // dji.sdk.camera.Camera
    public void getMultispectralAELock(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("MultispectralAELock", commonCallbacks$CompletionCallbackWith0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void getMultispectralDisplayMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getMultispectralExposureCompensation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getMultispectralExposureMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getMultispectralMeteringMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getMultispectralShutterSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getMultispectralStoragePhotoSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMultispectralAELock(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMultispectralDisplayMode(MultispectralDisplayMode settingsDefinitions$MultispectralDisplayMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMultispectralExposureCompensation(ExposureCompensation settingsDefinitions$ExposureCompensation0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ExposureCompensation0, "MultispectralExposureCompensation", commonCallbacks$CompletionCallback0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void setMultispectralExposureMode(ExposureMode settingsDefinitions$ExposureMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMultispectralExposureStateCallback(Callback multispectralExposureState$Callback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMultispectralMeteringMode(MeteringMode settingsDefinitions$MeteringMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$MeteringMode0, "MultispectralMeteringMode", commonCallbacks$CompletionCallback0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void setMultispectralShutterSpeed(ShutterSpeed settingsDefinitions$ShutterSpeed0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMultispectralStoragePhotoSettings(MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

