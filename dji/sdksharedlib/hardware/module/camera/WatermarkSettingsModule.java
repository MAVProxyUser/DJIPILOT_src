package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.CameraWatermarkLocation;
import dji.common.camera.LengthUnit;
import dji.common.camera.LonLatFormat;
import dji.common.camera.WatermarkDisplayContentSettings.Builder;
import dji.common.camera.WatermarkDisplayContentSettings;
import dji.common.camera.WatermarkSettings;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraWatermark;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class WatermarkSettingsModule extends BaseCameraModule {
    private static final String TAG;
    private static final int mgt;
    private static final int mgv;

    static {
    }

    @Getter("WatermarkUserCustomInfo")
    public void Ooooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraWatermark dataCameraWatermark0 = new DataCameraWatermark();
        ((DataCameraWatermark)dataCameraWatermark0.rI(true).Lf(WatermarkSettingsModule.mgt).setReceiverId(this.dTr(), DataCameraWatermark.class)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, dataCameraWatermark0) {
            final DataCameraWatermark lSj;
            final WatermarkSettingsModule mgw;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Getter("WatermarkDisplayContentSettings")
    public void Oooooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraWatermark dataCameraWatermark0 = new DataCameraWatermark();
        ((DataCameraWatermark)dataCameraWatermark0.rI(true).Lf(WatermarkSettingsModule.mgt).setReceiverId(this.dTr(), DataCameraWatermark.class)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, dataCameraWatermark0) {
            final DataCameraWatermark lSj;
            final WatermarkSettingsModule mgw;
            final InnerCallback val$callback;

            {
                WatermarkSettingsModule.this = watermarkSettingsModule0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lSj = dataCameraWatermark0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                WatermarkDisplayContentSettings watermarkDisplayContentSettings0 = new Builder().isCameraSnEnabled(this.lSj.isCameraSnEnabled()).isCameraTypeEnabled(this.lSj.isCameraTypeEnabled()).isDateTimeEnabled(this.lSj.isDateTimeEnabled()).isDroneSnEnabled(this.lSj.isDroneSnEnabled()).isDroneTypeEnabled(this.lSj.drh()).isGPSAltitudeEnabled(this.lSj.drj()).isGPSLonLatEnabled(this.lSj.dri()).isTimeZoneEnabled(this.lSj.isTimeZoneEnabled()).isUserCustomStringEnabled(this.lSj.drk()).isManufacturerEnabled(this.lSj.isManufacturerEnabled()).lengthUnit(LengthUnit.find(this.lSj.dro())).lonLatFormat(LonLatFormat.find(this.lSj.drp())).cameraWatermarkLocation(CameraWatermarkLocation.find(this.lSj.drn())).build();
                CallbackUtils.onSuccess(this.val$callback, watermarkDisplayContentSettings0);
            }
        });
    }

    public void Ooooooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.WatermarkSettingsModule.2 implements DJIDataCallBack {
            final DataCameraWatermark lSj;
            final WatermarkSettingsModule mgw;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.WatermarkSettingsModule.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraWatermark dataCameraWatermark0) {
                WatermarkSettingsModule.this = watermarkSettingsModule0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lSj = dataCameraWatermark0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                WatermarkSettings watermarkSettings0 = new WatermarkSettings(this.lSj.drf(), this.lSj.dre(), this.lSj.drg());
                CallbackUtils.onSuccess(this.val$callback, watermarkSettings0);
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {

        class dji.sdksharedlib.hardware.module.camera.WatermarkSettingsModule.7 implements DJIDataCallBack {
            final DJIDataCallBack jkz;
            final DataCameraWatermark lSj;
            final WatermarkSettingsModule mgw;

            dji.sdksharedlib.hardware.module.camera.WatermarkSettingsModule.7(WatermarkSettingsModule watermarkSettingsModule0, DJIDataCallBack dJIDataCallBack0, DataCameraWatermark dataCameraWatermark0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.WatermarkSettingsModule.5 implements DJIDataCallBack {
            final String lSm;
            final WatermarkSettingsModule mgw;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.WatermarkSettingsModule.5(WatermarkSettingsModule watermarkSettingsModule0, String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkDisplayContentSettings watermarkDisplayContentSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.WatermarkSettingsModule.3 implements DJIDataCallBack {
            final WatermarkDisplayContentSettings lSk;
            final WatermarkSettingsModule mgw;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.WatermarkSettingsModule.3(WatermarkSettingsModule watermarkSettingsModule0, WatermarkDisplayContentSettings watermarkDisplayContentSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkSettings watermarkSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.WatermarkSettingsModule.1 implements DJIDataCallBack {
            final WatermarkSettings lSi;
            final WatermarkSettingsModule mgw;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.WatermarkSettingsModule.1(WatermarkSettingsModule watermarkSettingsModule0, WatermarkSettings watermarkSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

