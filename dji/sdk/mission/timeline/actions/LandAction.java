package dji.sdk.mission.timeline.actions;

import dji.common.flightcontroller.FlightControllerState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase;

public class LandAction extends LandOrGoHomeActionBase {
    @Override  // dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase
    public boolean getAutoConfirmLandingEnabled() {
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase
    public void onReceivedState(FlightControllerState flightControllerState0) {
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase
    public void onStartAction(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.flightController.startLanding(commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase
    public void onStopAction(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase
    public void setAutoConfirmLandingEnabled(boolean z) {
        super.setAutoConfirmLandingEnabled(z);
    }
}

