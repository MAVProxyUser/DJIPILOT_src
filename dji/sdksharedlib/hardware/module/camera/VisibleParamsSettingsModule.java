package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PictureStylePreset;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.camera.SettingsDefinitions.WhiteBalancePreset;
import dji.common.camera.WhiteBalance;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class VisibleParamsSettingsModule extends BaseCameraModule {
    private static final String TAG;

    static {
        VisibleParamsSettingsModule.TAG = "VisibleParamsSettingsModule";
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.11 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.11(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                VisibleParamsSettingsModule.this = visibleParamsSettingsModule0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.10 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.10(VisibleParamsSettingsModule visibleParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.9 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.9(VisibleParamsSettingsModule visibleParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.4 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.4(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                VisibleParamsSettingsModule.this = visibleParamsSettingsModule0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.12 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.12(VisibleParamsSettingsModule visibleParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WhiteBalance whiteBalance0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.8 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.8(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                VisibleParamsSettingsModule.this = visibleParamsSettingsModule0;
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

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Aperture settingsDefinitions$Aperture0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraColor settingsDefinitions$CameraColor0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.15 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.15(VisibleParamsSettingsModule visibleParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Aperture settingsDefinitions$Aperture0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.5 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.5(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                VisibleParamsSettingsModule.this = visibleParamsSettingsModule0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraColor settingsDefinitions$CameraColor0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.14 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.14(VisibleParamsSettingsModule visibleParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureCompensation settingsDefinitions$ExposureCompensation0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.2 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.2(VisibleParamsSettingsModule visibleParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode settingsDefinitions$ExposureMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.1 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.1(VisibleParamsSettingsModule visibleParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ISO settingsDefinitions$ISO0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.6 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.6(VisibleParamsSettingsModule visibleParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureStylePreset settingsDefinitions$PictureStylePreset0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.13 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.13(VisibleParamsSettingsModule visibleParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShutterSpeed settingsDefinitions$ShutterSpeed0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.7 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.7(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                VisibleParamsSettingsModule.this = visibleParamsSettingsModule0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.3 implements DJIDataCallBack {
            final VisibleParamsSettingsModule mgs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.3(VisibleParamsSettingsModule visibleParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WhiteBalancePreset settingsDefinitions$WhiteBalancePreset0, int v) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    class dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule.16 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraColor;

        static {
        }
    }

}

