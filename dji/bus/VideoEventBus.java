package dji.bus;

import dji.common.bus.EventBus;

public class VideoEventBus {
    static class LazyHolder {
        private static final EventBus INSTANCE;

        static {
        }

        static EventBus access$000() {
        }
    }

    public static final class VideoFeedPhysicalSourceChangeEvent {
        private final Object iTs;
        private final int iTt;

        public VideoFeedPhysicalSourceChangeEvent(Object object0, int v) {
            this.iTs = object0;
            this.iTt = v;
        }

        public Object cNI() {
        }

        public int cNJ() {
        }
    }

    private static final int iTr;

    public static EventBus getInstance() {
    }
}

