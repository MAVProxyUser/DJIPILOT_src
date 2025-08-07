package dji.sdksharedlib.hardware.module.camera;

import android.graphics.PointF;
import android.graphics.RectF;
import dji.common.camera.SettingsDefinitions.TemperatureUnit;
import dji.common.camera.ThermalMeasurementMode;
import dji.common.error.DJICameraError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraTauAreaAxis;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class MeteringTemperatureModule extends BaseCameraModule {
    private static final String TAG;
    private static float lTN;

    static {
        MeteringTemperatureModule.TAG = MeteringTemperatureModule.class.getSimpleName();
        MeteringTemperatureModule.lTN = 10000.0f;
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.MeteringTemperatureModule.2 implements DJIDataCallBack {
            final MeteringTemperatureModule mfQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.MeteringTemperatureModule.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                MeteringTemperatureModule.this = meteringTemperatureModule0;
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

    @Setter("ThermalMeteringArea")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(CacheHelper.toBool(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.componentIndex, this.lIJ, "ThermalIsFFCModeSupported"))) {
            if(rectF0.left >= 0.0f && rectF0.left <= 1.0f && rectF0.top >= 0.0f && rectF0.top <= 1.0f && rectF0.right >= 0.0f && rectF0.right <= 1.0f && rectF0.bottom >= 0.0f && rectF0.bottom <= 1.0f) {
                DataCameraTauAreaAxis dataCameraTauAreaAxis0 = new DataCameraTauAreaAxis();
                dataCameraTauAreaAxis0.setReceiverId(this.dTr());
                dataCameraTauAreaAxis0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((short)(((int)(rectF0.left * MeteringTemperatureModule.lTN)))), ((short)(((int)(rectF0.top * MeteringTemperatureModule.lTN)))), ((short)(((int)(rectF0.right * MeteringTemperatureModule.lTN)))), ((short)(((int)(rectF0.bottom * MeteringTemperatureModule.lTN)))));
                dataCameraTauAreaAxis0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                    final MeteringTemperatureModule mfQ;
                    final InnerCallback val$callback;

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                });
                return;
            }
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_PARAM_INVALID);
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TemperatureUnit settingsDefinitions$TemperatureUnit0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode thermalMeasurementMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.MeteringTemperatureModule.1 implements DJIDataCallBack {
            final MeteringTemperatureModule mfQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.MeteringTemperatureModule.1(MeteringTemperatureModule meteringTemperatureModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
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

