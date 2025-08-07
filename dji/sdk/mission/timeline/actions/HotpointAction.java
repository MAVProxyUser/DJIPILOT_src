package dji.sdk.mission.timeline.actions;

import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.flightcontroller.FlightControllerState;
import dji.common.mission.hotpoint.HotpointMission;
import dji.common.mission.hotpoint.HotpointMissionEvent;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.keysdk.callback.KeyListener;
import dji.sdk.flightcontroller.FlightController;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.hotpoint.HotpointMissionOperatorListener;
import dji.sdk.mission.timeline.utils.RetryExecutor.BaseRetryCommand;
import dji.sdk.mission.timeline.utils.RetryExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

public class HotpointAction extends MissionAction {
    class PauseHotpointMissionCmd extends BaseRetryCommand {
        @Override  // dji.sdk.mission.timeline.utils.RetryExecutor$BaseRetryCommand
        public void onExecute(CompletionCallback commonCallbacks$CompletionCallback0) {

            class dji.sdk.mission.timeline.actions.HotpointAction.PauseHotpointMissionCmd.1 implements CompletionCallback {
                final CompletionCallback val$callback;

                dji.sdk.mission.timeline.actions.HotpointAction.PauseHotpointMissionCmd.1(PauseHotpointMissionCmd hotpointAction$PauseHotpointMissionCmd0, CompletionCallback commonCallbacks$CompletionCallback0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            }

        }
    }

    class ResumeHotpointMissionCmd extends BaseRetryCommand {
        ResumeHotpointMissionCmd(HotpointAction hotpointAction0) {
        }

        @Override  // dji.sdk.mission.timeline.utils.RetryExecutor$BaseRetryCommand
        public void onExecute(CompletionCallback commonCallbacks$CompletionCallback0) {
            dji.sdk.mission.timeline.actions.HotpointAction.ResumeHotpointMissionCmd.1 hotpointAction$ResumeHotpointMissionCmd$10 = new CompletionCallback(commonCallbacks$CompletionCallback0) {
                final CompletionCallback val$callback;

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            };
            MissionControl.getInstance().getHotpointMissionOperator().resume(hotpointAction$ResumeHotpointMissionCmd$10);
        }
    }

    class StartHotpointMissionCmd extends BaseRetryCommand {
        private HotpointMission hotpointMission;

        public StartHotpointMissionCmd(HotpointMission hotpointMission0) {
            this.hotpointMission = hotpointMission0;
        }

        @Override  // dji.sdk.mission.timeline.utils.RetryExecutor$BaseRetryCommand
        public void onExecute(CompletionCallback commonCallbacks$CompletionCallback0) {

            class dji.sdk.mission.timeline.actions.HotpointAction.StartHotpointMissionCmd.1 implements CompletionCallback {
                final CompletionCallback val$callback;

                dji.sdk.mission.timeline.actions.HotpointAction.StartHotpointMissionCmd.1(CompletionCallback commonCallbacks$CompletionCallback0) {
                    StartHotpointMissionCmd.this = hotpointAction$StartHotpointMissionCmd0;
                    this.val$callback = commonCallbacks$CompletionCallback0;
                    super();
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            }

        }
    }

    class StopHotpointMissionCmd extends BaseRetryCommand {
        StopHotpointMissionCmd(HotpointAction hotpointAction0) {
        }

        @Override  // dji.sdk.mission.timeline.utils.RetryExecutor$BaseRetryCommand
        public void onExecute(CompletionCallback commonCallbacks$CompletionCallback0) {

            class dji.sdk.mission.timeline.actions.HotpointAction.StopHotpointMissionCmd.1 implements CompletionCallback {
                final CompletionCallback val$callback;

                dji.sdk.mission.timeline.actions.HotpointAction.StopHotpointMissionCmd.1(StopHotpointMissionCmd hotpointAction$StopHotpointMissionCmd0, CompletionCallback commonCallbacks$CompletionCallback0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            }

        }
    }

    private static final float DEFAULT_SURROUND_ANGLE;
    private FlightController flightController;
    private HotpointMissionOperatorListener hotpointListener;
    private HotpointMission hotpointMission;
    private HotpointMissionEvent hotpointMissionEvent;
    private AtomicBoolean isMissionStarted;
    private AtomicBoolean isMissionStopped;
    private boolean isOnExecuting;
    private boolean isOnExecutionFinish;
    private boolean isOnExecutionStart;
    private boolean isStartCmdCalled;
    private boolean isStopCmdCalled;
    private boolean isStopTriggered;
    private KeyListener locationListener;
    private double startLatitude;
    private double startLongitude;
    private float surroundingAngle;
    private double totalSurroundingAngle;

    public HotpointAction(HotpointMission hotpointMission0) {
    }

    public HotpointAction(HotpointMission hotpointMission0, float f) {
    }

    static HotpointMissionEvent access$002(HotpointAction hotpointAction0, HotpointMissionEvent hotpointMissionEvent0) {
    }

    static boolean access$102(HotpointAction hotpointAction0, boolean z) {
    }

    static void access$200(HotpointAction hotpointAction0) {
    }

    static boolean access$300(HotpointAction hotpointAction0) {
    }

    static boolean access$302(HotpointAction hotpointAction0, boolean z) {
    }

    static boolean access$400(HotpointAction hotpointAction0) {
    }

    static boolean access$402(HotpointAction hotpointAction0, boolean z) {
    }

    static void access$500(HotpointAction hotpointAction0, DJIError dJIError0) {
    }

    static boolean access$602(HotpointAction hotpointAction0, boolean z) {
        hotpointAction0.isStartCmdCalled = z;
        return z;
    }

    static boolean access$702(HotpointAction hotpointAction0, boolean z) {
    }

    private double angleFromOneCoordinateToOther(double f, double f1, double f2, double f3) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public DJIError checkValidity() {
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void getCacheKeyValue() {
    }

    public HotpointMission getHotpointMission() {
    }

    public float getSurroundingAngle() {
        return this.surroundingAngle;
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public boolean isPausable() {
    }

    private void onMissionFinish(DJIError dJIError0) {
    }

    private void onReceivedState(FlightControllerState flightControllerState0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void pause() {

        class dji.sdk.mission.timeline.actions.HotpointAction.1 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.HotpointAction.1(HotpointAction hotpointAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void resetStateBeforeStartRun() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void resume() {
        synchronized(this) {
            if(!this.isRunning()) {
                MissionControl.getInstance().onResumeWithError(this, DJIMissionError.NO_MISSION_RUNNING);
                return;
            }
            goto label_5;
        }
        return;
        try {
        label_5:
            if(this.isMissionStarted.get()) {
                RetryExecutor.getInstance().run(new ResumeHotpointMissionCmd(this), new CompletionCallback() {
                    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                    public void onResult(DJIError dJIError0) {
                    }
                });
            }
            else {
                MissionControl.getInstance().onResumeWithError(this, DJIMissionError.MISSION_NOT_STARTED);
            }
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void run() {
    }

    public void setSurroundingAngle(float f) {
    }

    private void startExecution() {
    }

    private void startHotpointMission() {
        this.hotpointListener = new HotpointMissionOperatorListener() {
            @Override  // dji.sdk.mission.hotpoint.HotpointMissionOperatorListener
            public void onExecutionFinish(DJIError dJIError0) {
            }

            @Override  // dji.sdk.mission.hotpoint.HotpointMissionOperatorListener
            public void onExecutionStart() {
            }

            @Override  // dji.sdk.mission.hotpoint.HotpointMissionOperatorListener
            public void onExecutionUpdate(HotpointMissionEvent hotpointMissionEvent0) {
                HotpointAction.access$002(HotpointAction.this, hotpointMissionEvent0);
                HotpointAction.access$102(HotpointAction.this, true);
                HotpointAction.access$200(HotpointAction.this);
            }
        };
        HotpointMissionOperatorListener hotpointMissionOperatorListener0 = this.hotpointListener;
        MissionControl.getInstance().getHotpointMissionOperator().addListener(hotpointMissionOperatorListener0);
        RetryExecutor.getInstance().run(new StartHotpointMissionCmd(this, this.hotpointMission), new CompletionCallback() {
            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        });
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void startListen() {

        class dji.sdk.mission.timeline.actions.HotpointAction.6 implements KeyListener {
            dji.sdk.mission.timeline.actions.HotpointAction.6(HotpointAction hotpointAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void stop() {
    }

    private void stopHotpointMission(DJIError dJIError0) {

        class dji.sdk.mission.timeline.actions.HotpointAction.5 implements CompletionCallback {
            final DJIError val$missionError;

            dji.sdk.mission.timeline.actions.HotpointAction.5(HotpointAction hotpointAction0, DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void stopListen() {
    }

    private void updateStartProgress() {
    }
}

