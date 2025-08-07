package dji.sdk.mission.timeline.actions;

import dji.common.error.DJIError;
import dji.common.error.DJISDKError;
import dji.common.flightcontroller.virtualstick.RollPitchControlMode;
import dji.common.flightcontroller.virtualstick.VerticalControlMode;
import dji.common.flightcontroller.virtualstick.YawControlMode;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.sdk.flightcontroller.FlightController;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.timeline.utils.RetryExecutor.BaseRetryCommand;
import dji.sdk.mission.timeline.utils.RetryExecutor;

public class AircraftYawAction extends MissionAction {
    class SetVirtualStickModeEnabledCmd extends BaseRetryCommand {
        private boolean enableStatus;

        public SetVirtualStickModeEnabledCmd(AircraftYawAction aircraftYawAction0, boolean z) {
        }

        @Override  // dji.sdk.mission.timeline.utils.RetryExecutor$BaseRetryCommand
        public void onExecute(CompletionCallback commonCallbacks$CompletionCallback0) {

            class dji.sdk.mission.timeline.actions.AircraftYawAction.SetVirtualStickModeEnabledCmd.1 implements CompletionCallback {
                final CompletionCallback val$callback;

                dji.sdk.mission.timeline.actions.AircraftYawAction.SetVirtualStickModeEnabledCmd.1(SetVirtualStickModeEnabledCmd aircraftYawAction$SetVirtualStickModeEnabledCmd0, CompletionCallback commonCallbacks$CompletionCallback0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            }

        }
    }

    private static final int DATA_PUSH_COMMON_FREQUENCY;
    private static final float POSITIVE_OFFSET;
    private static final float STOP_OFFSET;
    private boolean checkOnce;
    private static int delayCount;
    private int delayCounter;
    private FlightController flightController;
    private boolean isAbsolute;
    private RollPitchControlMode oldRollPitchControlMode;
    private VerticalControlMode oldVerticalControlMode;
    private YawControlMode oldYawControlMode;
    private float previousYaw;
    private float rotateSpeed;
    private float startAngle;
    private float yawAngle;
    private float yawRotated;

    static {
    }

    public AircraftYawAction(float f, float f1) {
    }

    public AircraftYawAction(float f, boolean z) {
    }

    static int access$002(int v) {
        AircraftYawAction.delayCount = v;
        return v;
    }

    static int access$100(AircraftYawAction aircraftYawAction0) {
    }

    static void access$200(AircraftYawAction aircraftYawAction0) {
    }

    static FlightController access$400(AircraftYawAction aircraftYawAction0) {
    }

    private void backupControlMode() {
    }

    private float calculateOffset(float f, float f1) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public DJIError checkValidity() {
    }

    private FlightController getFlightController() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public boolean isPausable() {
    }

    private boolean isReachAbsoluteYawAngle(float f) {
    }

    private boolean isReachRelativeYawAngle(float f) {
    }

    private boolean isReachYawAngle(float f) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    protected void onReceivedOSDData(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void pause() {

        class dji.sdk.mission.timeline.actions.AircraftYawAction.4 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.AircraftYawAction.4() {
                AircraftYawAction.this = aircraftYawAction0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    private float prepareAbsoluteYawValue(float f) {
    }

    private void restoreControlMode() {
    }

    private void restoreFlagVariables() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void resume() {

        class dji.sdk.mission.timeline.actions.AircraftYawAction.5 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.AircraftYawAction.5() {
                AircraftYawAction.this = aircraftYawAction0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    private void rotate() {

        class dji.sdk.mission.timeline.actions.AircraftYawAction.2 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.AircraftYawAction.2(AircraftYawAction aircraftYawAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 != null) {
                    AircraftYawAction.this.retryCommand(dJIError0);
                    return;
                }
                AircraftYawAction.this.canSendCommand.set(true);
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void run() {
    }

    private void startExecution() {
        this.restoreFlagVariables();
        this.flightController = this.getFlightController();
        if(this.flightController == null) {
            MissionControl.getInstance().onStartWithError(this, DJISDKError.DEVICE_NOT_FOUND);
            return;
        }
        RetryExecutor.getInstance().run(new SetVirtualStickModeEnabledCmd(this, true), new CompletionCallback() {
            {
                AircraftYawAction.this = aircraftYawAction0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 == null) {
                    AircraftYawAction.this.startRun();
                    return;
                }
                MissionControl.getInstance().onStartWithError(AircraftYawAction.this, dJIError0);
            }
        });
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void startListen() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void stop() {

        class dji.sdk.mission.timeline.actions.AircraftYawAction.6 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.AircraftYawAction.6(AircraftYawAction aircraftYawAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                AircraftYawAction.this.yawRotated = 0.0f;
                AircraftYawAction.this.stopRun(null);
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void stopListen() {
    }

    private void stopRotate() {

        class dji.sdk.mission.timeline.actions.AircraftYawAction.3 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.AircraftYawAction.3(AircraftYawAction aircraftYawAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }
}

