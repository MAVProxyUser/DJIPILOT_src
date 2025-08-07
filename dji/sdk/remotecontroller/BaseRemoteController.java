package dji.sdk.remotecontroller;

import dji.common.error.DJIError;
import dji.common.error.DJIRemoteControllerError;
import dji.common.remotecontroller.AircraftMapping;
import dji.common.remotecontroller.AircraftMappingStyle;
import dji.common.remotecontroller.AuthorizationInfo;
import dji.common.remotecontroller.ChargeMobileMode;
import dji.common.remotecontroller.ChargeRemaining.Callback;
import dji.common.remotecontroller.ConnectToMasterResult;
import dji.common.remotecontroller.Credentials;
import dji.common.remotecontroller.CustomButtonTags;
import dji.common.remotecontroller.FocusControllerState.FocusControllerStateCallback;
import dji.common.remotecontroller.FocusControllerState;
import dji.common.remotecontroller.GimbalAxis;
import dji.common.remotecontroller.GimbalControlSpeedCoefficient;
import dji.common.remotecontroller.GimbalMapping;
import dji.common.remotecontroller.GimbalMappingStyle;
import dji.common.remotecontroller.HardwareState.Builder;
import dji.common.remotecontroller.HardwareState.HardwareStateCallback;
import dji.common.remotecontroller.HardwareState.RightDial;
import dji.common.remotecontroller.HardwareState;
import dji.common.remotecontroller.Information.ControlRequestCallback;
import dji.common.remotecontroller.Information;
import dji.common.remotecontroller.PIPPosition;
import dji.common.remotecontroller.PairingDevice;
import dji.common.remotecontroller.RCMode;
import dji.common.remotecontroller.RequestGimbalControlResult;
import dji.common.remotecontroller.ResponseForGimbalControl;
import dji.common.remotecontroller.SecondaryVideoDisplayMode;
import dji.common.remotecontroller.SecondaryVideoFormat;
import dji.common.remotecontroller.SecondaryVideoOSDUnit;
import dji.common.remotecontroller.SecondaryVideoOutputPort;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.midware.data.model.P3.DataRcAckGimbalCtrPermission;
import dji.midware.data.model.P3.DataRcGetGimbalControlMode;
import dji.midware.data.model.P3.DataRcGetPushBatteryInfo;
import dji.midware.data.model.P3.DataRcGetPushFollowFocus2;
import dji.midware.data.model.P3.DataRcGetPushFollowFocus;
import dji.midware.data.model.P3.DataRcGetPushGpsInfo;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.midware.data.model.P3.DataRcGetPushRcCustomButtonsStatus;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class BaseRemoteController extends RemoteController {
    private static final String TAG;
    protected static final int lKW;
    private MasterSearchingCallback lKX;
    private Builder lKY;
    protected HardwareState lKZ;
    private dji.common.remotecontroller.FocusControllerState.Builder lLa;
    private FocusControllerState lLb;
    private long lLc;
    private Timer lLd;
    private TimerTask lLe;
    Runnable lLf;
    private DJIParamAccessListener lLg;

    public BaseRemoteController() {
        this.lKY = new Builder();
        this.lKZ = this.lKY.build();
        this.lLa = new dji.common.remotecontroller.FocusControllerState.Builder();
        this.lLc = -1L;
        this.lLf = new Runnable() {
            final BaseRemoteController lLh;

            @Override
            public void run() {
            }
        };
        this.lLg = new -..Lambda.BaseRemoteController.ci-8UToNSCxzt3jrIqYckJX05kU(this);
        DJIEventBusUtil.register(this);
    }

    private FocusControllerState Illlllll(int v, int v1, int v2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.10 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.10(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0) {
        baseRemoteController0.unregisterListener();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0) {
    }

    static FocusControllerState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0) {
    }

    static dji.common.remotecontroller.FocusControllerState.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSearchingCallback remoteController$MasterSearchingCallback0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSearchingCallback remoteController$MasterSearchingCallback0, Information[] arr_information) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0, long v) {
    }

    static FocusControllerState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0, FocusControllerState focusControllerState0) {
    }

    static Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0) {
    }

    static MasterSearchingCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0, MasterSearchingCallback remoteController$MasterSearchingCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseRemoteController baseRemoteController0, MasterSearchingCallback remoteController$MasterSearchingCallback0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSearchingCallback remoteController$MasterSearchingCallback0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSearchingCallback remoteController$MasterSearchingCallback0, Information[] arr_information) {
        if(remoteController$MasterSearchingCallback0 != null) {
            CallbackThreadMgr.post(new -..Lambda.BaseRemoteController.AeP8282Hj2w1gAt-mTyrytCNwoM(remoteController$MasterSearchingCallback0, arr_information));
        }
    }

    protected RightDial Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataRcGetPushParams dataRcGetPushParams0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void connectToMaster(AuthorizationInfo authorizationInfo0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMAND_NOT_SUPPORTED_BY_FIRMWARE);
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void connectToMaster(Credentials credentials0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.22 implements DJIActionCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.22(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ConnectToMasterResult.ACCEPTED);
            }
        }

    }

    protected boolean dQE() {
    }

    private void dQF() {
    }

    private void dQG() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void destroy() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getAircraftMappingStyle(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.30 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.30(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getAvailableMasters(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.24 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.24(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getChargeMobileMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.41 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.41(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getConnectedMasterCredentials(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("RemoteController").Bv("ConnectedMasterCredentials").dXB(), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getCustomAircraftMapping(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.32 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.32(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                if(dJISDKCacheParamValue0 != null && dJISDKCacheParamValue0.getData() != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((AircraftMapping)dJISDKCacheParamValue0.getData()));
                }
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getCustomButtonTags(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.19 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.19(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getCustomGimbalMapping(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.36 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.36(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getGimbalControlSpeedCoefficient(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.38 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.38(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getGimbalMappingStyle(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(!this.isMasterSlaveModeSupported()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIRemoteControllerError.COMMON_UNSUPPORTED);
            return;
        }
        DJISDKCache.getInstance().getValue(new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("RemoteController").Bv("GimbalMappingStyle").dXB(), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getLeftDialGimbalControlAxis(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DataRcGetGimbalControlMode.getInstance();
        DJISDKCache.getInstance().getValue(new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("RemoteController").Bv("LeftDialGimbalControlAxis").dXB(), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getLeftDialGimbalControlSpeedCoefficient(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("LeftDialGimbalControlSpeedCoefficient", new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getLiveViewSimultaneousOutputEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.69 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.69(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, Boolean.valueOf(((Boolean)dJISDKCacheParamValue0.getData()).booleanValue()));
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getMasterSearchingState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.27 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.27(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getMasters(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.21 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.21(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getName(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("RemoteController").Bv("Name").dXB(), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                if(dJISDKCacheParamValue0 != null && ((dJISDKCacheParamValue0.getData() instanceof String))) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((String)dJISDKCacheParamValue0.getData()));
                    return;
                }
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, DJIError.COMMON_UNKNOWN);
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getPairingState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("RemoteController").Bv("PairingState").dXB(), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getPassword(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.9 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.9(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((String)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getRecordButtonBindingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.73 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.73(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoDisplay(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.49 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.49(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoOSDBottomMargin(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.57 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.57(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoOSDEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.51 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.51(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Boolean)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoOSDLeftMargin(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCacheKey dJISDKCacheKey0 = KeyHelper.getRemoteControllerKey("SecondaryVideoOSDLeftMargin");
        if(dJISDKCacheKey0 == null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
            return;
        }
        DJISDKCache.getInstance().getValue(dJISDKCacheKey0, new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoOSDRightMargin(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.59 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.59(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoOSDTopMargin(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.53 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.53(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoOSDUnit(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.61 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.61(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoOutputEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.45 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.45(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoOutputFormatForHDMI(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.63 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.63(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoOutputFormatForSDI(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.65 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.65(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoOutputPort(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(!this.isSecondaryVideoOutputSupported()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
            return;
        }
        DJISDKCacheKey dJISDKCacheKey0 = KeyHelper.getRemoteControllerKey("SecondaryVideoOutputPort");
        if(dJISDKCacheKey0 == null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
            return;
        }
        DJISDKCache.getInstance().getValue(dJISDKCacheKey0, new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSecondaryVideoPIPPosition(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.67 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.67(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.base.BaseComponent
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.42 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.42(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getShutterButtonBindingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.71 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.71(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSlaveList(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.28 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.28(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public boolean hasGimbalControl() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public boolean isCustomizableButtonSupported() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public boolean isFocusControllerSupported() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public boolean isMasterSlaveModeSupported() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public boolean isMultiDevicePairingSupported() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public boolean isSecondaryVideoOutputSupported() {
    }

    public static void lambda$4HW-pVdFuHrSJ_GA74AEEh2ert8(MasterSearchingCallback remoteController$MasterSearchingCallback0, DJIError dJIError0) {
        BaseRemoteController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteController$MasterSearchingCallback0, dJIError0);
    }

    public static void lambda$AeP8282Hj2w1gAt-mTyrytCNwoM(MasterSearchingCallback remoteController$MasterSearchingCallback0, Information[] arr_information) {
    }

    public void lambda$new$0$BaseRemoteController(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if(dJISDKCacheKey0 != null && dJISDKCacheParamValue1 != null && dJISDKCacheParamValue1.getData() != null) {
            String s = dJISDKCacheKey0.dXy();
            if((s.equals("MasterSearchingState")) || (s.equals("AvailableMasters"))) {
                this.dQF();
            }
        }
    }

    public void onEvent3BackgroundThread(DataRcAckGimbalCtrPermission dataRcAckGimbalCtrPermission0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushBatteryInfo dataRcGetPushBatteryInfo0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushFollowFocus2 dataRcGetPushFollowFocus20) {

        class dji.sdk.remotecontroller.BaseRemoteController.5 extends TimerTask {
            final BaseRemoteController lLh;

            dji.sdk.remotecontroller.BaseRemoteController.5(BaseRemoteController baseRemoteController0) {
            }

            @Override
            public void run() {
                if(System.currentTimeMillis() - BaseRemoteController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lLh) > 2000L) {
                    FocusControllerState focusControllerState0 = BaseRemoteController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lLh).isWorking(false).build();
                    BaseRemoteController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lLh, focusControllerState0);
                    FocusControllerState focusControllerState1 = BaseRemoteController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lLh);
                    this.lLh.focusControllerStateCallback.onUpdate(focusControllerState1);
                    BaseRemoteController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lLh, -1L);
                    this.cancel();
                    if(BaseRemoteController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lLh) != null) {
                        BaseRemoteController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lLh).cancel();
                    }
                }
            }
        }

    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataRcGetPushFollowFocus dataRcGetPushFollowFocus0) {
        if(dataRcGetPushFollowFocus0 != null && dataRcGetPushFollowFocus0.getRecData() != null && this.focusControllerStateCallback != null && (this.isFocusControllerSupported())) {
            this.lLb = this.Illlllll(dataRcGetPushFollowFocus0.getCurCtrlStatus(), dataRcGetPushFollowFocus0.getCtrlType().value(), dataRcGetPushFollowFocus0.getCtrlDirection().value());
            this.focusControllerStateCallback.onUpdate(this.lLb);
        }
    }

    public void onEvent3BackgroundThread(DataRcGetPushGpsInfo dataRcGetPushGpsInfo0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushParams dataRcGetPushParams0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushRcCustomButtonsStatus dataRcGetPushRcCustomButtonsStatus0) {
    }

    private void registerListener() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void releaseGimbalControl(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.4 implements DJIActionCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.4(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void requestGimbalControl(CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("RequestGimbalControl", new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[0]);
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void requestLegacyGimbalControl(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.BaseRemoteController.39 implements DJIGetCallback {
            final BaseRemoteController lLh;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.39(BaseRemoteController baseRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((RequestGimbalControlResult)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void respondToRequestForGimbalControl(ResponseForGimbalControl responseForGimbalControl0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setAircraftMappingStyle(AircraftMappingStyle aircraftMappingStyle0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.29 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.29(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setChargeMobileMode(ChargeMobileMode chargeMobileMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setChargeRemainingCallback(Callback chargeRemaining$Callback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setCustomAircraftMapping(AircraftMapping aircraftMapping0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.31 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.31(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                if(commonCallbacks$CompletionCallback0 != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, dJIError0);
                }
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setCustomButtonTags(CustomButtonTags customButtonTags0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.18 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.18(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setCustomGimbalMapping(GimbalMapping gimbalMapping0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.35 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.35(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setFocusControllerStateCallback(FocusControllerStateCallback focusControllerState$FocusControllerStateCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setGPSDataCallback(dji.common.remotecontroller.GPSData.Callback gPSData$Callback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setGimbalControlRequestFromSlaveCallback(ControlRequestCallback information$ControlRequestCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setGimbalControlSpeedCoefficient(GimbalControlSpeedCoefficient gimbalControlSpeedCoefficient0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("RemoteController").Bv("GimbalControlSpeedCoefficient").dXB(), gimbalControlSpeedCoefficient0, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setGimbalMappingStyle(GimbalMappingStyle gimbalMappingStyle0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.33 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.33(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setHardwareStateCallback(HardwareStateCallback hardwareState$HardwareStateCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setLeftDialGimbalControlAxis(GimbalAxis gimbalAxis0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.16 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.16(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setLeftDialGimbalControlSpeedCoefficient(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.2 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.2(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setLiveViewSimultaneousOutputEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.68 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.68(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setMasterAuthorizationCode(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setMode(RCMode rCMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("RemoteController").Bv("Mode").dXB(), rCMode0, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setName(String s, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.6 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.6(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                if(commonCallbacks$CompletionCallback0 != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, dJIError0);
                }
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setPassword(String s, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.8 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.8(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                if(commonCallbacks$CompletionCallback0 != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, null);
                }
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setRTKChannelEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(KeyHelper.getRemoteControllerKey("RTKChannelEnable"), Boolean.valueOf(z), new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setRecordButtonBindingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.72 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.72(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                if(commonCallbacks$CompletionCallback0 != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, dJIError0);
                }
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoDisplay(SecondaryVideoDisplayMode secondaryVideoDisplayMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.48 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.48(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoOSDBottomMargin(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCacheKey dJISDKCacheKey0 = KeyHelper.getRemoteControllerKey("SecondaryVideoOSDBottomMargin");
        if(dJISDKCacheKey0 == null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
            return;
        }
        DJISDKCache.getInstance().setValue(dJISDKCacheKey0, Integer.valueOf(v), new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoOSDEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.50 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.50(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoOSDLeftMargin(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.54 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.54(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoOSDRightMargin(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.58 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.58(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoOSDTopMargin(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.52 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.52(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoOSDUnit(SecondaryVideoOSDUnit secondaryVideoOSDUnit0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.60 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.60(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoOutputEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.44 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.44(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                if(commonCallbacks$CompletionCallback0 != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, dJIError0);
                }
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoOutputFormatForHDMI(SecondaryVideoFormat secondaryVideoFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.62 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.62(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoOutputFormatForSDI(SecondaryVideoFormat secondaryVideoFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.64 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.64(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoOutputPort(SecondaryVideoOutputPort secondaryVideoOutputPort0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.46 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.46(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setSecondaryVideoPIPPosition(PIPPosition pIPPosition0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.66 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.66(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                if(commonCallbacks$CompletionCallback0 != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, null);
                }
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setShutterButtonBindingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.70 implements DJISetCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.70(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                if(commonCallbacks$CompletionCallback0 != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, null);
                }
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void startMasterSearching(MasterSearchingCallback remoteController$MasterSearchingCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.25 implements DJIActionCallback {
            final BaseRemoteController lLh;
            final MasterSearchingCallback lLi;

            dji.sdk.remotecontroller.BaseRemoteController.25(BaseRemoteController baseRemoteController0, MasterSearchingCallback remoteController$MasterSearchingCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void startMultiDevicePairing(PairingDevice pairingDevice0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.13 implements DJIActionCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.13(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void startPairing(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.11 implements DJIActionCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.11(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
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

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void stopMasterSearching(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().performAction(new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("RemoteController").Bv("StopMasterSearching").dXB(), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[0]);
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void stopMultiDevicePairing(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.14 implements DJIActionCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.14(BaseRemoteController baseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void stopPairing(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.BaseRemoteController.12 implements DJIActionCallback {
            final BaseRemoteController lLh;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.BaseRemoteController.12(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseRemoteController.this = baseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    private void unregisterListener() {
    }
}

