package dji.sdk.mission.timeline.actions;

import dji.common.flightcontroller.FlightControllerState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase;

public class GoHomeAction extends LandOrGoHomeActionBase {
    @Override  // dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase
    public boolean getAutoConfirmLandingEnabled() {
        return super.getAutoConfirmLandingEnabled();
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase
    public void onReceivedState(FlightControllerState flightControllerState0) {
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase
    public void onStartAction(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.flightController.startGoHome(commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase
    public void onStopAction(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.flightController.cancelGoHome(commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.LandOrGoHomeActionBase
    public void setAutoConfirmLandingEnabled(boolean z) {
        super.setAutoConfirmLandingEnabled(z);
    }
}

