package dji.sdksharedlib.hardware.abstractions.camera.zenmuse;

import dji.common.camera.CameraSSDVideoLicense;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.DJICameraEnumMappingUtil;
import dji.internal.camera.SSDFileSystem;
import dji.internal.camera.SSDRawMode;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.CmdIdCamera.CmdIdType;
import dji.midware.data.model.P3.DataBaseCameraSetting.MFDemarcateAction;
import dji.midware.data.model.P3.DataBaseCameraSetting;
import dji.midware.data.model.P3.DataCameraGetPushRawParams.RawMode;
import dji.midware.data.model.P3.DataCameraGetPushRawParams;
import dji.midware.data.model.P3.DataCameraGetPushShotInfo;
import dji.midware.data.model.P3.DataCameraSetRawVideoFormat;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.ArrayList;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJICameraInspire2RawAbstraction extends DJICameraInspire2Abstraction {
    private static final String TAG;

    public void Uuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Action("CameraStartMFDemarcate")
    public void Uuuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataBaseCameraSetting dataBaseCameraSetting0 = new DataBaseCameraSetting();
        dataBaseCameraSetting0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdIdType.MFDemarcate).Ja(MFDemarcateAction.Start.value()).cv(1000, 3);
        dataBaseCameraSetting0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void Wwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.4 implements DJIDataCallBack {
            final DJICameraInspire2RawAbstraction lTB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.4(DJICameraInspire2RawAbstraction dJICameraInspire2RawAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.2 implements DJIDataCallBack {
            final DJICameraInspire2RawAbstraction lTB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.2(DJICameraInspire2RawAbstraction dJICameraInspire2RawAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RawMode dataCameraGetPushRawParams$RawMode0, int v) {
    }

    @Setter("ActivateSSDVideoLicense")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSSDVideoLicense cameraSSDVideoLicense0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dTS()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
            return;
        }
        if(cameraSSDVideoLicense0 == CameraSSDVideoLicense.Unknown) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_PARAM_ILLEGAL);
            return;
        }
        RawMode dataCameraGetPushRawParams$RawMode0 = DJICameraEnumMappingUtil.getRAWModeFromSDKLicense(cameraSSDVideoLicense0);
        DataCameraSetRawVideoFormat dataCameraSetRawVideoFormat0 = new DataCameraSetRawVideoFormat();
        dataCameraSetRawVideoFormat0.setReceiverId(this.dTr());
        DJIDataCallBack dJIDataCallBack0 = CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0);
        dataCameraSetRawVideoFormat0.Kn(dataCameraGetPushRawParams$RawMode0.value()).start(dJIDataCallBack0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, SSDFileSystem sSDFileSystem0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.3 implements DJIDataCallBack {
            final DJICameraInspire2RawAbstraction lTB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.3(DJICameraInspire2RawAbstraction dJICameraInspire2RawAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
                }
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dSW() {
    }

    private ResolutionAndFrameRate dTR() {
    }

    private boolean dTS() {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(KeyHelper.getCameraKey(this.index, "SSDVideoRecordingEnabled"));
        return dJISDKCacheParamValue0 == null || dJISDKCacheParamValue0.getData() == null ? false : ((Boolean)dJISDKCacheParamValue0.getData()).booleanValue();
    }

    private boolean dTT() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTj() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTk() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction
    public void dTv() {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.1 implements Runnable {
            final DJICameraInspire2RawAbstraction lTB;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.1(DJICameraInspire2RawAbstraction dJICameraInspire2RawAbstraction0) {
            }

            @Override
            public void run() {
                dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.1.1 dJICameraInspire2RawAbstraction$1$10 = new InnerCallback() {
                    final dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.1 lTC;

                    {
                        dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.1.this = dJICameraInspire2RawAbstraction$10;
                        super();
                    }

                    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                    public void onFails(DJIError dJIError0) {
                    }

                    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                    public void onSuccess(Object object0) {
                    }
                };
                this.lTB.Ssssss(dJICameraInspire2RawAbstraction$1$10);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isSSDSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraX5BaseAbstraction
    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushRawParams dataCameraGetPushRawParams0) {
        super.onEvent3BackgroundThread(dataCameraGetPushRawParams0);
        if((dataCameraGetPushRawParams0.isGetted()) && (this.Gn(dataCameraGetPushRawParams0.getSenderId()))) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataCameraGetPushRawParams0.isVideoSyncEnable()), this.AY("SSDVideoSync"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataCameraGetPushRawParams0.getSsdAccumulativeData()), this.AY("SSDAccumulateData"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataCameraGetPushRawParams0.isDiskConnected()), this.AY("DISKConnected"));
            RawMode dataCameraGetPushRawParams$RawMode0 = dataCameraGetPushRawParams0.getRawMode();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SSDRawMode.find(dataCameraGetPushRawParams$RawMode0.value()), this.AY("ssdRawMode"));
            if(dataCameraGetPushRawParams$RawMode0 == RawMode.ProrseOFF) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(false), this.AY("SSDVideoRecordingEnabled"));
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraEnumMappingUtil.getSDKLicenseFromRAWMode(dataCameraGetPushRawParams$RawMode0), this.AY("ActivateSSDVideoLicense"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(true), this.AY("SSDVideoRecordingEnabled"));
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void onEvent3BackgroundThread(DataCameraGetPushShotInfo dataCameraGetPushShotInfo0) {
    }

    class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction.5 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataCameraGetPushRawParams$RawMode;

        static {
        }
    }

}

