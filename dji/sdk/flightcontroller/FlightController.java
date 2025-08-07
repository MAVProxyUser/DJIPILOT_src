package dji.sdk.flightcontroller;

import dji.common.flightcontroller.ConnectionFailSafeBehavior;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.flightcontroller.ControlMode;
import dji.common.flightcontroller.FlightControllerState;
import dji.common.flightcontroller.FlightOrientationMode;
import dji.common.flightcontroller.IOStateOnBoard;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.flightcontroller.OSDKEnabledState;
import dji.common.flightcontroller.adsb.AirSenseAvoidanceAction.Callback;
import dji.common.flightcontroller.virtualstick.FlightControlData;
import dji.common.flightcontroller.virtualstick.FlightCoordinateSystem;
import dji.common.flightcontroller.virtualstick.RollPitchControlMode;
import dji.common.flightcontroller.virtualstick.VerticalControlMode;
import dji.common.flightcontroller.virtualstick.YawControlMode;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.mop.common.Pipelines;
import dji.mop.core.LogAdapter;
import dji.sdk.base.BaseComponent;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class FlightController extends BaseComponent {
    public interface OnboardSDKDeviceDataCallback {
        void onReceive(byte[] arg1);
    }

    private static final String TAG;
    protected AccessLocker accessLocker;
    protected Callback adsbAvoidanceActionCallback;
    protected dji.common.flightcontroller.adsb.AirSenseSystemInformation.Callback adsbInfoCallback;
    protected Compass compass;
    protected FlightControllerState currentState;
    protected FlightAssistant flightAssistant;
    protected dji.common.flightcontroller.GravityCenterState.Callback gravityCenterStateCallback;
    protected dji.common.flightcontroller.imu.IMUState.Callback imuStateCallback;
    protected LandingGear landingGear;
    protected CopyOnWriteArrayList navigationSystemErrorCallbacks;
    protected OnboardSDKDeviceDataCallback onboardSDKDeviceDataCallback;
    private Pipelines pipelines;
    protected RollPitchControlMode rollPitchControlMode;
    protected FlightCoordinateSystem rollPitchCoordinateSystem;
    protected RTK rtk;
    protected Simulator simulator;
    protected dji.common.flightcontroller.FlightControllerState.Callback stateCallback;
    protected CompletionCallbackWith upgradeSelfCallback;
    protected VerticalControlMode verticalControlMode;
    protected VirtualFence virtualFence;
    protected boolean virtualStickAdvancedModeEnabled;
    protected YawControlMode yawControlMode;

    public abstract void addNavigationSystemErrorCallback(dji.common.flightcontroller.NavigationSystemError.Callback arg1);

    public abstract void cancelGoHome(CompletionCallback arg1);

    public abstract void cancelLanding(CompletionCallback arg1);

    public abstract void cancelTakeoff(CompletionCallback arg1);

    public abstract void confirmLanding(CompletionCallback arg1);

    public abstract void confirmSmartReturnToHomeRequest(boolean arg1, CompletionCallback arg2);

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    public AccessLocker getAccessLocker() {
    }

    public abstract void getCinematicBrakeSensitivity(CompletionCallbackWith arg1);

    public abstract void getCinematicModeEnabled(CompletionCallbackWith arg1);

    public abstract void getCinematicYawSpeed(CompletionCallbackWith arg1);

    public Compass getCompass() {
    }

    public abstract int getCompassCount();

    public abstract void getConnectionFailSafeBehavior(CompletionCallbackWith arg1);

    public abstract void getControlGimbalBehavior(CompletionCallbackWith arg1);

    public abstract void getControlMode(CompletionCallbackWith arg1);

    public abstract void getESCBeepEnabled(CompletionCallbackWith arg1);

    public FlightAssistant getFlightAssistant() {
    }

    public abstract void getGoHomeHeightInMeters(CompletionCallbackWith arg1);

    public abstract void getHomeLocation(CompletionCallbackWith arg1);

    public abstract int getIMUCount();

    public abstract void getLEDsEnabledSettings(CompletionCallbackWith arg1);

    public LandingGear getLandingGear() {
    }

    public abstract void getLowBatteryWarningThreshold(CompletionCallbackWith arg1);

    public void getMaxFlightHeight(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMaxFlightRadius(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMaxFlightRadiusLimitationEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public abstract void getMultipleFlightModeEnabled(CompletionCallbackWith arg1);

    public abstract void getNoviceModeEnabled(CompletionCallbackWith arg1);

    public abstract void getOnBoardIO(Integer arg1, CompletionCallbackWith arg2);

    public abstract void getOsdkEnabledState(CompletionCallbackWith arg1);

    public abstract void getPPSEnabledState(CompletionCallbackWith arg1);

    public Pipelines getPipelines() {
    }

    public abstract void getPowerSupplyPortEnabled(CompletionCallbackWith arg1);

    public abstract void getQuickSpinEnabled(CompletionCallbackWith arg1);

    public abstract void getRCSwitchFlightModeMapping(CompletionCallbackWith arg1);

    public RTK getRTK() {
    }

    public RollPitchControlMode getRollPitchControlMode() {
    }

    public FlightCoordinateSystem getRollPitchCoordinateSystem() {
        return this.rollPitchCoordinateSystem;
    }

    public abstract void getSeriousLowBatteryWarningThreshold(CompletionCallbackWith arg1);

    public Simulator getSimulator() {
    }

    public abstract void getSmartReturnToHomeEnabled(CompletionCallbackWith arg1);

    public FlightControllerState getState() {
    }

    public abstract void getTerrainFollowModeEnabled(CompletionCallbackWith arg1);

    public abstract void getTripodModeEnabled(CompletionCallbackWith arg1);

    public abstract void getUrgentStopModeEnabled(CompletionCallbackWith arg1);

    public VerticalControlMode getVerticalControlMode() {
    }

    public VirtualFence getVirtualFence() {
    }

    public abstract void getVirtualStickModeEnabled(CompletionCallbackWith arg1);

    public abstract void getVisionEnabledState(CompletionCallbackWith arg1);

    public YawControlMode getYawControlMode() {
        return this.yawControlMode;
    }

    public abstract void initOnBoardIO(Integer arg1, IOStateOnBoard arg2, CompletionCallback arg3);

    public abstract boolean isAccessLockerSupported();

    public abstract boolean isFlightAssistantSupported();

    public abstract boolean isLandingGearMovable();

    public abstract boolean isOnboardFChannelAvailable();

    public abstract boolean isOnboardSDKDeviceAvailable();

    public abstract boolean isPropellerCalibrationSupported();

    public abstract boolean isRTKSupported();

    public abstract boolean isVirtualFenceSupported();

    public boolean isVirtualStickAdvancedModeEnabled() {
    }

    public abstract boolean isVirtualStickControlModeAvailable();

    public abstract void lockCourseUsingCurrentHeading(CompletionCallback arg1);

    public abstract void reboot(CompletionCallback arg1);

    public abstract void removeNavigationSystemErrorCallback(dji.common.flightcontroller.NavigationSystemError.Callback arg1);

    public void savePipelinesLog(boolean z) {
        LogAdapter.saveLog = z;
    }

    public abstract void sendDataToOnboardSDKDevice(byte[] arg1, CompletionCallback arg2);

    public abstract void sendVirtualStickFlightControlData(FlightControlData arg1, CompletionCallback arg2);

    public void setADSBAvoidanceActionCallback(Callback airSenseAvoidanceAction$Callback0) {
    }

    public void setASBInformationCallback(dji.common.flightcontroller.adsb.AirSenseSystemInformation.Callback airSenseSystemInformation$Callback0) {
    }

    public abstract void setAutoQuickSpinEnabled(boolean arg1, CompletionCallback arg2);

    public abstract void setCinematicBrakeSensitivity(int arg1, CompletionCallback arg2);

    public abstract void setCinematicModeEnabled(boolean arg1, CompletionCallback arg2);

    public abstract void setCinematicYawSpeed(float arg1, CompletionCallback arg2);

    public abstract void setConnectionFailSafeBehavior(ConnectionFailSafeBehavior arg1, CompletionCallback arg2);

    public abstract void setControlGimbalBehavior(ControlGimbalBehavior arg1, CompletionCallback arg2);

    public abstract void setControlMode(ControlMode arg1, CompletionCallback arg2);

    public abstract void setESCBeepEnabled(boolean arg1, CompletionCallback arg2);

    public abstract void setFlightOrientationMode(FlightOrientationMode arg1, CompletionCallback arg2);

    public abstract void setGoHomeHeightInMeters(int arg1, CompletionCallback arg2);

    public void setGravityCenterStateCallback(dji.common.flightcontroller.GravityCenterState.Callback gravityCenterState$Callback0) {
    }

    public abstract void setHomeLocation(LocationCoordinate2D arg1, CompletionCallback arg2);

    public abstract void setHomeLocationUsingAircraftCurrentLocation(CompletionCallback arg1);

    public abstract void setIMUStateCallback(dji.common.flightcontroller.imu.IMUState.Callback arg1);

    public abstract void setLEDsEnabledSettings(LEDsSettings arg1, CompletionCallback arg2);

    public abstract void setLowBatteryWarningThreshold(int arg1, CompletionCallback arg2);

    public void setMaxFlightHeight(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMaxFlightRadius(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMaxFlightRadiusLimitationEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public abstract void setMultipleFlightModeEnabled(boolean arg1, CompletionCallback arg2);

    public abstract void setNoviceModeEnabled(boolean arg1, CompletionCallback arg2);

    public abstract void setOnBoardIO(Integer arg1, IOStateOnBoard arg2, CompletionCallback arg3);

    public void setOnboardSDKDeviceDataCallback(OnboardSDKDeviceDataCallback flightController$OnboardSDKDeviceDataCallback0) {
    }

    public abstract void setOsdkEnabledState(OSDKEnabledState arg1, CompletionCallback arg2);

    public abstract void setPPSEnabledState(OSDKEnabledState arg1, CompletionCallback arg2);

    public abstract void setPowerSupplyPortEnabled(boolean arg1, CompletionCallback arg2);

    public void setRollPitchControlMode(RollPitchControlMode rollPitchControlMode0) {
        this.rollPitchControlMode = rollPitchControlMode0;
    }

    public void setRollPitchCoordinateSystem(FlightCoordinateSystem flightCoordinateSystem0) {
    }

    public abstract void setSeriousLowBatteryWarningThreshold(int arg1, CompletionCallback arg2);

    public abstract void setSmartReturnToHomeEnabled(boolean arg1, CompletionCallback arg2);

    void setState(FlightControllerState flightControllerState0) {
    }

    public void setStateCallback(dji.common.flightcontroller.FlightControllerState.Callback flightControllerState$Callback0) {
    }

    public abstract void setTerrainFollowModeEnabled(Boolean arg1, CompletionCallback arg2);

    public abstract void setTripodModeEnabled(boolean arg1, CompletionCallback arg2);

    public void setUpgradeSelfCallback(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public abstract void setUrgentStopModeEnabled(boolean arg1, CompletionCallback arg2);

    public void setVerticalControlMode(VerticalControlMode verticalControlMode0) {
    }

    public void setVirtualStickAdvancedModeEnabled(boolean z) {
    }

    public abstract void setVirtualStickModeEnabled(boolean arg1, CompletionCallback arg2);

    public abstract void setVisionEnabledState(OSDKEnabledState arg1, CompletionCallback arg2);

    public void setYawControlMode(YawControlMode yawControlMode0) {
        this.yawControlMode = yawControlMode0;
    }

    public abstract void startGoHome(CompletionCallback arg1);

    public abstract void startGravityCenterCalibration(CompletionCallback arg1);

    public abstract void startIMUCalibration(int arg1, CompletionCallback arg2);

    public abstract void startIMUCalibration(CompletionCallback arg1);

    public abstract void startLanding(CompletionCallback arg1);

    public abstract void startPrecisionTakeoff(CompletionCallback arg1);

    public abstract void startPropellerCalibration(CompletionCallback arg1);

    public abstract void startTakeoff(CompletionCallback arg1);

    public abstract void stopGravityCenterCalibration(CompletionCallback arg1);

    public abstract void stopPropellerCalibration(CompletionCallback arg1);

    public abstract void turnOffMotors(CompletionCallback arg1);

    public abstract void turnOnMotors(CompletionCallback arg1);
}

