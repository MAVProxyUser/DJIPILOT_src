package dji.common.mission.panorama;

import dji.common.mission.MissionState;

public class PanoramaMissionState extends MissionState {
    public static final PanoramaMissionState DISCONNECTED;
    public static final PanoramaMissionState EXECUTING;
    public static final PanoramaMissionState NOT_SUPPORTED;
    public static final PanoramaMissionState READY_TO_EXECUTE;
    public static final PanoramaMissionState READY_TO_SETUP;
    public static final PanoramaMissionState SETTING_UP;
    public static final PanoramaMissionState UNKNOWN;

    static {
    }

    public PanoramaMissionState(String s) {
        super(s);
    }
}

