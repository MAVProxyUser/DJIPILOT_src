package dji.sdk.mission.timeline.actions.internal;

import dji.common.error.DJIError;
import dji.common.error.DJISDKError;
import dji.common.flightcontroller.FlightControllerState;
import dji.common.flightcontroller.FlightMode;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.sdk.flightcontroller.FlightController;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.timeline.actions.MissionAction;
import dji.sdk.products.Aircraft;
import dji.sdk.sdkmanager.DJISDKManager;
import java.util.concurrent.atomic.AtomicBoolean;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public abstract class LandOrGoHomeActionBase extends MissionAction {
    private boolean autoConfirmLandingEnabled;
    private AtomicBoolean checkonce;
    protected FlightController flightController;
    private AtomicBoolean isActionStarted;
    private FlightMode previousFlightMode;

    static void access$000(LandOrGoHomeActionBase landOrGoHomeActionBase0, DJIError dJIError0) {
    }

    static void access$100(LandOrGoHomeActionBase landOrGoHomeActionBase0, DJIError dJIError0) {
    }

    static void access$200(LandOrGoHomeActionBase landOrGoHomeActionBase0, DJIError dJIError0) {
        landOrGoHomeActionBase0.stopRun(dJIError0);
    }

    static AtomicBoolean access$300(LandOrGoHomeActionBase landOrGoHomeActionBase0) {
        return landOrGoHomeActionBase0.isActionStarted;
    }

    static void access$400(LandOrGoHomeActionBase landOrGoHomeActionBase0, DJIError dJIError0) {
        landOrGoHomeActionBase0.retryCommand(dJIError0);
    }

    static void access$500(LandOrGoHomeActionBase landOrGoHomeActionBase0, DJIError dJIError0) {
    }

    static AtomicBoolean access$600(LandOrGoHomeActionBase landOrGoHomeActionBase0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public DJIError checkValidity() {
    }

    private void confirmLanding() {

        class dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase.5 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase.5() {
                LandOrGoHomeActionBase.this = landOrGoHomeActionBase0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    protected boolean getAutoConfirmLandingEnabled() {
    }

    private void initOrRestoreFlagVariables() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public boolean isPausable() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
        FlightController flightController0 = this.flightController;
        if(flightController0 != null) {
            this.onReceivedState(flightController0.getState());
        }
    }

    protected abstract void onReceivedState(FlightControllerState arg1);

    protected void onReceivedStateToCompare(FlightControllerState flightControllerState0, FlightMode flightMode0) {

        class dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase.4 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase.4(LandOrGoHomeActionBase landOrGoHomeActionBase0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    protected abstract void onStartAction(CompletionCallback arg1);

    protected abstract void onStopAction(CompletionCallback arg1);

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void pause() {
        if(this.flightController != null) {
            this.onStopAction(new CompletionCallback() {
                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            });
            return;
        }
        MissionControl.getInstance().onPauseWithError(this, DJISDKError.DEVICE_NOT_FOUND);
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    public void resetStateBeforeStartRun() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void resume() {
        if(this.flightController != null) {
            this.onStartAction(new CompletionCallback() {
                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            });
            return;
        }
        MissionControl.getInstance().onResumeWithError(this, DJISDKError.DEVICE_NOT_FOUND);
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void run() {
        Aircraft aircraft0 = (Aircraft)DJISDKManager.getInstance().getProduct();
        if(aircraft0 != null) {
            this.flightController = aircraft0.getFlightController();
            if(this.flightController != null) {
                this.startRun();
                return;
            }
            MissionControl.getInstance().onStartWithError(this, DJISDKError.DEVICE_NOT_FOUND);
            return;
        }
        MissionControl.getInstance().onStartWithError(this, DJISDKError.DEVICE_NOT_FOUND);
    }

    protected void setAutoConfirmLandingEnabled(boolean z) {
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    public void startListen() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void stop() {
        if(this.flightController != null) {
            this.onStopAction(new CompletionCallback() {
                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            });
            return;
        }
        this.stopRun(null);
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    public void stopListen() {
    }
}

