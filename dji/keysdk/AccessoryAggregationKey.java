package dji.keysdk;

import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class AccessoryAggregationKey extends DJIKey {
    @interface AccessoryAggregationParamKey {
    }

    @interface BeaconParamKey {
    }

    @interface RTKDongleParamKey {
    }

    @interface SpeakerParamKey {
    }

    @interface SpotlightParamKey {
    }

    public static final String BEACON_ENABLED;
    public static final String PLAY;
    public static final String PLAY_MODE;
    public static final String REMAINING_SPACE;
    public static final String SPEAKER_STATE;
    public static final String SPEAKER_VOLUME;
    public static final String SPOTLIGHT_BRIGHTNESS;
    public static final String SPOTLIGHT_ENABLED;
    public static final String SPOTLIGHT_TEMPERATURE;
    public static final String STOP;
    public static final String TOTAL_SPACE;

    private AccessoryAggregationKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static AccessoryAggregationKey create(String s) {
    }

    public static AccessoryAggregationKey create(String s, int v) {
    }

    public static AccessoryAggregationKey createBeaconKey(String s) {
        return AccessoryAggregationKey.createBeaconKey(s, 0);
    }

    private static AccessoryAggregationKey createBeaconKey(String s, int v) {
        return AccessoryAggregationKey.createWithCacheKey(KeyHelper.getBeaconKey(0, v, s));
    }

    public static AccessoryAggregationKey createRTKDongleKey(String s) {
    }

    private static AccessoryAggregationKey createRTKDongleKey(String s, int v) {
    }

    public static AccessoryAggregationKey createSpeakerKey(String s) {
    }

    private static AccessoryAggregationKey createSpeakerKey(String s, int v) {
    }

    public static AccessoryAggregationKey createSpotlightKey(String s) {
    }

    private static AccessoryAggregationKey createSpotlightKey(String s, int v) {
    }

    private static AccessoryAggregationKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
    }
}

