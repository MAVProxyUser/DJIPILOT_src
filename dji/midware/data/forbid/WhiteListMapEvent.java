package dji.midware.data.forbid;

import com.dji.mapkit.core.models.DJILatLng;

public class WhiteListMapEvent {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WhiteListEvents extends Enum {
        private static final WhiteListEvents[] $VALUES;
        public static final enum WhiteListEvents ADD_WHITE_LIST_LIMIT_MARKER;
        public static final enum WhiteListEvents CLEAR_LIMIT_MARKER;
        public static final enum WhiteListEvents HIDE_ALL_LIMIT_MARKER;
        public static final enum WhiteListEvents OTHER;
        public static final enum WhiteListEvents SHOW_ALL_LIMIT_MARKER;

        static {
        }

        private WhiteListEvents(String s, int v) {
        }

        public static WhiteListEvents valueOf(String s) {
        }

        public static WhiteListEvents[] values() {
        }
    }

    private DJILatLng mCoordinate;
    private WhiteListEvents mEvent;
    private double mRadius;

    public WhiteListMapEvent(WhiteListEvents whiteListMapEvent$WhiteListEvents0) {
    }

    public WhiteListMapEvent(WhiteListEvents whiteListMapEvent$WhiteListEvents0, DJILatLng dJILatLng0, double f) {
    }

    public DJILatLng getCoordinate() {
    }

    public WhiteListEvents getEvent() {
    }

    public double getRadius() {
    }
}

