package dji.sdksharedlib.hardware.module.camera.push;

import dji.common.camera.SettingsDefinitions.GainModeTemperatureRange;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraTauGainModeTemperatureRange;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class ThermalGainModeTemperatureRangeModule extends BaseCameraModule {
    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GainModeTemperatureRange settingsDefinitions$GainModeTemperatureRange0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void eQ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.push.ThermalGainModeTemperatureRangeModule.1 implements DJIDataCallBack {
            final DataCameraTauGainModeTemperatureRange mgW;
            final ThermalGainModeTemperatureRangeModule mgX;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.push.ThermalGainModeTemperatureRangeModule.1(ThermalGainModeTemperatureRangeModule thermalGainModeTemperatureRangeModule0, DataCameraTauGainModeTemperatureRange dataCameraTauGainModeTemperatureRange0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

