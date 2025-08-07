package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.SettingsDefinitions.ThermalFFCMode;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class ThermalFFCModule extends BaseCameraModule {
    private static final String TAG;

    static {
        ThermalFFCModule.TAG = "ThermalFFCModule";
    }

    public void Wwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalFFCModule.2 implements DJIDataCallBack {
            final ThermalFFCModule mgp;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalFFCModule.2(ThermalFFCModule thermalFFCModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalFFCMode settingsDefinitions$ThermalFFCMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalFFCModule.1 implements DJIDataCallBack {
            final ThermalFFCModule mgp;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalFFCModule.1(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                ThermalFFCModule.this = thermalFFCModule0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }
}

