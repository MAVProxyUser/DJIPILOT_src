package dji.internal.flighthub;

import dji.midware.util.DjiSharedPreferencesManager;
import dji.sdk.sdkmanager.DJISDKManager;

public final class FlightHubConfig {
    static class SingletonHolder {
        private static FlightHubConfig jwR;

        static {
            SingletonHolder.jwR = new FlightHubConfig(null);
        }

        static FlightHubConfig cZu() {
        }
    }

    public static final String APP_ID;
    public static final String APP_KEY;
    public static final String URL_PATH;
    public static final String cTf;
    public static final String jwO;
    public static final String jwP;
    public static final String jwQ;

    static {
    }

    private FlightHubConfig() {
    }

    FlightHubConfig(dji.internal.flighthub.FlightHubConfig.1 flightHubConfig$10) {
    }

    public boolean cZt() {
    }

    public static FlightHubConfig getInstance() {
    }

    public void reset() {
        DjiSharedPreferencesManager.Wwwwwwww(DJISDKManager.getInstance().getContext(), "fhtoken", "default_value");
        DjiSharedPreferencesManager.Wwwwwwww(DJISDKManager.getInstance().getContext(), "fhkey", "default_value");
    }

    class dji.internal.flighthub.FlightHubConfig.1 {
    }

}

