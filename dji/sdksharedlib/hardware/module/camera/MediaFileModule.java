package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.SettingsDefinitions.FileIndexMode;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataBaseCameraGetting;
import dji.midware.data.model.P3.DataCameraGetMediaFileCustomInfo;
import dji.midware.data.model.P3.DataCameraGetPushPlayBackParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class MediaFileModule extends BaseCameraModule {
    private static final String TAG;
    private static final int lRl;

    static {
    }

    public void OO00(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.MediaFileModule.4 implements DJIDataCallBack {
            final DataBaseCameraGetting lRX;
            final MediaFileModule mfL;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.MediaFileModule.4(MediaFileModule mediaFileModule0, DataBaseCameraGetting dataBaseCameraGetting0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("CUSTOM_INFORMATION")
    public void Ss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraGetMediaFileCustomInfo dataCameraGetMediaFileCustomInfo0 = new DataCameraGetMediaFileCustomInfo();
        ((DataCameraGetMediaFileCustomInfo)dataCameraGetMediaFileCustomInfo0.setReceiverId(this.dTr(), DataCameraGetMediaFileCustomInfo.class)).start(new DJIDataCallBack(dataCameraGetMediaFileCustomInfo0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final MediaFileModule mfL;
            final DataCameraGetMediaFileCustomInfo mfM;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.MediaFileModule.1 implements DJIDataCallBack {
            final MediaFileModule mfL;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.MediaFileModule.1(MediaFileModule mediaFileModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileIndexMode settingsDefinitions$FileIndexMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.MediaFileModule.3 implements DJIDataCallBack {
            final MediaFileModule mfL;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.MediaFileModule.3(MediaFileModule mediaFileModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushPlayBackParams dataCameraGetPushPlayBackParams0) {
    }
}

