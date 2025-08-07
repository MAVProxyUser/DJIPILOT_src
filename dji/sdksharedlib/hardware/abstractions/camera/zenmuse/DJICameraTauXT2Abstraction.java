package dji.sdksharedlib.hardware.abstractions.camera.zenmuse;

import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.DJIParamMinMaxCapability;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushTauParam;
import dji.midware.data.model.P3.DataCameraSetDisplayModeOfXT2;
import dji.midware.data.model.P3.DataCameraSetPhotoMode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.CameraKeys;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJISetCallback;

public class DJICameraTauXT2Abstraction extends DJICameraXTBaseAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void OO0000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction.1 implements DJIActionCallback {
            final DJICameraTauXT2Abstraction lTD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction.1(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraTauXT2Abstraction.this = dJICameraTauXT2Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("DualFeedHorizontalAlignmentOffset")
    public void Wwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DJIParamMinMaxCapability dJIParamMinMaxCapability0 = (DJIParamMinMaxCapability)CacheHelper.Kkkkkkkkkkkkkkkkkk(this.index, "DualFeedHorizontalAlignmentOffsetRange");
        if(v >= dJIParamMinMaxCapability0.getMin().intValue() && v <= dJIParamMinMaxCapability0.getMax().intValue()) {
            DataCameraSetDisplayModeOfXT2 dataCameraSetDisplayModeOfXT20 = DataCameraSetDisplayModeOfXT2.getInstance();
            dataCameraSetDisplayModeOfXT20.JG(v);
            dataCameraSetDisplayModeOfXT20.setReceiverId(this.dTr());
            dataCameraSetDisplayModeOfXT20.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.class));
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
    }

    public void Wwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, "StopRecordVideo", new DJIActionCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraTauXT2Abstraction lTD;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[0]);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction.3 implements DJIActionCallback {
            final DJICameraTauXT2Abstraction lTD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction.3(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraTauXT2Abstraction.this = dJICameraTauXT2Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, "StopShootPhoto", new DJIActionCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraTauXT2Abstraction lTD;
            final InnerCallback val$callback;

            {
                DJICameraTauXT2Abstraction.this = dJICameraTauXT2Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[0]);
    }

    @Setter("DisplayModeForXT2")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayMode settingsDefinitions$DisplayMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DisplayMode[] arr_settingsDefinitions$DisplayMode = (DisplayMode[])CacheHelper.Kkkkkkkkkkkkkkkkkk(this.index, "DisplayModeRange");
        int v = 1;
        if(arr_settingsDefinitions$DisplayMode != null) {
            int v1 = 0;
            while(v1 < arr_settingsDefinitions$DisplayMode.length) {
                if(arr_settingsDefinitions$DisplayMode[v1] == settingsDefinitions$DisplayMode0) {
                    goto label_9;
                }
                ++v1;
            }
            v = 0;
        }
    label_9:
        if(v == 0) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        DataCameraSetDisplayModeOfXT2 dataCameraSetDisplayModeOfXT20 = DataCameraSetDisplayModeOfXT2.getInstance();
        dataCameraSetDisplayModeOfXT20.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.midware.data.model.P3.DataCameraSetDisplayModeOfXT2.DisplayMode.find(settingsDefinitions$DisplayMode0.value()));
        dataCameraSetDisplayModeOfXT20.setReceiverId(this.dTr());
        dataCameraSetDisplayModeOfXT20.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.class));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PIPPosition settingsDefinitions$PIPPosition0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction.5 implements DJISetCallback {
            final DJICameraTauXT2Abstraction lTD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction.5(DJICameraTauXT2Abstraction dJICameraTauXT2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction.7 implements DJISetCallback {
            final DJICameraTauXT2Abstraction lTD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction.7(DJICameraTauXT2Abstraction dJICameraTauXT2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(settingsDefinitions$ShootPhotoMode0 == null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        if(settingsDefinitions$ShootPhotoMode0 != ShootPhotoMode.SINGLE && settingsDefinitions$ShootPhotoMode0 != ShootPhotoMode.INTERVAL && settingsDefinitions$ShootPhotoMode0 != ShootPhotoMode.BURST) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        DataCameraSetPhotoMode dataCameraSetPhotoMode0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShootPhotoMode0);
        dataCameraSetPhotoMode0.setReceiverId(this.dTr());
        dataCameraSetPhotoMode0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraTauXT2Abstraction lTD;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void dSh() {
    }

    protected DJIParamMinMaxCapability dTU() {
    }

    protected DJIParamMinMaxCapability dTV() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(CameraKeys.class, class0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void onEvent3BackgroundThread(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
    }
}

