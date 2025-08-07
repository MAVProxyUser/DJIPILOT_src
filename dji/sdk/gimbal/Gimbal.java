package dji.sdk.gimbal;

import dji.common.error.DJIGimbalError;
import dji.common.gimbal.Attitude;
import dji.common.gimbal.Axis;
import dji.common.gimbal.BothControlGimbals;
import dji.common.gimbal.EndpointDirection;
import dji.common.gimbal.GimbalMode;
import dji.common.gimbal.MotorControlPreset;
import dji.common.gimbal.MovementSettingsProfile;
import dji.common.gimbal.MultiGimbalConnectionWorkingStatus.Builder;
import dji.common.gimbal.MultiGimbalConnectionWorkingStatus;
import dji.common.gimbal.ResetDirection;
import dji.common.gimbal.Rotation;
import dji.common.gimbal.XPortState.GimbalBalanceDetectionState.Callback;
import dji.common.handheldcontroller.ControllerMode;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.util.CompletionTester.KeyHolder;
import dji.internal.util.CompletionTester;
import dji.sdk.base.BaseComponent;
import java.util.Map;

public abstract class Gimbal extends BaseComponent {
    public interface BatteryChargeRemainingCallback {
        void onUpdate(int arg1);
    }

    private static final String TAG;
    protected Attitude attitude;
    protected KeyHolder gimbalCalibHolder;
    protected CompletionTester gimbalCalibrationCompletionTester;
    protected CompletionTester gimbalChangeModeCompletionTester;
    protected KeyHolder gimbalChangeModeHolder;
    protected CompletionTester gimbalResetCompletionTester;
    protected KeyHolder gimbalResetHolder;

    public void applyMotorControlPreset(MotorControlPreset motorControlPreset0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
        super.destroy();
    }

    public abstract void fineTunePitchInDegrees(float arg1, CompletionCallback arg2);

    public abstract void fineTuneRollInDegrees(float arg1, CompletionCallback arg2);

    public abstract void fineTuneYawInDegrees(float arg1, CompletionCallback arg2);

    public void getAttitudeSynchronizationEnabled(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public BothControlGimbals getBothControlGimbals() {
    }

    public Map getCapabilities() {
    }

    public void getControllerDeadband(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public abstract void getControllerMaxSpeed(Axis arg1, CompletionCallbackWith arg2);

    public void getControllerMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public abstract void getControllerSmoothingFactor(Axis arg1, CompletionCallbackWith arg2);

    public abstract void getControllerSpeedCoefficient(Axis arg1, CompletionCallbackWith arg2);

    public String getDisplayName() {
    }

    public void getEndpoint(EndpointDirection endpointDirection0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getInvertedControlEnabled(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIGimbalError.COMMON_UNSUPPORTED);
    }

    public void getMotorControlGyroFilteringFactor(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMotorControlPreControl(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMotorControlStiffness(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMotorControlStrength(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMotorEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public abstract void getMovementSettingsProfile(CompletionCallbackWith arg1);

    public MultiGimbalConnectionWorkingStatus getMultiGimbalAttitudeSynchronizationStatus() {
        BothControlGimbals bothControlGimbals0 = this.getBothControlGimbals();
        if(bothControlGimbals0 == null) {
            return null;
        }
        Builder multiGimbalConnectionWorkingStatus$Builder0 = Builder.aMultiGimbalConnectionWorkingStatus();
        multiGimbalConnectionWorkingStatus$Builder0.isMultiGimbalConnectionWorking(bothControlGimbals0.isBothControl());
        int[] arr_v = bothControlGimbals0.getCtrlGimbals();
        if(arr_v == null) {
            return null;
        }
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            switch(v1) {
                case 0: {
                    multiGimbalConnectionWorkingStatus$Builder0.isLeftGimbalRunningWithMultiGimbalConnection(true);
                    break;
                }
                case 1: {
                    multiGimbalConnectionWorkingStatus$Builder0.isRightGimbalRunningWithMultiGimbalConnection(true);
                    break;
                }
                default: {
                    if(v1 == 2) {
                        multiGimbalConnectionWorkingStatus$Builder0.isUpperGimbalRunningWithMultiGimbalConnection(true);
                    }
                }
            }
        }
        return multiGimbalConnectionWorkingStatus$Builder0.build();
    }

    public abstract void getPitchRangeExtensionEnabled(CompletionCallbackWith arg1);

    public abstract void getSmoothTrackAcceleration(Axis arg1, CompletionCallbackWith arg2);

    public abstract void getSmoothTrackDeadband(Axis arg1, CompletionCallbackWith arg2);

    public abstract void getSmoothTrackEnabled(Axis arg1, CompletionCallbackWith arg2);

    public abstract void getSmoothTrackSpeed(Axis arg1, CompletionCallbackWith arg2);

    public void getYawSimultaneousFollowEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void init(int v) {
    }

    public abstract void reset(Axis arg1, ResetDirection arg2, CompletionCallback arg3);

    public abstract void reset(CompletionCallback arg1);

    public void resetControlParameters(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public abstract void resetYaw(CompletionCallback arg1);

    public void restoreFactorySettings(CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIGimbalError.COMMON_UNSUPPORTED);
    }

    public abstract void rotate(Rotation arg1, CompletionCallback arg2);

    public void setAttitudeSynchronizationEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIGimbalError.COMMON_UNSUPPORTED);
    }

    public void setBalanceCheckCallback(Callback gimbalBalanceDetectionState$Callback0) {
    }

    public void setBatteryChargeRemainingCallback(BatteryChargeRemainingCallback gimbal$BatteryChargeRemainingCallback0) {
    }

    public void setConcentricityCheckCallback(dji.common.gimbal.XPortState.GimbalCoaxialityDetectionState.Callback gimbalCoaxialityDetectionState$Callback0) {
    }

    public void setControllerDeadband(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public abstract void setControllerMaxSpeed(Axis arg1, int arg2, CompletionCallback arg3);

    public void setControllerMode(ControllerMode controllerMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public abstract void setControllerSmoothingFactor(Axis arg1, int arg2, CompletionCallback arg3);

    public abstract void setControllerSpeedCoefficient(Axis arg1, int arg2, CompletionCallback arg3);

    public void setEndpoint(EndpointDirection endpointDirection0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setInvertedControlEnabled(Axis axis0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public abstract void setMode(GimbalMode arg1, CompletionCallback arg2);

    public void setMotorControlGyroFilteringFactor(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMotorControlPreControl(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMotorControlStiffness(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIGimbalError.COMMON_UNSUPPORTED);
    }

    public void setMotorControlStrength(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMotorEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIGimbalError.COMMON_UNSUPPORTED);
    }

    public abstract void setMovementSettingsCallback(dji.common.gimbal.MovementSettings.Callback arg1);

    public abstract void setMovementSettingsProfile(MovementSettingsProfile arg1, CompletionCallback arg2);

    public abstract void setPitchRangeExtensionEnabled(boolean arg1, CompletionCallback arg2);

    public abstract void setSmoothTrackAcceleration(Axis arg1, int arg2, CompletionCallback arg3);

    public abstract void setSmoothTrackDeadband(Axis arg1, int arg2, CompletionCallback arg3);

    public abstract void setSmoothTrackEnabled(Axis arg1, boolean arg2, CompletionCallback arg3);

    public abstract void setSmoothTrackSpeed(Axis arg1, int arg2, CompletionCallback arg3);

    public abstract void setStateCallback(dji.common.gimbal.GimbalState.Callback arg1);

    public void setStiffnessSelfTuningCallback(dji.common.gimbal.XPortState.GimbalControlParametersAutoTuningState.Callback gimbalControlParametersAutoTuningState$Callback0) {
    }

    public void setYawSimultaneousFollowEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startBalanceDetection(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startBalanceTest(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public abstract void startCalibration(CompletionCallback arg1);

    public void startConcentricityDetection(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startControlParametersAutoTuning(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startMultiGimbalAttitudeSynchronization(int[] arr_v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopBalanceDetection(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopConcentricityDetection(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopControlParametersAutoTuning(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopMultiGimbalAttitudeSynchronization(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void toggleSelfie(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

