package dji.keysdk;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class BaseStationKey extends DJIKey {
    @interface BaseStationParamKey {
    }

    public static final String BASE_STATION_BATTERY_STATE;
    public static final String BASE_STATION_REFERENCING_LOCATION;
    public static final String BASE_STATION_STATE;
    public static final String CHANGE_PASSWORD;
    public static final String HAS_DEVICE_ADMIN_LOGGED_IN;
    public static final String LOG_IN_AS_DEVICE_ADMIN;
    public static final String LOG_OUT;
    public static final String NAME;
    public static final String RESET_BASE_STATION_REFERENCING_LOCATION;

    private BaseStationKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static BaseStationKey create(String s) {
    }

    private static BaseStationKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
        return new BaseStationKey(dJISDKCacheKey0);
    }
}

