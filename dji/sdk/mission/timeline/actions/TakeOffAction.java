package dji.sdk.mission.timeline.actions;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.sdk.flightcontroller.FlightController;
import dji.sdk.mission.timeline.utils.RetryExecutor.BaseRetryCommand;
import dji.sdk.products.Aircraft;
import dji.sdk.sdkmanager.DJISDKManager;

public class TakeOffAction extends MissionAction {
    class StartTakeOffCmd extends BaseRetryCommand {
        StartTakeOffCmd(TakeOffAction takeOffAction0) {
        }

        @Override  // dji.sdk.mission.timeline.utils.RetryExecutor$BaseRetryCommand
        public void onExecute(CompletionCallback commonCallbacks$CompletionCallback0) {

            class dji.sdk.mission.timeline.actions.TakeOffAction.StartTakeOffCmd.1 implements CompletionCallback {
                final CompletionCallback val$callback;

                dji.sdk.mission.timeline.actions.TakeOffAction.StartTakeOffCmd.1(StartTakeOffCmd takeOffAction$StartTakeOffCmd0, CompletionCallback commonCallbacks$CompletionCallback0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                    if(this.val$callback != null) {
                        if(TakeOffAction.access$000(TakeOffAction.this).getState().isFlying()) {
                            this.val$callback.onResult(null);
                            return;
                        }
                        this.val$callback.onResult(dJIError0);
                    }
                }
            }

        }
    }

    private final long TAKE_OFF_TIME_OUT;
    private FlightController flightController;
    private long startTime;

    static FlightController access$000(TakeOffAction takeOffAction0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public DJIError checkValidity() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public boolean isPausable() {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void run() {

        class dji.sdk.mission.timeline.actions.TakeOffAction.1 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.TakeOffAction.1(TakeOffAction takeOffAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void startListen() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void stop() {

        class dji.sdk.mission.timeline.actions.TakeOffAction.2 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.TakeOffAction.2(TakeOffAction takeOffAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void stopListen() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void willRun() {
        Aircraft aircraft0 = (Aircraft)DJISDKManager.getInstance().getProduct();
        if(aircraft0 != null) {
            this.flightController = aircraft0.getFlightController();
        }
    }
}

