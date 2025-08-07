package dji.midware.data.forbid;

public class FlyForbidProtocol {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIWarningAreaState extends Enum {
        private static final DJIWarningAreaState[] $VALUES;
        public static final enum DJIWarningAreaState InnerLimit;
        public static final enum DJIWarningAreaState NearLimit;
        public static final enum DJIWarningAreaState None;
        private int data;

        static {
        }

        private DJIWarningAreaState(String s, int v, int v1) {
        }

        public int value() {
        }

        public static DJIWarningAreaState valueOf(String s) {
        }

        public static DJIWarningAreaState[] values() {
            return (DJIWarningAreaState[])DJIWarningAreaState.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LevelType extends Enum {
        private static final LevelType[] $VALUES;
        public static final enum LevelType CAN_NOT_UNLIMIT;
        public static final enum LevelType CAN_UNLIMIT;
        public static final enum LevelType STRONG_WARNING;
        public static final enum LevelType WARNING;
        private int data;
        private int mSubType;
        private static volatile LevelType[] sValues;

        static {
        }

        private LevelType(String s, int v, int v1) {
        }

        private LevelType(String s, int v, int v1, int v2) {
        }

        public int getSubType() {
        }

        public static LevelType ofValue(int v) {
        }

        public int value() {
            return this.data;
        }

        public static LevelType valueOf(String s) {
        }

        public static LevelType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ShowLimitCircleSUEvent extends Enum {
        private static final ShowLimitCircleSUEvent[] $VALUES;
        public static final enum ShowLimitCircleSUEvent TURE;

        static {
        }

        private ShowLimitCircleSUEvent(String s, int v) {
        }

        public static ShowLimitCircleSUEvent valueOf(String s) {
        }

        public static ShowLimitCircleSUEvent[] values() {
        }
    }

    public static final int AIRPORT_WARNING_MAXHEIGHT;
    public static final long CHECK_DATA_UPDATE_INTERVAL;
    public static final double COORD_ENLARGE_FACTOR;
    public static final int COUNTRY_CODE_CHINA;
    public static final double DATABASE_UPDATE_DIST;
    public static final String FORMAT_KEY_VERSION;
    public static final double GO_SEARCH_RADIUS_CONNECTED;
    public static final String KEY_SHOW_LIMIT_CIRCLE_WHEN_SPECIAL_UNLOCK;
    public static final String PLATFORM_NAME_FOR_JNI;
    public static final String PREFIX_KEY_VERSION;
    public static final int RADIUS_AREA_UPLOAD_TO_FLYC;
    public static final int SDK_DEBUG_VALID_ZONE_RADIUS;
    public static final int SDK_VALID_ZONE_RADIUS;
    public static double SEARCH_RADIUS;
    public static final double STRONG_WARNING_CHECK_RADIUS;
    public static final int SUPPORT_UNLOCK_FLYC_PROTOCOL_VERSION;
    public static final long UNLIMIT_AREA_EXPIRED_TIME;
    public static final double UNLOCK_RADIUS;
    public static final double UPDATE_CACHE_DIST;
    public static final double UPDATE_TFR_DIST;

    static {
    }
}

