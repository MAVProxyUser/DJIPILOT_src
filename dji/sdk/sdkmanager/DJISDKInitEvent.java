package dji.sdk.sdkmanager;

import dji.midware.sdk.DJISDKInnerInitEvent;

public class DJISDKInitEvent {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class InitializationState extends Enum {
        private static final InitializationState[] $VALUES;
        public static final enum InitializationState ASSETS_LOADED;
        public static final enum InitializationState DATABASE_LOADED;
        public static final enum InitializationState START_TO_INITIALIZE;

        static {
            InitializationState.START_TO_INITIALIZE = new InitializationState("START_TO_INITIALIZE", 0);
            InitializationState.ASSETS_LOADED = new InitializationState("ASSETS_LOADED", 1);
            InitializationState.DATABASE_LOADED = new InitializationState("DATABASE_LOADED", 2);
            InitializationState.$VALUES = new InitializationState[]{InitializationState.START_TO_INITIALIZE, InitializationState.ASSETS_LOADED, InitializationState.DATABASE_LOADED};
        }

        private InitializationState(String s, int v) {
        }

        public static InitializationState valueOf(String s) {
        }

        public static InitializationState[] values() {
        }
    }

    private long currentTime;
    private InitializationState initializationState;

    private DJISDKInitEvent(InitializationState dJISDKInitEvent$InitializationState0, long v) {
    }

    public long getCurrentTime() {
    }

    public static DJISDKInitEvent getEvent(DJISDKInnerInitEvent dJISDKInnerInitEvent0) {
    }

    public InitializationState getInitializationState() {
        return this.initializationState;
    }

    @Override
    public String toString() {
        return "DJISDKInitEvent{initializationState=" + this.initializationState + ", currentTime=" + this.currentTime + '}';
    }

    class dji.sdk.sdkmanager.DJISDKInitEvent.1 {
        static final int[] $SwitchMap$dji$midware$sdk$DJISDKInnerInitEvent$InitType;

        static {
        }
    }

}

