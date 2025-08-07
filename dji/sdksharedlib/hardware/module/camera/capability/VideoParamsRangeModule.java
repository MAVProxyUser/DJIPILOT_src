package dji.sdksharedlib.hardware.module.camera.capability;

import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoStandard;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class VideoParamsRangeModule extends BaseCameraModule {
    private static final String TAG;
    private ResolutionAndFrameRate[] resolutionAndFrameRateRange;
    private VideoFileFormat[] videoFileFormatRange;
    private VideoStandard[] videoStandardRange;

    static {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.VideoParamsRangeModule.3 implements DJIParamAccessListener {
            final VideoParamsRangeModule mgQ;

            dji.sdksharedlib.hardware.module.camera.capability.VideoParamsRangeModule.3(VideoParamsRangeModule videoParamsRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoParamsRangeModule videoParamsRangeModule0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoParamsRangeModule videoParamsRangeModule0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoParamsRangeModule videoParamsRangeModule0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.addListenersForVideoStandardRange(new DJISDKCacheKey[]{this.AY("LensType")});
        this.addListenersForVideoFileFormatRange(new DJISDKCacheKey[]{this.AY("LensType")});
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJISDKCacheKey[]{KeyHelper.getCameraKey(v, "FlatCameraMode"), this.AY("LensType")});
    }

    private void addListenersForVideoFileFormatRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.VideoParamsRangeModule.2 implements DJIParamAccessListener {
            final VideoParamsRangeModule mgQ;

            dji.sdksharedlib.hardware.module.camera.capability.VideoParamsRangeModule.2(VideoParamsRangeModule videoParamsRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForVideoStandardRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.VideoParamsRangeModule.1 implements DJIParamAccessListener {
            final VideoParamsRangeModule mgQ;

            dji.sdksharedlib.hardware.module.camera.capability.VideoParamsRangeModule.1(VideoParamsRangeModule videoParamsRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dSh() {
    }

    private FlatCameraMode dWR() {
    }

    private void dXa() {
    }

    private VideoStandard[] dXb() {
    }

    private VideoFileFormat[] dXc() {
    }

    private void dXd() {
    }

    private ResolutionAndFrameRate[] dXe() {
    }

    private ResolutionAndFrameRate[] dXf() {
    }

    private ResolutionAndFrameRate[] dXg() {
    }

    private void updateVideoFileFormatRange() {
    }

    class dji.sdksharedlib.hardware.module.camera.capability.VideoParamsRangeModule.4 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;
        static final int[] mgB;

        static {
        }
    }

}

