package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.LogExportState.Builder;
import dji.common.camera.SettingsDefinitions.LogExportError;
import dji.common.camera.SettingsDefinitions.LogExportStatus;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushLogExportStatus;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class LogExportModule extends BaseCameraModule {
    private static final String TAG;

    static {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        DJIEventBusUtil.register(this);
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void eI(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.LogExportModule.1 implements DJIDataCallBack {
            final LogExportModule mfK;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.LogExportModule.1(LogExportModule logExportModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void eJ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.LogExportModule.2 implements DJIDataCallBack {
            final LogExportModule mfK;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.LogExportModule.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                LogExportModule.this = logExportModule0;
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

    public void eK(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.LogExportModule.3 implements DJIDataCallBack {
            final LogExportModule mfK;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.LogExportModule.3(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                LogExportModule.this = logExportModule0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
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
        }

    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushLogExportStatus dataCameraGetPushLogExportStatus0) {
        if(dataCameraGetPushLogExportStatus0 != null && (dataCameraGetPushLogExportStatus0.isGetted()) && (this.Gn(dataCameraGetPushLogExportStatus0.getSenderId()))) {
            LogExportStatus settingsDefinitions$LogExportStatus0 = LogExportStatus.find(dataCameraGetPushLogExportStatus0.getStatus());
            LogExportError settingsDefinitions$LogExportError0 = LogExportError.find(dataCameraGetPushLogExportStatus0.getError());
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder().progress(dataCameraGetPushLogExportStatus0.getProgress()).status(settingsDefinitions$LogExportStatus0).error(settingsDefinitions$LogExportError0).build(), this.AY("LogExportState"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(settingsDefinitions$LogExportStatus0 == LogExportStatus.IN_PROGRESS), this.AY("IsLogExporting"));
        }
    }
}

