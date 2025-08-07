package dji.sdksharedlib.listener;

public interface DJISDKCacheInteractionCallback {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EventType extends Enum {
        private static final EventType[] $VALUES;
        public static final enum EventType ACTION;
        public static final enum EventType GET;
        public static final enum EventType SET;
        public static final enum EventType START_LISTENING;
        public final String eventName;

        static {
        }

        private EventType(String s, int v, String s1) {
        }

        public static EventType valueOf(String s) {
        }

        public static EventType[] values() {
        }
    }

    public static final String ACTION_EVENT_NAME;
    public static final String GETTER_EVENT_NAME;
    public static final String SETTER_EVENT_NAME;
    public static final String START_EVENT_NAME;

    void onEvent(String arg1, int arg2, String arg3, int arg4, String arg5, boolean arg6, EventType arg7, Object arg8);
}

