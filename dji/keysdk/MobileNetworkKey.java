package dji.keysdk;

import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class MobileNetworkKey extends DJIKey {
    @interface MobileNetworkLinkParamKey {
    }

    @interface MobileNetworkParamKey {
    }

    public static final String AIRCRAFT_NETWORK_STATE;
    public static final String BASE_STATION_NETWORK_STATE;
    public static final int BETWEEN_BASE_STATION_AND_AIRCRAFT_COMPONENT;
    public static final int BETWEEN_REMOTER_CONTROLLER_AND_AIRCRAFT_COMPONENT;
    public static final String DISABLE_IMAGE_TRANSMISSION;
    public static final String IMAGE_TRANSMISSION_QUALITY;
    public static final String IMAGE_TRANSMISSION_SOURCE;
    public static final String IS_MOBILE_NETWORK_USING;
    public static final String LTE_LINK_ENABLED;
    public static final String LTE_LINK_STATE;
    public static final String LTE_TOKEN_MESSAGE;
    public static final String PRESET_IMAGE_TRANSMISSION_SOURCE;
    public static final String REMOTE_CONTROLLER_NETWORK_STATE;
    public static final String SWITCH_LINK_TYPE;

    public MobileNetworkKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static MobileNetworkKey create(String s) {
    }

    public static MobileNetworkKey create(String s, int v) {
        return MobileNetworkKey.createWithCacheKey(KeyHelper.get("MobileNetwork", v, s));
    }

    public static MobileNetworkKey createLinkKey(String s) {
    }

    public static MobileNetworkKey createLinkKey(String s, int v) {
    }

    private static MobileNetworkKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
    }
}

