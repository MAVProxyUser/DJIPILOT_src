package dji.sdk.mission.timeline.actions;

import dji.common.error.DJIError;
import dji.common.error.DJISDKError;
import dji.common.gimbal.Attitude;
import dji.common.gimbal.CapabilityKey;
import dji.common.gimbal.GimbalMode;
import dji.common.gimbal.GimbalState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.DJIParamMinMaxCapability;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.KeyListener;
import dji.sdk.gimbal.Gimbal;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.error.GimbalAttitudeActionError;
import dji.thirdparty.rx.functions.Action1;

public class GimbalAttitudeAction extends MissionAction {
    private static final float ATTITUDE_DEVIATION;
    private static final float DEFAULT_COMPLETION_TIME;
    public static final float DISABLE;
    private static final float GIMBAL_ROTATE_PITCH_ROLL_THRESHOLD;
    private static final float GIMBAL_ROTATE_TIMEOUT;
    private static final float GIMBAL_ROTATE_YAW_THRESHOLD;
    private KeyListener attitudeListener;
    private double completionTime;
    private Gimbal gimbal;
    private int gimbalIndex;
    private GimbalMode gimbalMode;
    private GimbalState gimbalState;
    private boolean hasInitAttitude;
    private float initialPitch;
    private float initialRoll;
    private float initialYaw;
    private KeyListener isPitchAtStopListener;
    private boolean isPitchAvailable;
    private boolean isPitchUpExtensionEnabled;
    private KeyListener isRollAtStopListener;
    private boolean isRollAvailable;
    private KeyListener isYawAtStopListener;
    private boolean isYawAvailable;
    private long lastDate;
    private KeyListener listener;
    private double remainingTime;
    private Attitude targetAttitude;
    private KeyListener yawAngleWithAircraftListener;

    public GimbalAttitudeAction(Attitude attitude0) {
    }

    static boolean access$000(GimbalAttitudeAction gimbalAttitudeAction0) {
    }

    static boolean access$002(GimbalAttitudeAction gimbalAttitudeAction0, boolean z) {
    }

    static double access$100(GimbalAttitudeAction gimbalAttitudeAction0) {
    }

    static double access$102(GimbalAttitudeAction gimbalAttitudeAction0, double f) {
    }

    static long access$200(GimbalAttitudeAction gimbalAttitudeAction0) {
    }

    static boolean access$300(GimbalAttitudeAction gimbalAttitudeAction0) {
        return gimbalAttitudeAction0.isAtTargetAttitude();
    }

    static Attitude access$400(GimbalAttitudeAction gimbalAttitudeAction0) {
    }

    static boolean access$500(GimbalAttitudeAction gimbalAttitudeAction0, Attitude attitude0, Attitude attitude1, float f, Attitude attitude2) {
    }

    static void access$600(GimbalAttitudeAction gimbalAttitudeAction0) {
    }

    static void access$700(GimbalAttitudeAction gimbalAttitudeAction0, DJIError dJIError0) {
    }

    static Gimbal access$800(GimbalAttitudeAction gimbalAttitudeAction0) {
    }

    static void access$900(GimbalAttitudeAction gimbalAttitudeAction0) {
    }

    private DJIError checkAttiValueCapability(Gimbal gimbal0, CapabilityKey capabilityKey0, float f, DJIError dJIError0) {
        if(f != 3.402823E+38f) {
            DJIParamMinMaxCapability dJIParamMinMaxCapability0 = (DJIParamMinMaxCapability)gimbal0.getCapabilities().get(capabilityKey0);
            return !(f < dJIParamMinMaxCapability0.getMin().floatValue()) && !(f > dJIParamMinMaxCapability0.getMax().floatValue()) ? null : dJIError0;
        }
        return null;
    }

    private void checkGimbalStartToRotateAndRetryIfNot(DJIError dJIError0) {

        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.4 implements Action1 {
            final Attitude val$attitude;
            final DJIError val$error;

            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.4(GimbalAttitudeAction gimbalAttitudeAction0, Attitude attitude0, DJIError dJIError0) {
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public DJIError checkValidity() {
        this.gimbal = this.getGimbal();
        if(this.gimbal != null && this.gimbal.getCapabilities() != null) {
            DJIError dJIError0 = this.checkAttiValueCapability(this.gimbal, CapabilityKey.ADJUST_PITCH, this.targetAttitude.getPitch(), GimbalAttitudeActionError.PITCH_OUTSIDE_MAX_CAPABILITIES);
            if(dJIError0 != null) {
                return dJIError0;
            }
            DJIError dJIError1 = this.checkAttiValueCapability(this.gimbal, CapabilityKey.ADJUST_YAW, this.targetAttitude.getYaw(), GimbalAttitudeActionError.YAW_OUTSIDE_MAX_CAPABILITIES);
            if(dJIError1 != null) {
                return dJIError1;
            }
            DJIError dJIError2 = this.checkAttiValueCapability(this.gimbal, CapabilityKey.ADJUST_ROLL, this.targetAttitude.getRoll(), GimbalAttitudeActionError.ROLL_OUTSIDE_MAX_CAPABILITIES);
            if(dJIError2 != null) {
                return dJIError2;
            }
            return (this.remainingTime < 0.0) ? GimbalAttitudeActionError.COMPLETION_TIME_INVALID : null;
        }
        return DJISDKError.DEVICE_NOT_FOUND;
    }

    private boolean equalsInDeviation(Attitude attitude0, Attitude attitude1, float f, Attitude attitude2) {
    }

    public double getCompletionTime() {
    }

    private Gimbal getGimbal() {
    }

    public GimbalMode getGimbalMode() {
    }

    private GimbalState getGimbalState() {
    }

    public Attitude getTargetAttitude() {
    }

    private boolean isAtTargetAttitude() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public boolean isPausable() {
    }

    private boolean isReached(float f, float f1, float f2, float f3) {
    }

    private void onGimbalRotation() {
    }

    private void onGimbalStateUpdated() {
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void onRetryCommand() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void pause() {
        if(this.gimbal != null) {
            this.stopRotateGimbal(new CompletionCallback() {
                {
                    GimbalAttitudeAction.this = gimbalAttitudeAction0;
                    super();
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            });
            return;
        }
        MissionControl.getInstance().onResumeWithError(this, DJISDKError.DEVICE_NOT_FOUND);
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void resume() {
    }

    private void rotateGimbal() {

        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.5 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.5(GimbalAttitudeAction gimbalAttitudeAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void run() {
    }

    public void setCompletionTime(double f) {
    }

    public void setGimbalIndex(int v) {
    }

    public void setGimbalMode(GimbalMode gimbalMode0) {
        this.gimbalMode = gimbalMode0;
    }

    private void setGimbalWorkMode() {

        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.7 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.7(GimbalAttitudeAction gimbalAttitudeAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 != null) {
                    GimbalAttitudeAction.this.retryCommand(dJIError0);
                }
            }
        }

    }

    private void setPitchRangeExtensionEnabled() {

        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.6 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.6(GimbalAttitudeAction gimbalAttitudeAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {

                class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.6.1 implements CompletionCallbackWith {
                    dji.sdk.mission.timeline.actions.GimbalAttitudeAction.6.1(dji.sdk.mission.timeline.actions.GimbalAttitudeAction.6 gimbalAttitudeAction$60) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onFailure(DJIError dJIError0) {
                    }

                    public void onSuccess(Boolean boolean0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }

    }

    private void startExecution() {
        if(this.gimbal != null) {
            this.startRun();
            this.startRotateGimbal();
            return;
        }
        MissionControl.getInstance().onStartWithError(this, DJISDKError.DEVICE_NOT_FOUND);
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void startListen() {
    }

    private void startListenToCheckRotationResult() {

        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.10 implements KeyListener {
            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.10() {
                GimbalAttitudeAction.this = gimbalAttitudeAction0;
                super();
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }


        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.11 implements KeyListener {
            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.11(GimbalAttitudeAction gimbalAttitudeAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }


        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.12 implements KeyListener {
            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.12() {
                GimbalAttitudeAction.this = gimbalAttitudeAction0;
                super();
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }


        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.13 implements KeyListener {
            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.13(GimbalAttitudeAction gimbalAttitudeAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }


        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.8 implements KeyListener {
            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.8(GimbalAttitudeAction gimbalAttitudeAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }


        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.9 implements KeyListener {
            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.9(GimbalAttitudeAction gimbalAttitudeAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }

    }

    private void startRotateGimbal() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void stop() {

        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.3 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.3(GimbalAttitudeAction gimbalAttitudeAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                GimbalAttitudeAction.this.stopRun(dJIError0);
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void stopListen() {
        if(this.listener != null) {
            KeyManager.getInstance().removeListener(this.listener);
            KeyManager.getInstance().removeListener(this.attitudeListener);
            KeyManager.getInstance().removeListener(this.yawAngleWithAircraftListener);
            KeyManager.getInstance().removeListener(this.isPitchAtStopListener);
            KeyManager.getInstance().removeListener(this.isRollAtStopListener);
            KeyManager.getInstance().removeListener(this.isYawAtStopListener);
        }
    }

    private void stopRotateGimbal(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void updateCacheKeyValue() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void willRun() {

        class dji.sdk.mission.timeline.actions.GimbalAttitudeAction.1 implements CompletionCallbackWith {
            dji.sdk.mission.timeline.actions.GimbalAttitudeAction.1(GimbalAttitudeAction gimbalAttitudeAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            public void onSuccess(Boolean boolean0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }
}

