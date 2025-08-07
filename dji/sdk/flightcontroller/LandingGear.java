package dji.sdk.flightcontroller;

import dji.common.flightcontroller.LandingGearMode;
import dji.common.flightcontroller.LandingGearState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.util.Util;
import dji.sdksharedlib.DJISDKCache;

public class LandingGear {
    private boolean automaticMovementEnabled;
    protected LandingGearMode mode;
    protected LandingGearState state;

    public void deploy(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().performAction(FlightControllerBase.Al("DeployLandingGear"), Util.getDefaultActionCallback(commonCallbacks$CompletionCallback0), new Object[0]);
    }

    public void enterTransportMode(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void exitTransportMode(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void getAutomaticMovementEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getHideGearEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public LandingGearMode getMode() {
        return this.mode;
    }

    public LandingGearState getState() {
    }

    public void retract(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().performAction(FlightControllerBase.Al("RetractLandingGear"), Util.getDefaultActionCallback(commonCallbacks$CompletionCallback0), new Object[0]);
    }

    public void setAutomaticMovementEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(FlightControllerBase.Al("LandingGearAutomaticMovementEnabled"), Boolean.valueOf(z), Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    public void setHideGearEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    void setMode(LandingGearMode landingGearMode0) {
    }

    void setState(LandingGearState landingGearState0) {
        this.state = landingGearState0;
    }
}

