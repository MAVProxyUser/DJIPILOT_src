package dji.sdksharedlib.hardware.module.camera.capability;

import dji.common.camera.CameraUtils;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.Arrays;

public class ExposureRangeModule extends BaseCameraModule {
    private static final String TAG;
    private ExposureCompensation[] exposureCompensationRange;
    private ExposureMode[] exposureModeRange;

    static {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureRangeModule exposureRangeModule0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureRangeModule exposureRangeModule0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.addListenersForExposureModeRange(new DJISDKCacheKey[]{this.AY("LensType")});
        this.addListenersForExposureCompensationRange(new DJISDKCacheKey[]{this.AY("LensType"), this.AY("ExposureMode")});
    }

    private void addListenersForExposureCompensationRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        this.addListener(new DJIParamAccessListener() {
            final ExposureRangeModule mgA;

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }, arr_dJISDKCacheKey);
    }

    private void addListenersForExposureModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.ExposureRangeModule.1 implements DJIParamAccessListener {
            final ExposureRangeModule mgA;

            dji.sdksharedlib.hardware.module.camera.capability.ExposureRangeModule.1(ExposureRangeModule exposureRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dSh() {
        super.dSh();
        CameraUtils.getLensType(this.componentIndex, this.lIJ);
        this.updateExposureModeRange();
        this.updateExposureCompensationRange();
    }

    private ExposureMode[] dWt() {
    }

    private ExposureMode[] dWu() {
    }

    private ExposureCompensation[] dWv() {
    }

    private static ExposureCompensation[] defaultExposureCompensationList() {
    }

    private void updateExposureCompensationRange() {
        ExposureCompensation[] arr_settingsDefinitions$ExposureCompensation = this.dWv();
        if(arr_settingsDefinitions$ExposureCompensation == null) {
            return;
        }
        if(this.exposureCompensationRange != null && (Arrays.deepEquals(this.exposureCompensationRange, arr_settingsDefinitions$ExposureCompensation))) {
            return;
        }
        this.exposureCompensationRange = arr_settingsDefinitions$ExposureCompensation;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$ExposureCompensation, this.AY("ExposureCompensationRange"));
    }

    private void updateExposureModeRange() {
    }

    class dji.sdksharedlib.hardware.module.camera.capability.ExposureRangeModule.3 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;
        static final int[] mgB;

        static {
        }
    }

}

