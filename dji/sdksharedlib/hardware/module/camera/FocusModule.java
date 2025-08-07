package dji.sdksharedlib.hardware.module.camera;

import android.graphics.PointF;
import dji.common.camera.FocusAssistantSettings;
import dji.common.camera.FocusState.Builder;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushShotInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.module.configs.FocusConfig;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class FocusModule extends BaseCameraModule {
    private static final String TAG;
    private Builder jqj;
    private int lRP;
    private int lRQ;
    private boolean mfA;
    private boolean mfB;
    private boolean mfz;

    static {
    }

    public FocusModule(FocusConfig focusConfig0) {
        this.lRP = -1;
        this.lRQ = -1;
        this.mfz = focusConfig0.dTj();
        this.mfA = focusConfig0.dTk();
        this.mfB = focusConfig0.isAFCSupported();
    }

    @Getter("FocusRingValueUpperBound")
    public void Sssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        int v = DataCameraGetPushShotInfo.getInstance().getShotFocusMaxStroke(this.getExpectedSenderIdByIndex());
        this.lRQ = v;
        CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, Integer.valueOf(v));
    }

    public void Wwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.FocusModule.3 implements DJIDataCallBack {
            final FocusModule mfC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.FocusModule.3(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FocusModule.this = focusModule0;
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

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushShotInfo dataCameraGetPushShotInfo0) {
    }

    private FocusMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushShotInfo dataCameraGetPushShotInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.FocusModule.2 implements DJIDataCallBack {
            final FocusModule mfC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.FocusModule.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FocusModule.this = focusModule0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode settingsDefinitions$FocusMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.FocusModule.1 implements DJIDataCallBack {
            final FocusModule mfC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.FocusModule.1(FocusModule focusModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusAssistantSettings focusAssistantSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.FocusModule.4 implements DJIDataCallBack {
            final FocusModule mfC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.FocusModule.4(FocusModule focusModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean dWo() {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotInfo dataCameraGetPushShotInfo0) {
    }
}

