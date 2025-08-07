package dji.sdksharedlib.hardware.abstractions.diagnostics;

import dji.common.logics.warningstatuslogic.WarningStatusItem;
import dji.common.logics.warningstatuslogic.WarningStatusLogic;
import dji.common.logics.warningstatuslogic.basicsublogics.AirlinkWarningStatusLogic.RadioLinkWarningStatusItem;
import dji.common.logics.warningstatuslogic.basicsublogics.BatteryWarningStatusLogic.BatteryWarningStatusItem;
import dji.common.logics.warningstatuslogic.basicsublogics.FlightControllerWarningStatusLogic.CompassWarningStatusItem;
import dji.common.logics.warningstatuslogic.basicsublogics.FlightControllerWarningStatusLogic.IMUWarningStatusItem;
import dji.common.logics.warningstatuslogic.basicsublogics.GimbalWarningStatusLogic.GimbalWarningStatusItem;
import dji.common.logics.warningstatuslogic.basicsublogics.VisionWarningStatusLogic.VisionWarningStatusItem;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIDiagnosticsAbstraction extends DJISDKCacheHWAbstraction {
    private static final String TAG;

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        DJIEventBusUtil.register(this);
        WarningStatusLogic.getInstance().setup();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(WarningStatusItem warningStatusItem0) {
    }

    public void onEvent3BackgroundThread(RadioLinkWarningStatusItem airlinkWarningStatusLogic$RadioLinkWarningStatusItem0) {
    }

    public void onEvent3BackgroundThread(BatteryWarningStatusItem batteryWarningStatusLogic$BatteryWarningStatusItem0) {
    }

    public void onEvent3BackgroundThread(CompassWarningStatusItem flightControllerWarningStatusLogic$CompassWarningStatusItem0) {
    }

    public void onEvent3BackgroundThread(IMUWarningStatusItem flightControllerWarningStatusLogic$IMUWarningStatusItem0) {
    }

    public void onEvent3BackgroundThread(GimbalWarningStatusItem gimbalWarningStatusLogic$GimbalWarningStatusItem0) {
    }

    public void onEvent3BackgroundThread(VisionWarningStatusItem visionWarningStatusLogic$VisionWarningStatusItem0) {
    }
}

