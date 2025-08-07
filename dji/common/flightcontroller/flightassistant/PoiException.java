package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PoiException extends Enum {
    private static final PoiException[] $VALUES;
    public static final enum PoiException APP_LOST;
    public static final enum PoiException CTRL_MODE_INVALID;
    public static final enum PoiException HEIGHT_LIMIT;
    public static final enum PoiException HEIGHT_TOO_LOW;
    public static final enum PoiException NONE;
    public static final enum PoiException OBSTACLE_EST;
    public static final enum PoiException OBSTACLE_PRO;
    public static final enum PoiException PER_CONF_SYSTEM_ERR;
    public static final enum PoiException PER_CONF_TARGET_TOO_SMALL;
    public static final enum PoiException PER_CONF_TRACKING_LOST;
    public static final enum PoiException PER_CONF_VISION_ERR;
    public static final enum PoiException PER_CONG_NO_ENOUGH_FEATURE;
    public static final enum PoiException PER_ESTI_IMAGE_SZ_CHANGE;
    public static final enum PoiException PER_ESTI_OUT_OF_RANGE;
    public static final enum PoiException PER_ESTI_RE_PROJ_ERR;
    public static final enum PoiException PER_ESTI_TRACKING_LOST;
    public static final enum PoiException PER_ESTI_VISION_ERR;
    public static final enum PoiException PRO_ESTIMATE_RES_INVALID;
    public static final enum PoiException PRO_ESTIMATE_TIMEOUT;
    public static final enum PoiException PRO_HOT_POINT_INVALID;
    public static final enum PoiException PRO_PATH_FOLLOWER_ERR;
    public static final enum PoiException PRO_PATH_GENERATE_ERR;
    public static final enum PoiException PRO_PERC_CONN_TIMEOUT;
    public static final enum PoiException PRO_WATCH_FAILED;
    public static final enum PoiException RADIUS_LIMIT;
    public static final enum PoiException RC_LOST;
    public static final enum PoiException STA_GPS_ERR;
    public static final enum PoiException STA_NAVIGATION_ERR;
    public static final enum PoiException TARGET_TOO_FAR;
    public static final enum PoiException UNKNOWN;
    public static final enum PoiException USER_BUTTON_STOP;
    private final int data;

    static {
    }

    private PoiException(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static PoiException find(int v) {
        PoiException poiException0 = PoiException.UNKNOWN;
        PoiException[] arr_poiException = PoiException.values();
        for(int v1 = 0; v1 < arr_poiException.length; ++v1) {
            PoiException poiException1 = arr_poiException[v1];
            if(poiException1._equals(v)) {
                return poiException1;
            }
        }
        return poiException0;
    }

    public int value() {
    }

    public static PoiException valueOf(String s) {
    }

    public static PoiException[] values() {
        return (PoiException[])PoiException.$VALUES.clone();
    }
}

