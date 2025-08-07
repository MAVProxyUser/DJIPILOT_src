package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.PhotoTimeLapseSettings;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.internal.logics.CommonUtil;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataBaseCameraSetting;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraSetTimeParams.TYPE;
import dji.midware.data.model.P3.DataCameraSetTimeParams;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class ShootRecordModule extends BaseCameraModule {
    private static final String TAG;
    protected PhotoTimeLapseSettings lRq;
    protected PhotoTimeIntervalSettings lRr;

    static {
    }

    public void OO0000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Ooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ShootRecordModule.8 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final ShootRecordModule mfZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordModule.8(ShootRecordModule shootRecordModule0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Ooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Oooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataBaseCameraSetting dataBaseCameraSetting0 = new DataBaseCameraSetting();
        dataBaseCameraSetting0.setReceiverId(this.dTr());
        dataBaseCameraSetting0.xK("Photo");
        dataBaseCameraSetting0.Ja(1);
        dataBaseCameraSetting0.cv((this.dTr() == 0 ? 1500 : 500), 3);
        dataBaseCameraSetting0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final ShootRecordModule mfZ;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private void Oooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ShootRecordModule.7 implements InnerCallback {
            final ShootRecordModule mfZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordModule.7(ShootRecordModule shootRecordModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ShootRecordModule.4 implements DJIDataCallBack {
            final ShootRecordModule mfZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordModule.4(ShootRecordModule shootRecordModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ShootRecordModule.3 implements DJIDataCallBack {
            final ShootRecordModule mfZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordModule.3(ShootRecordModule shootRecordModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ShootRecordModule.1 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final ShootRecordModule mfZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordModule.1(ShootRecordModule shootRecordModule0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.sdksharedlib.hardware.module.camera.ShootRecordModule.2 implements DJIDataCallBack {
            final ShootRecordModule mfZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordModule.2(ShootRecordModule shootRecordModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootRecordModule shootRecordModule0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootRecordModule shootRecordModule0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootRecordModule shootRecordModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    protected boolean dTs() {
    }

    protected boolean dTt() {
        return DataCameraGetPushStateInfo.getInstance().beInTrackingMode(this.getExpectedSenderIdByIndex()) ^ 1;
    }

    private boolean dWp() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    private void eL(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ShootRecordModule.6 implements InnerCallback {
            final ShootRecordModule mfZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordModule.6(ShootRecordModule shootRecordModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void eM(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        int v = CommonUtil.getCurrentLensIndex(this.componentIndex);
        this.lRr = (PhotoTimeIntervalSettings)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.componentIndex, v, "PhotoTimeIntervalSettings");
        if(this.lRr == null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_PARAM_INVALID);
            return;
        }
        ((DataCameraSetTimeParams)new DataCameraSetTimeParams().setReceiverId(this.dTr(), DataCameraSetTimeParams.class)).KA(this.lRr.getCaptureCount()).KB(this.lRr.getTimeIntervalInSeconds()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE.Single).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.class));
    }

    class dji.sdksharedlib.hardware.module.camera.ShootRecordModule.9 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$FlatCameraMode;

        static {
        }
    }

}

