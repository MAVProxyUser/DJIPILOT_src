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
import dji.common.remotecontroller.GPSData;
import dji.common.remotecontroller.GimbalAxis;
import dji.common.remotecontroller.GimbalControlSpeedCoefficient;
import dji.common.remotecontroller.GimbalMapping;
import dji.common.remotecontroller.GimbalMappingStyle;
import dji.common.remotecontroller.HardwareState.HardwareStateCallback;
import dji.common.remotecontroller.HardwareState;
import dji.common.remotecontroller.Information.Builder;
import dji.common.remotecontroller.Information.ControlRequestCallback;
import dji.common.remotecontroller.Information;
import dji.common.remotecontroller.PairingDevice;
import dji.common.remotecontroller.RCMode;
import dji.common.remotecontroller.ResponseForGimbalControl;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.midware.data.model.P3.DataRcAckGimbalCtrPermission;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class NewBaseRemoteController extends RemoteController implements DJIParamAccessListener {
    private MasterSearchingCallback lKX;
    private DJIParamAccessListener lLg;
    private DJISDKCacheKey lLl;
    private DJISDKCacheKey lLm;
    private DJISDKCacheKey lLn;
    private DJISDKCacheKey lLo;

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewBaseRemoteController newBaseRemoteController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewBaseRemoteController newBaseRemoteController0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSearchingCallback remoteController$MasterSearchingCallback0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSearchingCallback remoteController$MasterSearchingCallback0, Information[] arr_information) {
    }

    static MasterSearchingCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewBaseRemoteController newBaseRemoteController0, MasterSearchingCallback remoteController$MasterSearchingCallback0) {
        newBaseRemoteController0.lKX = remoteController$MasterSearchingCallback0;
        return remoteController$MasterSearchingCallback0;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewBaseRemoteController newBaseRemoteController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewBaseRemoteController newBaseRemoteController0, MasterSearchingCallback remoteController$MasterSearchingCallback0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSearchingCallback remoteController$MasterSearchingCallback0, DJIError dJIError0) {
        if(remoteController$MasterSearchingCallback0 != null) {
            CallbackThreadMgr.post(new -..Lambda.NewBaseRemoteController.hqb2l8xb4G0fEap1hooWUN6WHxE(remoteController$MasterSearchingCallback0, dJIError0));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSearchingCallback remoteController$MasterSearchingCallback0, Information[] arr_information) {
        if(remoteController$MasterSearchingCallback0 != null) {
            CallbackThreadMgr.post(new -..Lambda.NewBaseRemoteController._WIa9iBMwRT3Vmx-3vzsZCI_5D0(remoteController$MasterSearchingCallback0, arr_information));
        }
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void connectToMaster(AuthorizationInfo authorizationInfo0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void connectToMaster(Credentials credentials0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("connectToMaster", new DJIActionCallback(commonCallbacks$CompletionCallbackWith0) {
            final NewBaseRemoteController lLp;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ConnectToMasterResult.ACCEPTED);
            }
        }, new Object[]{credentials0});
    }

    private void dQF() {
    }

    private void dQI() {
    }

    private void dQJ() {
    }

    private void dQK() {
    }

    private void dQL() {
        if(this.hardwareStateCallback != null) {
            HardwareState hardwareState0 = (HardwareState)CacheHelper.AT("HardwareState");
            if(hardwareState0 != null) {
                this.hardwareStateCallback.onUpdate(hardwareState0);
            }
        }
    }

    private void dQM() {
        if(this.gpsDataCallback != null) {
            GPSData gPSData0 = (GPSData)CacheHelper.AT("GPSData");
            if(gPSData0 != null) {
                this.gpsDataCallback.onUpdate(gPSData0);
            }
        }
    }

    private void dQN() {
    }

    private void dQO() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void destroy() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getAircraftMappingStyle(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getAvailableMasters(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getChargeMobileMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ChargeMobileMode", CallbackUtils.getGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getConnectedMasterCredentials(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getCustomAircraftMapping(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getCustomButtonTags(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getCustomGimbalMapping(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(!this.isMasterSlaveModeSupported()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIRemoteControllerError.COMMON_UNSUPPORTED);
            return;
        }
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("CustomGimbalMapping", CallbackUtils.getGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getGimbalControlSpeedCoefficient(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getGimbalMappingStyle(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getLeftDialGimbalControlAxis(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getLeftDialGimbalControlSpeedCoefficient(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getMasterSearchingState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getMasters(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(!this.isMasterSlaveModeSupported()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIRemoteControllerError.COMMON_UNSUPPORTED);
            return;
        }
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("MasterList", CallbackUtils.getGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getName(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getPairingState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("PairingState", CallbackUtils.getGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getPassword(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSlaveList(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public boolean hasGimbalControl() {
        return CacheHelper.toBool(CacheHelper.AT("RcHasGimbalControl"));
    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public boolean isCustomizableButtonSupported() {
        return false;
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public boolean isFocusControllerSupported() {
        return CacheHelper.toBool(CacheHelper.AT("IsFocusControllerSupported"));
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

    public static void lambda$_WIa9iBMwRT3Vmx-3vzsZCI_5D0(MasterSearchingCallback remoteController$MasterSearchingCallback0, Information[] arr_information) {
    }

    public static void lambda$hqb2l8xb4G0fEap1hooWUN6WHxE(MasterSearchingCallback remoteController$MasterSearchingCallback0, DJIError dJIError0) {
    }

    public void lambda$new$0$NewBaseRemoteController(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataRcAckGimbalCtrPermission dataRcAckGimbalCtrPermission0) {
        if(dataRcAckGimbalCtrPermission0 != null && dataRcAckGimbalCtrPermission0.getRecData() != null && this.controlRequestCallback != null) {
            Information information0 = new Builder().identifier(((int)dataRcAckGimbalCtrPermission0.getRecData()[0])).name(dataRcAckGimbalCtrPermission0.getName()).password("0000").signalQuality(0).hasGimbalControlPermission(true).build();
            this.controlRequestCallback.onReceive(information0);
        }
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void releaseGimbalControl(CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ReleaseGimbalControl", CallbackUtils.getActionCallback(commonCallbacks$CompletionCallback0), new Object[0]);
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void requestGimbalControl(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.NewBaseRemoteController.4 implements DJIActionCallback {
            final NewBaseRemoteController lLp;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.NewBaseRemoteController.4(NewBaseRemoteController newBaseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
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
    public void requestLegacyGimbalControl(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void respondToRequestForGimbalControl(ResponseForGimbalControl responseForGimbalControl0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setAircraftMappingStyle(AircraftMappingStyle aircraftMappingStyle0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setChargeMobileMode(ChargeMobileMode chargeMobileMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setChargeRemainingCallback(Callback chargeRemaining$Callback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setCustomAircraftMapping(AircraftMapping aircraftMapping0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setCustomButtonTags(CustomButtonTags customButtonTags0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwww("CustomButtonTags", customButtonTags0, CallbackUtils.getSetCallback(commonCallbacks$CompletionCallback0));
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setCustomGimbalMapping(GimbalMapping gimbalMapping0, CompletionCallback commonCallbacks$CompletionCallback0) {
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
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setGimbalMappingStyle(GimbalMappingStyle gimbalMappingStyle0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setHardwareStateCallback(HardwareStateCallback hardwareState$HardwareStateCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setLeftDialGimbalControlAxis(GimbalAxis gimbalAxis0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setLeftDialGimbalControlSpeedCoefficient(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setMasterAuthorizationCode(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setMode(RCMode rCMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setName(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setPassword(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void startMasterSearching(MasterSearchingCallback remoteController$MasterSearchingCallback0) {

        class dji.sdk.remotecontroller.NewBaseRemoteController.2 implements DJIActionCallback {
            final MasterSearchingCallback lLi;
            final NewBaseRemoteController lLp;

            dji.sdk.remotecontroller.NewBaseRemoteController.2(NewBaseRemoteController newBaseRemoteController0, MasterSearchingCallback remoteController$MasterSearchingCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                NewBaseRemoteController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lLp, this.lLi, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void startMultiDevicePairing(PairingDevice pairingDevice0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void startPairing(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void stopMasterSearching(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.NewBaseRemoteController.3 implements DJIActionCallback {
            final NewBaseRemoteController lLp;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.NewBaseRemoteController.3(NewBaseRemoteController newBaseRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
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
    public void stopMultiDevicePairing(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void stopPairing(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

