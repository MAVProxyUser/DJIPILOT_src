package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.WatermarkSettings;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraWatermark;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class WatermarkSettingWM247Module extends BaseCameraModule {
    private static final String TAG;
    private static final int mgt;

    static {
    }

    public void Ooooooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.WatermarkSettingWM247Module.2 implements DJIDataCallBack {
            final DataCameraWatermark lSj;
            final WatermarkSettingWM247Module mgu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.WatermarkSettingWM247Module.2(WatermarkSettingWM247Module watermarkSettingWM247Module0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraWatermark dataCameraWatermark0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {

        class dji.sdksharedlib.hardware.module.camera.WatermarkSettingWM247Module.3 implements DJIDataCallBack {
            final DJIDataCallBack jkz;
            final DataCameraWatermark lSj;
            final WatermarkSettingWM247Module mgu;

            dji.sdksharedlib.hardware.module.camera.WatermarkSettingWM247Module.3(DJIDataCallBack dJIDataCallBack0, DataCameraWatermark dataCameraWatermark0) {
                WatermarkSettingWM247Module.this = watermarkSettingWM247Module0;
                this.jkz = dJIDataCallBack0;
                this.lSj = dataCameraWatermark0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIDataCallBack dJIDataCallBack0 = this.jkz;
                if(dJIDataCallBack0 != null) {
                    dJIDataCallBack0.onFailure(ccode0);
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkSettings watermarkSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.WatermarkSettingWM247Module.1 implements DJIDataCallBack {
            final WatermarkSettings lSi;
            final WatermarkSettingWM247Module mgu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.WatermarkSettingWM247Module.1(WatermarkSettingWM247Module watermarkSettingWM247Module0, WatermarkSettings watermarkSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

