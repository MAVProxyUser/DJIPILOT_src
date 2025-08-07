package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.LaserServiceMode;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraSetLaserServiceMode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class LaserServicelModule extends BaseCameraModule {
    private static final String TAG;

    static {
        LaserServicelModule.TAG = LaserServicelModule.class.getSimpleName();
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Setter("LaserCtrlEnabled")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LaserServiceMode laserServiceMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraSetLaserServiceMode dataCameraSetLaserServiceMode0 = new DataCameraSetLaserServiceMode();
        dataCameraSetLaserServiceMode0.setReceiverId(this.dTr());
        dataCameraSetLaserServiceMode0.JZ(laserServiceMode0.value()).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final LaserServicelModule mfJ;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }
}

