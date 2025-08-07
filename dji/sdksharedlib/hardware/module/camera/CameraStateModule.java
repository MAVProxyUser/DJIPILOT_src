package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CustomSettingsProfile;
import dji.common.camera.SettingsDefinitions.VideoFileCompressionStandard;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraActiveStatus;
import dji.midware.data.model.P3.DataCameraGetVideoCaption;
import dji.midware.data.model.P3.DataCameraLoadParams;
import dji.midware.data.model.P3.DataCameraSaveParams.USER;
import dji.midware.data.model.P3.DataCameraSetLockGimbalWhenShot;
import dji.midware.data.model.P3.DataCameraSetVideoCaption;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.common.DataCommonActiveGetVer;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.module.configs.CameraStateConfig;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class CameraStateModule extends BaseCameraModule {
    private static final String TAG;
    private boolean mfq;

    static {
    }

    public CameraStateModule(CameraStateConfig cameraStateConfig0) {
    }

    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.CameraStateModule.3 implements DJIDataCallBack {
            final CameraStateModule mfr;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            dji.sdksharedlib.hardware.module.camera.CameraStateModule.3(CameraStateModule cameraStateModule0, DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void OO00000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.CameraStateModule.4 implements DJIDataCallBack {
            final CameraStateModule mfr;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            dji.sdksharedlib.hardware.module.camera.CameraStateModule.4(CameraStateModule cameraStateModule0, DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void QQOOOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.CameraStateModule.11 implements DJIDataCallBack {
            final DataCameraGetVideoCaption lRZ;
            final CameraStateModule mfr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.CameraStateModule.11(CameraStateModule cameraStateModule0, DataCameraGetVideoCaption dataCameraGetVideoCaption0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                boolean z = this.lRZ.isGenerateVideoCaptionEnable();
                CallbackUtils.onSuccess(this.val$callback, Boolean.valueOf(z));
            }
        }

    }

    public void Ssssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.CameraStateModule.5 implements DJIDataCallBack {
            final CameraStateModule mfr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.CameraStateModule.5(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                CameraStateModule.this = cameraStateModule0;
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

    @Setter("AutoLockGimbalEnabled")
    public void Wwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        ((DataCameraSetLockGimbalWhenShot)new DataCameraSetLockGimbalWhenShot().setReceiverId(this.dTr(), DataCameraSetLockGimbalWhenShot.class)).rr(z).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final CameraStateModule mfr;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        });
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
        return (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(this.componentIndex, "IsMediaDownloadModeSupported"))) || settingsDefinitions$CameraMode0 != CameraMode.MEDIA_DOWNLOAD;
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.CameraStateModule.12 implements DJIDataCallBack {
            final CameraStateModule mfr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.CameraStateModule.12(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                CameraStateModule.this = cameraStateModule0;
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

    @Setter("VideoCaptionEnabled")
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraSetVideoCaption dataCameraSetVideoCaption0 = DataCameraSetVideoCaption.getInstance();
        dataCameraSetVideoCaption0.setReceiverId(this.dTr());
        dataCameraSetVideoCaption0.dqP().rD(z).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final CameraStateModule mfr;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStateModule cameraStateModule0, String s, int v) {
    }

    @Action("LoadSettingsFromProfile")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CustomSettingsProfile settingsDefinitions$CustomSettingsProfile0) {
        DataCameraLoadParams dataCameraLoadParams0 = DataCameraLoadParams.getInstance();
        dataCameraLoadParams0.setReceiverId(this.dTr());
        dataCameraLoadParams0.setMode(USER.find(settingsDefinitions$CustomSettingsProfile0.value()));
        dataCameraLoadParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final CameraStateModule mfr;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStateModule cameraStateModule0, String s, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {

        class dji.sdksharedlib.hardware.module.camera.CameraStateModule.1 implements DJIDataCallBack {
            final DataCommonActiveGetVer bGV;
            final CameraStateModule mfr;
            final InnerCallback val$callback;
            final int val$state;

            dji.sdksharedlib.hardware.module.camera.CameraStateModule.1(DataCommonActiveGetVer dataCommonActiveGetVer0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                CameraStateModule.this = cameraStateModule0;
                this.bGV = dataCommonActiveGetVer0;
                this.val$state = v;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.module.camera.CameraStateModule.1.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.module.camera.CameraStateModule.1 mfs;

                    dji.sdksharedlib.hardware.module.camera.CameraStateModule.1.1(dji.sdksharedlib.hardware.module.camera.CameraStateModule.1 cameraStateModule$10) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                        DJIError dJIError0 = DJIError.getDJIError(ccode0);
                        CallbackUtils.onFailure(this.mfs.val$callback, dJIError0);
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                        String s = DataCameraActiveStatus.getInstance().getSN();
                        String s1 = CameraStateModule.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStateModule.this, s, this.mfs.val$state);
                        CallbackUtils.onSuccess(this.mfs.val$callback, s1);
                    }
                }

            }
        }


        class dji.sdksharedlib.hardware.module.camera.CameraStateModule.2 implements DJIDataCallBack {
            final CameraStateModule mfr;
            final InnerCallback val$callback;
            final int val$state;

            dji.sdksharedlib.hardware.module.camera.CameraStateModule.2(CameraStateModule cameraStateModule0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileCompressionStandard settingsDefinitions$VideoFileCompressionStandard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.CameraStateModule.9 implements DJIDataCallBack {
            final CameraStateModule mfr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.CameraStateModule.9(CameraStateModule cameraStateModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CustomSettingsProfile settingsDefinitions$CustomSettingsProfile0) {

        class dji.sdksharedlib.hardware.module.camera.CameraStateModule.6 implements DJIDataCallBack {
            final CameraStateModule mfr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.CameraStateModule.6(CameraStateModule cameraStateModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
                }
            }
        }

    }

    private boolean dTq() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }
}

