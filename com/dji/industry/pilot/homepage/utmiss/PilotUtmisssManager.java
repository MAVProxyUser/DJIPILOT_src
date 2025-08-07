package com.dji.industry.pilot.homepage.utmiss;

import dji.log.DJILog;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdk.utmiss.UTMISSManager;

public class PilotUtmisssManager {
    static class Holder {
        private static final PilotUtmisssManager eMr;

        static {
        }

        static PilotUtmisssManager aUB() {
            return Holder.eMr;
        }
    }

    public static final String TAG;
    private static final String eMn;
    private static final String eMo;
    private static final String eMp;
    private boolean eMq;

    static {
    }

    private PilotUtmisssManager() {
    }

    PilotUtmisssManager(com.dji.industry.pilot.homepage.utmiss.PilotUtmisssManager.1 pilotUtmisssManager$10) {
    }

    public static PilotUtmisssManager getInstance() {
    }

    private static void iZ(String s) {
    }

    public static void lambda$yJj5TXl4csEMMi9AEUBMWcztJL0(String s) {
    }

    public void start() {
    }

    public void stop() {
        if(this.eMq) {
            this.eMq = false;
            DJILog.logWriteD("PilotUtmisssManager", "Stop UTMISS service", "PilotUtmisssManager");
            UTMISSManager.getInstance().stopToUpload();
            UTMISSManager.getInstance().setUTMISSFlightOrderIDCallback(null);
            DJISDKManager.getInstance().getMRTCLiveStreamManager().setFlightOrderId(null);
        }
    }

    class com.dji.industry.pilot.homepage.utmiss.PilotUtmisssManager.1 {
    }

}

