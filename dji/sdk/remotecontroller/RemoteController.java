package dji.sdk.remotecontroller;

import dji.common.error.DJIError;
import dji.common.remotecontroller.AircraftMapping;
import dji.common.remotecontroller.AircraftMappingStyle;
import dji.common.remotecontroller.AuthorizationInfo;
import dji.common.remotecontroller.ChargeMobileMode;
import dji.common.remotecontroller.ChargeRemaining.Callback;
import dji.common.remotecontroller.Credentials;
import dji.common.remotecontroller.CustomButtonTags;
import dji.common.remotecontroller.FocusControllerState.FocusControllerStateCallback;
import dji.common.remotecontroller.GimbalAxis;
import dji.common.remotecontroller.GimbalControlSpeedCoefficient;
import dji.common.remotecontroller.GimbalMapping;
import dji.common.remotecontroller.GimbalMappingStyle;
import dji.common.remotecontroller.HardwareState.HardwareStateCallback;
import dji.common.remotecontroller.Information.ControlRequestCallback;
import dji.common.remotecontroller.Information;
import dji.common.remotecontroller.MultiDeviceAggregationState;
import dji.common.remotecontroller.PIPPosition;
import dji.common.remotecontroller.PairingDevice;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import dji.common.remotecontroller.RCMode;
import dji.common.remotecontroller.RCType;
import dji.common.remotecontroller.ResponseForGimbalControl;
import dji.common.remotecontroller.SecondaryVideoDisplayMode;
import dji.common.remotecontroller.SecondaryVideoFormat;
import dji.common.remotecontroller.SecondaryVideoOSDUnit;
import dji.common.remotecontroller.SecondaryVideoOutputPort;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.extension.CacheHelper;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class RemoteController extends BaseComponent {
    public interface MasterSearchingCallback {
        void onMasterListUpdate(Information[] arg1);

        void onResult(DJIError arg1);
    }

    public interface RTKChannelEnabledUpdatedCallback {
        void onRTKChannelEnabledUpdate(boolean arg1);
    }

    public interface RcDataCallback {
        void onDataReceived(byte[] arg1, RCType arg2, RCType[] arg3);
    }

    public static final String DisplayNameCendence;
    public static final String DisplayNameCendenceSDR;
    public static final String DisplayNameDJISmartController;
    public static final String DisplayNameDJISmartControllerEnterpriseController;
    public static final String DisplayNameInspire1;
    public static final String DisplayNameInspire2;
    public static final String DisplayNameLightbridge2;
    public static final String DisplayNameMavic2;
    public static final String DisplayNameMavic2Enterprise;
    public static final String DisplayNameMavicAir;
    public static final String DisplayNameMavicPro;
    public static final String DisplayNamePhantom3Professinal;
    public static final String DisplayNamePhantom3Standard;
    public static final String DisplayNamePhantom4Advanced;
    public static final String DisplayNamePhantom4Pro;
    public static final String DisplayNamePhantom4ProV2;
    public static final String DisplayNameSpark;
    private static final String TAG;
    protected Callback chargeRemainingCallback;
    protected ControlRequestCallback controlRequestCallback;
    protected FocusControllerStateCallback focusControllerStateCallback;
    protected dji.common.remotecontroller.GPSData.Callback gpsDataCallback;
    protected HardwareStateCallback hardwareStateCallback;
    protected boolean isRTKChannelEnabled;
    protected RcDataCallback mRcDataCallback;
    protected CompletionCallbackWith masterSearchingCallback;
    protected dji.common.remotecontroller.MasterSlaveState.Callback masterSlaveStateUpdateCallback;
    protected MultiDeviceAggregationState multiDeviceAggregationState;
    protected CopyOnWriteArrayList multiDeviceAggregationStates;
    protected dji.common.remotecontroller.ProfessionalRC.Callback proRcEventCallback;
    protected CopyOnWriteArrayList rtkChannelEnabledUpdatedCallbacks;
    protected Runnable setMultiDevicesParingStateCallback;
    protected Runnable setRTKChannelEnabledUpdatedCallback;

    static {
        RemoteController.TAG = RemoteController.class.getName();
    }

    public void addButtonProfileGroup(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void addMultiDevicesPairingStateCallback(dji.common.remotecontroller.MultiDeviceAggregationState.Callback multiDeviceAggregationState$Callback0) {
    }

    public void addMultiRcDataCallback(RcDataCallback remoteController$RcDataCallback0) {
        this.mRcDataCallback = remoteController$RcDataCallback0;
    }

    public void addRTKChannelEnabledUpdatedCallback(RTKChannelEnabledUpdatedCallback remoteController$RTKChannelEnabledUpdatedCallback0) {
    }

    public abstract void connectToMaster(AuthorizationInfo arg1, CompletionCallback arg2);

    public abstract void connectToMaster(Credentials arg1, CompletionCallbackWith arg2);

    public void customizeButton(CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    public void fetchCustomizedActionOfButton(CustomizableButton professionalRC$CustomizableButton0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public abstract void getAircraftMappingStyle(CompletionCallbackWith arg1);

    public abstract void getAvailableMasters(CompletionCallbackWith arg1);

    public void getButtonConfig(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallbackWith0, DJIError.COMMAND_NOT_SUPPORTED_BY_HARDWARE);
    }

    public void getButtonProfileGroups(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallbackWith0, DJIError.COMMAND_NOT_SUPPORTED_BY_HARDWARE);
    }

    public abstract void getChargeMobileMode(CompletionCallbackWith arg1);

    public abstract void getConnectedMasterCredentials(CompletionCallbackWith arg1);

    public void getControllingGimbalIndex(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallbackWith0, DJIError.COMMAND_NOT_SUPPORTED_BY_HARDWARE);
    }

    public abstract void getCustomAircraftMapping(CompletionCallbackWith arg1);

    public abstract void getCustomButtonTags(CompletionCallbackWith arg1);

    public abstract void getCustomGimbalMapping(CompletionCallbackWith arg1);

    public abstract void getGimbalControlSpeedCoefficient(CompletionCallbackWith arg1);

    public abstract void getGimbalMappingStyle(CompletionCallbackWith arg1);

    public abstract void getLeftDialGimbalControlAxis(CompletionCallbackWith arg1);

    public abstract void getLeftDialGimbalControlSpeedCoefficient(CompletionCallbackWith arg1);

    public void getLiveViewSimultaneousOutputEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public abstract void getMasterSearchingState(CompletionCallbackWith arg1);

    public abstract void getMasters(CompletionCallbackWith arg1);

    public abstract void getMode(CompletionCallbackWith arg1);

    public abstract void getName(CompletionCallbackWith arg1);

    public abstract void getPairingState(CompletionCallbackWith arg1);

    public abstract void getPassword(CompletionCallbackWith arg1);

    public void getRecordButtonBindingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSecondaryVideoDisplay(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSecondaryVideoOSDBottomMargin(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    public void getSecondaryVideoOSDEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSecondaryVideoOSDLeftMargin(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSecondaryVideoOSDRightMargin(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSecondaryVideoOSDTopMargin(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSecondaryVideoOSDUnit(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    public void getSecondaryVideoOutputEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSecondaryVideoOutputFormatForHDMI(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSecondaryVideoOutputFormatForSDI(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    public void getSecondaryVideoOutputPort(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSecondaryVideoPIPPosition(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    public void getSelectedButtonProfile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSelectedButtonProfileGroup(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getShutterButtonBindingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public abstract void getSlaveList(CompletionCallbackWith arg1);

    public abstract boolean hasGimbalControl();

    public abstract boolean isCustomizableButtonSupported();

    public abstract boolean isFocusControllerSupported();

    public abstract boolean isMasterSlaveModeSupported();

    public abstract boolean isMultiDevicePairingSupported();

    public abstract boolean isSecondaryVideoOutputSupported();

    public abstract void releaseGimbalControl(CompletionCallback arg1);

    public void removeButtonProfileGroup(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void removeMultiDevicesPairingStateCallback(dji.common.remotecontroller.MultiDeviceAggregationState.Callback multiDeviceAggregationState$Callback0) {
        if(this.multiDeviceAggregationStates.contains(multiDeviceAggregationState$Callback0)) {
            this.multiDeviceAggregationStates.remove(multiDeviceAggregationState$Callback0);
        }
    }

    public void removeRTKChannelEnabledUpdatedCallback(RTKChannelEnabledUpdatedCallback remoteController$RTKChannelEnabledUpdatedCallback0) {
    }

    public void renameButtonProfileGroup(String s, String s1, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMAND_NOT_SUPPORTED_BY_HARDWARE);
    }

    public abstract void requestGimbalControl(CompletionCallback arg1);

    public abstract void requestLegacyGimbalControl(CompletionCallbackWith arg1);

    public void resetButtonConfig(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public abstract void respondToRequestForGimbalControl(ResponseForGimbalControl arg1);

    public void selectButtonProfile(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void selectButtonProfileGroup(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void sendData(byte[] arr_b, RCType[] arr_rCType, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public abstract void setAircraftMappingStyle(AircraftMappingStyle arg1, CompletionCallback arg2);

    public void setButtonConfig(ButtonConfiguration professionalRC$ButtonConfiguration0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMAND_NOT_SUPPORTED_BY_HARDWARE);
    }

    public abstract void setChargeMobileMode(ChargeMobileMode arg1, CompletionCallback arg2);

    public void setChargeRemainingCallback(Callback chargeRemaining$Callback0) {
        this.chargeRemainingCallback = chargeRemaining$Callback0;
    }

    public void setControllingGimbalIndex(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public abstract void setCustomAircraftMapping(AircraftMapping arg1, CompletionCallback arg2);

    public abstract void setCustomButtonTags(CustomButtonTags arg1, CompletionCallback arg2);

    public abstract void setCustomGimbalMapping(GimbalMapping arg1, CompletionCallback arg2);

    public void setFocusControllerStateCallback(FocusControllerStateCallback focusControllerState$FocusControllerStateCallback0) {
        this.focusControllerStateCallback = focusControllerState$FocusControllerStateCallback0;
    }

    public void setGPSDataCallback(dji.common.remotecontroller.GPSData.Callback gPSData$Callback0) {
    }

    public void setGimbalControlRequestFromSlaveCallback(ControlRequestCallback information$ControlRequestCallback0) {
    }

    public abstract void setGimbalControlSpeedCoefficient(GimbalControlSpeedCoefficient arg1, CompletionCallback arg2);

    public abstract void setGimbalMappingStyle(GimbalMappingStyle arg1, CompletionCallback arg2);

    public void setHardwareStateCallback(HardwareStateCallback hardwareState$HardwareStateCallback0) {
    }

    public abstract void setLeftDialGimbalControlAxis(GimbalAxis arg1, CompletionCallback arg2);

    public abstract void setLeftDialGimbalControlSpeedCoefficient(int arg1, CompletionCallback arg2);

    public void setLiveViewSimultaneousOutputEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public abstract void setMasterAuthorizationCode(String arg1, CompletionCallback arg2);

    public void setMasterSlaveStateCallback(dji.common.remotecontroller.MasterSlaveState.Callback masterSlaveState$Callback0) {
    }

    public abstract void setMode(RCMode arg1, CompletionCallback arg2);

    public abstract void setName(String arg1, CompletionCallback arg2);

    public abstract void setPassword(String arg1, CompletionCallback arg2);

    public void setProRCEventCallback(dji.common.remotecontroller.ProfessionalRC.Callback professionalRC$Callback0) {
    }

    public void setRCAuthSurpass(ArrayList arrayList0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    public void setRTKChannelEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMAND_NOT_SUPPORTED_BY_HARDWARE);
    }

    public void setRecordButtonBindingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSecondaryVideoDisplay(SecondaryVideoDisplayMode secondaryVideoDisplayMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSecondaryVideoOSDBottomMargin(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    public void setSecondaryVideoOSDEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSecondaryVideoOSDLeftMargin(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSecondaryVideoOSDRightMargin(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSecondaryVideoOSDTopMargin(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSecondaryVideoOSDUnit(SecondaryVideoOSDUnit secondaryVideoOSDUnit0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    public void setSecondaryVideoOutputEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSecondaryVideoOutputFormatForHDMI(SecondaryVideoFormat secondaryVideoFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    public void setSecondaryVideoOutputFormatForSDI(SecondaryVideoFormat secondaryVideoFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    public void setSecondaryVideoOutputPort(SecondaryVideoOutputPort secondaryVideoOutputPort0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSecondaryVideoPIPPosition(PIPPosition pIPPosition0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    public void setShutterButtonBindingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void shakeMotor(CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("shakeMotor", CallbackUtils.getActionCallback(commonCallbacks$CompletionCallback0), new Object[0]);
    }

    public abstract void startMasterSearching(MasterSearchingCallback arg1);

    public void startModePairing(RCMode rCMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    public abstract void startMultiDevicePairing(PairingDevice arg1, CompletionCallback arg2);

    public abstract void startPairing(CompletionCallback arg1);

    public abstract void stopMasterSearching(CompletionCallback arg1);

    public abstract void stopMultiDevicePairing(CompletionCallback arg1);

    public abstract void stopPairing(CompletionCallback arg1);

    class dji.sdk.remotecontroller.RemoteController.1 implements Runnable {
        dji.sdk.remotecontroller.RemoteController.1(RemoteController remoteController0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.sdk.remotecontroller.RemoteController.2 implements Runnable {
        dji.sdk.remotecontroller.RemoteController.2(RemoteController remoteController0) {
        }

        @Override
        public void run() {
        }
    }

}

