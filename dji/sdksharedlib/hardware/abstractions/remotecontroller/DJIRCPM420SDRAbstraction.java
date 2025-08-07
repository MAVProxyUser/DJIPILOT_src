package dji.sdksharedlib.hardware.abstractions.remotecontroller;

import android.util.Base64;
import dji.common.airlink.PhysicalSource;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.error.DJIRemoteControllerError;
import dji.common.util.CallbackUtils;
import dji.internal.rtk.NetworkRTKParam.Builder;
import dji.internal.rtk.NetworkRTKParam;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataGetPushGD620PayloadStatus;
import dji.midware.data.model.P3.DataGetPushPayloadStatus;
import dji.midware.data.model.P3.DataOnboardGetPushMixInfo;
import dji.midware.data.model.P3.DataRTKGetSecCode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIRCPM420SDRAbstraction extends DJIRCC3SDRAbstraction {
    private static final int MAIN_INDEX;
    private static final int SECONDARY_INDEX;
    private static String TAG;
    private CameraType mdh;
    private CameraType mdi;
    private CameraType mdj;
    private boolean mdk;
    private boolean mdl;
    private boolean mdm;
    private DJIParamAccessListener mdn;
    private DJIParamAccessListener mdo;

    static {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction
    public void IIllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.4 implements DJISetCallback {
            final DJIRCPM420SDRAbstraction mdq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.4(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    protected PhysicalSource Kkkkkkkkkkkkkkk(dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    private boolean TD(int v) {
    }

    private CameraType TE(int v) {
    }

    protected PhysicalSource TF(int v) {
    }

    private int Wwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    static CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0, CameraType settingsDefinitions$CameraType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0) {
    }

    static CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0) {
        return dJIRCPM420SDRAbstraction0.mdj;
    }

    static CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0, CameraType settingsDefinitions$CameraType0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0, boolean z) {
        return settingsDefinitions$CameraType0 != CameraType.OTHER || (z);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0, boolean z) {
    }

    private CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0, boolean z) {
        if(dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.7.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[settingsDefinitions$CameraType0.ordinal()] != 1) {
            return settingsDefinitions$CameraType0;
        }
        return z ? CameraType.DJIPayloadCamera : CameraType.OTHER;
    }

    static CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0) {
    }

    static CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0, CameraType settingsDefinitions$CameraType0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0, boolean z) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    private void dVP() {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.1 implements DJISetCallback {
            final CameraType mdp;
            final DJIRCPM420SDRAbstraction mdq;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.1(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0, CameraType settingsDefinitions$CameraType0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    private void dVQ() {
        if(this.mdh != CameraType.OTHER) {
            int v = this.Wwwwwwwwwwwwwww(this.mdh);
            if(v != -1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v), this.AY("controllingGimbalIndex"));
            }
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction
    public void dej() {
        super.dej();
        this.onEvent3BackgroundThread(DataGetPushPayloadStatus.getInstance());
        this.onEvent3BackgroundThread(DataGetPushGD620PayloadStatus.getInstance());
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction
    public void destroy() {
    }

    public void ev(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.5 implements DJIDataCallBack {
            final DataRTKGetSecCode lZh;
            final DJIRCPM420SDRAbstraction mdq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.5(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0, DataRTKGetSecCode dataRTKGetSecCode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void ew(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.6 implements DJIDataCallBack {
            final DataRTKGetSecCode lZh;
            final DJIRCPM420SDRAbstraction mdq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.6(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0, DataRTKGetSecCode dataRTKGetSecCode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.lZh.isReturnSuccessfully()) {
                    String s = this.lZh.getEncSn();
                    int v = this.lZh.getEncVersion();
                    NetworkRTKParam networkRTKParam0 = new Builder().wt(new String(Base64.encode(this.lZh.getSecData(), 2))).Hx(v).wu(s).dfC();
                    CallbackUtils.onSuccess(this.val$callback, networkRTKParam0);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIRemoteControllerError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    public void onEvent3BackgroundThread(DataGetPushPayloadStatus dataGetPushPayloadStatus0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction
    public void onEvent3BackgroundThread(DataOnboardGetPushMixInfo dataOnboardGetPushMixInfo0) {
    }

    class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.2 implements DJIParamAccessListener {
        final DJIRCPM420SDRAbstraction mdq;

        dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.2() {
            DJIRCPM420SDRAbstraction.this = dJIRCPM420SDRAbstraction0;
            super();
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }


    class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.3 implements DJIParamAccessListener {
        final DJIRCPM420SDRAbstraction mdq;

        dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.3(DJIRCPM420SDRAbstraction dJIRCPM420SDRAbstraction0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }


    class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM420SDRAbstraction.7 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;

        static {
        }
    }

}

