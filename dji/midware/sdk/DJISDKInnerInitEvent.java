package dji.midware.sdk;

public class DJISDKInnerInitEvent {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class InitType extends Enum {
        public static final enum InitType ASSET_LOADED;
        public static final enum InitType DATABASE_LOADED;
        public static final enum InitType STARTED;
        private static final InitType[] lgY;

        static {
        }

        private InitType(String s, int v) {
        }

        public static InitType valueOf(String s) {
        }

        public static InitType[] values() {
        }
    }

    private long currentTime;
    private InitType lgX;

    public DJISDKInnerInitEvent(InitType dJISDKInnerInitEvent$InitType0) {
    }

    public InitType dGh() {
    }

    public long getCurrentTime() {
    }

    @Override
    public String toString() {
    }
}

