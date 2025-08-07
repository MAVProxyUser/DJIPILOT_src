package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.CustomExpandNameSettings;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetCustomDirName;
import dji.midware.data.model.P3.DataCameraGetCustomFileName;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class CustomFileNameModule extends BaseCameraModule {
    private static final String TAG;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomExpandNameSettings customExpandNameSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.CustomFileNameModule.3 implements DJIDataCallBack {
            final CustomFileNameModule mfu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.CustomFileNameModule.3(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                CustomFileNameModule.this = customFileNameModule0;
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
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomExpandNameSettings customExpandNameSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.CustomFileNameModule.1 implements DJIDataCallBack {
            final CustomFileNameModule mfu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.CustomFileNameModule.1(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                CustomFileNameModule.this = customFileNameModule0;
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

    public void eG(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.CustomFileNameModule.2 implements DJIDataCallBack {
            final CustomFileNameModule mfu;
            final DataCameraGetCustomFileName mfv;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.CustomFileNameModule.2(CustomFileNameModule customFileNameModule0, DataCameraGetCustomFileName dataCameraGetCustomFileName0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void eH(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.CustomFileNameModule.4 implements DJIDataCallBack {
            final CustomFileNameModule mfu;
            final DataCameraGetCustomDirName mfw;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.CustomFileNameModule.4(CustomFileNameModule customFileNameModule0, DataCameraGetCustomDirName dataCameraGetCustomDirName0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

