package dji.keysdk;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class RadarKey extends DJIKey {
    @interface RadarParamKey {
    }

    public static final String CONNECTION;
    public static final String RADAR_HORIZONTAL_OBSTACLE_AVOIDANCE_ENABLED;
    public static final String RADAR_OBSTACLE_AVOIDANCE_STATE;
    public static final String RADAR_UPWARDS_OBSTACLE_AVOIDANCE_ENABLED;

    RadarKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static RadarKey create(String s) {
        return RadarKey.create(s, 0);
    }

    public static RadarKey create(String s, int v) {
    }

    private static RadarKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
    }
}

