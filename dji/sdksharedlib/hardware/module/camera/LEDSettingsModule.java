package dji.sdksharedlib.hardware.module.camera;

import dji.common.flightcontroller.DJIMultiLEDControlMode;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetForeArmLed;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class LEDSettingsModule extends BaseCameraModule {
    private static final String TAG;

    static {
    }

    public void Sssssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.LEDSettingsModule.5 implements DJIDataCallBack {
            final DataCameraGetForeArmLed lSe;
            final LEDSettingsModule mfH;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.LEDSettingsModule.5(LEDSettingsModule lEDSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetForeArmLed dataCameraGetForeArmLed0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.LEDSettingsModule.2 implements DJIDataCallBack {
            final LEDSettingsModule mfH;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.LEDSettingsModule.2(LEDSettingsModule lEDSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.LEDSettingsModule.1 implements DJIDataCallBack {
            final LEDSettingsModule mfH;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.LEDSettingsModule.1(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                LEDSettingsModule.this = lEDSettingsModule0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiLEDControlMode dJIMultiLEDControlMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.LEDSettingsModule.4 implements DJIDataCallBack {
            final LEDSettingsModule mfH;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.LEDSettingsModule.4(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                LEDSettingsModule.this = lEDSettingsModule0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsSettings lEDsSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.LEDSettingsModule.3 implements DJIDataCallBack {
            final LEDSettingsModule mfH;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.LEDSettingsModule.3(LEDSettingsModule lEDSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

