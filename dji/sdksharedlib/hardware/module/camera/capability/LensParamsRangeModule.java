package dji.sdksharedlib.hardware.module.camera.capability;

import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.WhiteBalancePreset;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.Arrays;

public class LensParamsRangeModule extends BaseCameraModule {
    private static final String TAG;
    private AntiFlickerFrequency[] mgF;
    private WhiteBalancePreset[] mgG;
    private CameraColor[] mgH;

    static {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.LensParamsRangeModule.3 implements DJIParamAccessListener {
            final LensParamsRangeModule mgI;

            dji.sdksharedlib.hardware.module.camera.capability.LensParamsRangeModule.3(LensParamsRangeModule lensParamsRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LensParamsRangeModule lensParamsRangeModule0) {
        lensParamsRangeModule0.dWD();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.LensParamsRangeModule.2 implements DJIParamAccessListener {
            final LensParamsRangeModule mgI;

            dji.sdksharedlib.hardware.module.camera.capability.LensParamsRangeModule.2() {
                LensParamsRangeModule.this = lensParamsRangeModule0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                LensParamsRangeModule.this.dWF();
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.addListenersForAntiFlickerRange(new DJISDKCacheKey[]{this.AY("LensType")});
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJISDKCacheKey[]{this.AY("LensType")});
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJISDKCacheKey[]{this.AY("LensType")});
    }

    private void addListenersForAntiFlickerRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.LensParamsRangeModule.1 implements DJIParamAccessListener {
            final LensParamsRangeModule mgI;

            dji.sdksharedlib.hardware.module.camera.capability.LensParamsRangeModule.1(LensParamsRangeModule lensParamsRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dSh() {
        super.dSh();
        this.dWD();
        this.dWF();
        this.dWH();
    }

    private void dWD() {
    }

    private AntiFlickerFrequency[] dWE() {
    }

    private void dWF() {
        WhiteBalancePreset[] arr_settingsDefinitions$WhiteBalancePreset = this.dWG();
        if(arr_settingsDefinitions$WhiteBalancePreset == null) {
            return;
        }
        if(this.mgG != null && (Arrays.deepEquals(this.mgG, arr_settingsDefinitions$WhiteBalancePreset))) {
            return;
        }
        this.mgG = arr_settingsDefinitions$WhiteBalancePreset;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$WhiteBalancePreset, this.AY("WhiteBalancePresentRange"));
    }

    private WhiteBalancePreset[] dWG() {
    }

    private void dWH() {
    }

    private CameraColor[] dWI() {
    }

    class dji.sdksharedlib.hardware.module.camera.capability.LensParamsRangeModule.4 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;

        static {
        }
    }

}

