package dji.sdksharedlib.keycatalog;

public class BaseStationKeys extends DJISDKCacheKeys {
    public static final String BASE_STATION_BATTERY_STATE;
    public static final String BASE_STATION_REFERENCING_LOCATION;
    public static final String BASE_STATION_STATE;
    public static final String CHANGE_PASSWORD;
    public static final String COMPONENT_KEY;
    public static final String HAS_DEVICE_ADMIN_LOGGED_IN;
    public static final String LOG_IN_AS_DEVICE_ADMIN;
    public static final String LOG_OUT;
    public static final String NAME;
    public static final String RESET_BASE_STATION_REFERENCING_LOCATION;

    public BaseStationKeys(String s) {
        super(s);
    }

    @Override  // dji.sdksharedlib.keycatalog.DJISDKCacheKeys
    protected String dXt() {
        return "BaseStation";
    }
}

