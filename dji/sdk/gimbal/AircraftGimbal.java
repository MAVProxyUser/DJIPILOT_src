package dji.sdk.gimbal;

import dji.common.error.DJIError;
import dji.common.error.DJIGimbalError;
import dji.common.gimbal.Attitude;
import dji.common.gimbal.Axis;
import dji.common.gimbal.BalanceTestResult;
import dji.common.gimbal.CapabilityKey;
import dji.common.gimbal.GimbalMode;
import dji.common.gimbal.GimbalState.Builder;
import dji.common.gimbal.GimbalState.Callback;
import dji.common.gimbal.GimbalState;
import dji.common.gimbal.MovementSettingsProfile;
import dji.common.gimbal.ResetDirection;
import dji.common.gimbal.Rotation;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.midware.data.model.P3.DataGimbalAbsAngleControl;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.midware.data.model.P3.DataGimbalGetPushUserParams;
import dji.midware.util.DoubleCameraSupportUtil;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.Map;

public class AircraftGimbal extends Gimbal {
    private static final String TAG;
    protected int calibrationProgress;
    protected GimbalState gimbalState;
    protected boolean isCalibrating;
    protected boolean isCalibrationSuccessful;
    static final String lGk;
    static final String lGl;
    static final String lGm;
    static final String lGn;
    static final String lGo;
    static final String lGp;
    static final String lGq;
    protected Callback lGr;
    protected dji.common.gimbal.MovementSettings.Callback lGs;
    protected Runnable lGt;
    protected final Builder lGu;
    protected boolean lGv;
    protected BalanceTestResult lGw;
    protected BalanceTestResult lGx;
    private GimbalMode lGy;
    protected DataGimbalGetPushUserParams lGz;

    private boolean O000(float f, float f1) {
    }

    private boolean O0000(float f, float f1) {
    }

    private boolean O00000(float f, float f1) {
    }

    private void Wwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    protected void Wwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    boolean Wwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BalanceTestResult balanceTestResult0) {
    }

    static GimbalMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftGimbal aircraftGimbal0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, CapabilityKey capabilityKey0, CapabilityKey capabilityKey1, String s, String s1, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.gimbal.AircraftGimbal.7 implements DJIGetCallback {
            final AircraftGimbal lGA;
            final CompletionCallbackWith val$callback;

            dji.sdk.gimbal.AircraftGimbal.7(AircraftGimbal aircraftGimbal0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGimbalAbsAngleControl dataGimbalAbsAngleControl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGimbalGetPushParams dataGimbalGetPushParams0) {
    }

    protected DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, CapabilityKey capabilityKey0, CapabilityKey capabilityKey1, String s, String s1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, CapabilityKey capabilityKey0, CapabilityKey capabilityKey1, String s, String s1, Object object0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.gimbal.AircraftGimbal.6 implements DJISetCallback {
            final AircraftGimbal lGA;
            final CompletionCallback val$callback;

            dji.sdk.gimbal.AircraftGimbal.6(AircraftGimbal aircraftGimbal0, CompletionCallback commonCallbacks$CompletionCallback0) {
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

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BalanceTestResult balanceTestResult0) {
    }

    public Attitude dOj() {
    }

    public GimbalState dOk() {
    }

    protected void dOl() {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void destroy() {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void fineTunePitchInDegrees(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void fineTuneRollInDegrees(float f, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.gimbal.AircraftGimbal.5 implements DJIActionCallback {
            final AircraftGimbal lGA;
            final CompletionCallback val$callback;

            dji.sdk.gimbal.AircraftGimbal.5(AircraftGimbal aircraftGimbal0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void fineTuneYawInDegrees(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public Map getCapabilities() {
        return (Map)CacheHelper.Kkkkkkkkkkkkkk(this.index, "Capabilities");
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getControllerMaxSpeed(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getControllerSmoothingFactor(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getControllerSpeedCoefficient(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    protected int getExpectedSenderIdByIndex() {
        return DoubleCameraSupportUtil.Sm(this.index);
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "FirmwareVersion", new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final AircraftGimbal lGA;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getMovementSettingsProfile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getPitchRangeExtensionEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(KeyHelper.getGimbalKey(this.index, "PitchRangeExtensionEnabled"), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final AircraftGimbal lGA;
            final CompletionCallbackWith val$callback;

            {
                AircraftGimbal.this = aircraftGimbal0;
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

    @Override  // dji.sdk.gimbal.Gimbal
    public void getSmoothTrackAcceleration(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(axis0, CapabilityKey.PITCH_SMOOTH_TRACK_ACCELERATION, CapabilityKey.YAW_SMOOTH_TRACK_ACCELERATION, "PitchSmoothTrackAcceleration", "YawSmoothTrackAcceleration", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getSmoothTrackDeadband(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getSmoothTrackEnabled(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getSmoothTrackSpeed(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getYawSimultaneousFollowEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.gimbal.AircraftGimbal.12 implements DJIGetCallback {
            final AircraftGimbal lGA;
            final CompletionCallbackWith val$callback;

            dji.sdk.gimbal.AircraftGimbal.12(AircraftGimbal aircraftGimbal0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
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
    public boolean isConnected() {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushParams dataGimbalGetPushParams0) {
    }

    public void onEvent3MainThread(DataGimbalGetPushUserParams dataGimbalGetPushUserParams0) {
    }

    protected void registerListener() {
    }

    protected void removeListener() {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void reset(Axis axis0, ResetDirection resetDirection0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void reset(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void resetYaw(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void restoreFactorySettings(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().performAction(KeyHelper.getGimbalKey(this.index, "RestoreFactorySettings"), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final AircraftGimbal lGA;
            final CompletionCallback val$callback;

            {
                AircraftGimbal.this = aircraftGimbal0;
                this.val$callback = commonCallbacks$CompletionCallback0;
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

    @Override  // dji.sdk.gimbal.Gimbal
    public void rotate(Rotation rotation0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.gimbal.AircraftGimbal.4 implements DJIActionCallback {
            final AircraftGimbal lGA;
            final CompletionCallback val$callback;

            dji.sdk.gimbal.AircraftGimbal.4(AircraftGimbal aircraftGimbal0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setControllerMaxSpeed(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setControllerSmoothingFactor(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setControllerSpeedCoefficient(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setMode(GimbalMode gimbalMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.lGy = gimbalMode0;
        DJISDKCache.getInstance().setValue(KeyHelper.getGimbalKey(this.index, "Mode"), gimbalMode0, null);
        this.Wwww(commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setMovementSettingsCallback(dji.common.gimbal.MovementSettings.Callback movementSettings$Callback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setMovementSettingsProfile(MovementSettingsProfile movementSettingsProfile0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setPitchRangeExtensionEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.gimbal.AircraftGimbal.8 implements DJISetCallback {
            final AircraftGimbal lGA;
            final CompletionCallback val$callback;

            dji.sdk.gimbal.AircraftGimbal.8(AircraftGimbal aircraftGimbal0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setSmoothTrackAcceleration(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setSmoothTrackDeadband(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setSmoothTrackEnabled(Axis axis0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIGimbalError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setSmoothTrackSpeed(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setStateCallback(Callback gimbalState$Callback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setYawSimultaneousFollowEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.gimbal.AircraftGimbal.11 implements DJISetCallback {
            final AircraftGimbal lGA;
            final CompletionCallback val$callback;

            dji.sdk.gimbal.AircraftGimbal.11(AircraftGimbal aircraftGimbal0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void startCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    protected void vA(boolean z) {
    }

    protected void vB(boolean z) {
    }

    protected void vz(boolean z) {
        this.isCalibrating = z;
    }
}

