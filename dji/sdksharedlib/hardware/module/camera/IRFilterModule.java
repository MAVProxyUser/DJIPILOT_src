package dji.sdksharedlib.hardware.module.camera;

import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraIRCEnable;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class IRFilterModule extends BaseCameraModule {
    private static final String TAG;

    static {
    }

    @Getter("IRCEnable")
    public void Uuuuuuuuuuuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraIRCEnable dataCameraIRCEnable0 = new DataCameraIRCEnable();
        dataCameraIRCEnable0.qV(false);
        dataCameraIRCEnable0.setReceiverId(this.dTr());
        dataCameraIRCEnable0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, dataCameraIRCEnable0) {
            final DataCameraIRCEnable lSR;
            final IRFilterModule mfG;
            final InnerCallback val$callback;

            {
                IRFilterModule.this = iRFilterModule0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lSR = dataCameraIRCEnable0;
                super();
            }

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

    public void Wwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }
}

