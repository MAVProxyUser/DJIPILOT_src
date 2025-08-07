package dji.sdksharedlib.hardware.module.camera.capability;

import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.GainModeTemperatureRange;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.common.error.DJIError;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.Arrays;

public class ThermalParamsRangeModule extends BaseCameraModule {
    private static final String TAG;
    private DisplayMode[] displayModeRange;
    private Float[] mgN;
    private GainModeTemperatureRange mgO;
    private ThermalPalette[] thermalPaletteRange;

    static {
        ThermalParamsRangeModule.TAG = ThermalParamsRangeModule.class.getSimpleName();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.ThermalParamsRangeModule.4 implements DJIParamAccessListener {
            final ThermalParamsRangeModule mgP;

            dji.sdksharedlib.hardware.module.camera.capability.ThermalParamsRangeModule.4(ThermalParamsRangeModule thermalParamsRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.ThermalParamsRangeModule.2 implements DJIParamAccessListener {
            final ThermalParamsRangeModule mgP;

            dji.sdksharedlib.hardware.module.camera.capability.ThermalParamsRangeModule.2(ThermalParamsRangeModule thermalParamsRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalParamsRangeModule thermalParamsRangeModule0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalParamsRangeModule thermalParamsRangeModule0) {
    }

    static GainModeTemperatureRange Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalParamsRangeModule thermalParamsRangeModule0, GainModeTemperatureRange settingsDefinitions$GainModeTemperatureRange0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalParamsRangeModule thermalParamsRangeModule0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJISDKCacheKey[]{this.AY("LensType")});
        this.addListenersForThermalPaletteRange(new DJISDKCacheKey[]{this.AY("LensType")});
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJISDKCacheKey[]{this.AY("ThermalGainMode")});
    }

    private void addListenersForThermalPaletteRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.ThermalParamsRangeModule.3 implements DJIParamAccessListener {
            final ThermalParamsRangeModule mgP;

            dji.sdksharedlib.hardware.module.camera.capability.ThermalParamsRangeModule.3(ThermalParamsRangeModule thermalParamsRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                ThermalParamsRangeModule.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mgP);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dSh() {
    }

    private void dWW() {
    }

    private DisplayMode[] dWX() {
    }

    private void dWY() {
    }

    private ThermalPalette[] dWZ() {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
        super.dej();
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.componentIndex, this.lIJ, "ThermalGainModeTemperatureRange", new DJIGetCallback() {
            final ThermalParamsRangeModule mgP;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    private void updateThermalPaletteRange() {
        ThermalPalette[] arr_settingsDefinitions$ThermalPalette = this.dWZ();
        if(arr_settingsDefinitions$ThermalPalette == null) {
            return;
        }
        if(this.thermalPaletteRange != null && (Arrays.deepEquals(this.thermalPaletteRange, arr_settingsDefinitions$ThermalPalette))) {
            return;
        }
        this.thermalPaletteRange = arr_settingsDefinitions$ThermalPalette;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$ThermalPalette, this.AY("ThermalPaletteRange"));
    }

    class dji.sdksharedlib.hardware.module.camera.capability.ThermalParamsRangeModule.5 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;

        static {
        }
    }

}

