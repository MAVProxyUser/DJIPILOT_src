package dji.common.bus;

import java.util.Map;

public class UXSDKEventBus {
    static class LazyHolder {
        private static final EventBus INSTANCE;

        static {
        }

        static EventBus access$000() {
        }
    }

    public static final class UXSDKEvent {
        private final String categoryName;
        private final String eventName;
        private final Map extras;

        public UXSDKEvent(String s, String s1, Map map0) {
        }

        public String getCategoryName() {
        }

        public String getEventName() {
        }

        public Map getExtras() {
        }
    }

    public static EventBus getInstance() {
        return LazyHolder.access$000();
    }
}

