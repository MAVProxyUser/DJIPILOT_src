package dji.sdksharedlib.hardware.module.camera.capability;

import dji.common.camera.CameraUtils;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.LensType;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.internal.logics.CommonUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class PhotoParamsRangeModule extends BaseCameraModule {
    private static final String TAG;
    private PhotoAspectRatio[] photoAspectRatioRange;
    private PhotoFileFormat[] photoFileFormatRange;

    static {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoParamsRangeModule photoParamsRangeModule0) {
        photoParamsRangeModule0.dWN();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoParamsRangeModule photoParamsRangeModule0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    private void addListenersForPhotoAspectRatioRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.PhotoParamsRangeModule.2 implements DJIParamAccessListener {
            final PhotoParamsRangeModule mgJ;

            dji.sdksharedlib.hardware.module.camera.capability.PhotoParamsRangeModule.2(PhotoParamsRangeModule photoParamsRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                PhotoParamsRangeModule.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mgJ);
            }
        }

    }

    private void addListenersForPhotoFileFormatRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.PhotoParamsRangeModule.1 implements DJIParamAccessListener {
            final PhotoParamsRangeModule mgJ;

            dji.sdksharedlib.hardware.module.camera.capability.PhotoParamsRangeModule.1(PhotoParamsRangeModule photoParamsRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dSh() {
        super.dSh();
        this.dWL();
        this.dWN();
    }

    private void dWL() {
    }

    private PhotoFileFormat[] dWM() {
        CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(this.componentIndex);
        int v = CommonUtil.getCurrentLensIndex(this.componentIndex);
        if(settingsDefinitions$CameraType0 == null) {
            return null;
        }
        switch(dji.sdksharedlib.hardware.module.camera.capability.PhotoParamsRangeModule.3.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[settingsDefinitions$CameraType0.ordinal()]) {
            case 1: 
            case 2: 
            case 3: {
                return v == LensType.INFRARED_THERMAL.value() ? new PhotoFileFormat[]{PhotoFileFormat.RADIOMETRIC_JPEG} : new PhotoFileFormat[]{PhotoFileFormat.JPEG};
            }
            default: {
                return null;
            }
        }
    }

    private void dWN() {
    }

    private PhotoAspectRatio[] dWO() {
        CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(this.componentIndex);
        if(settingsDefinitions$CameraType0 == null) {
            return null;
        }
        switch(dji.sdksharedlib.hardware.module.camera.capability.PhotoParamsRangeModule.3.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[settingsDefinitions$CameraType0.ordinal()]) {
            case 1: 
            case 2: 
            case 3: {
                return new PhotoAspectRatio[]{PhotoAspectRatio.RATIO_4_3};
            }
            default: {
                return null;
            }
        }
    }

    class dji.sdksharedlib.hardware.module.camera.capability.PhotoParamsRangeModule.3 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;

        static {
        }
    }

}

