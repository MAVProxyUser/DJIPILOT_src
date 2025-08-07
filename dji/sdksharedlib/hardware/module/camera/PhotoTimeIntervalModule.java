package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class PhotoTimeIntervalModule extends BaseCameraModule {
    private static final String TAG;
    private static final int mfW;
    private static final int mfX;

    static {
        PhotoTimeIntervalModule.TAG = PhotoTimeIntervalModule.class.getSimpleName();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.PhotoTimeIntervalModule.1 implements DJIDataCallBack {
            final PhotoTimeIntervalModule mfY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.PhotoTimeIntervalModule.1(PhotoTimeIntervalModule photoTimeIntervalModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    protected boolean dn(int v, int v1) {
    }
}

