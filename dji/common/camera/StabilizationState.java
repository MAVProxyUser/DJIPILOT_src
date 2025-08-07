package dji.common.camera;

public class StabilizationState {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StabilizationPauseReason extends Enum {
        private static final StabilizationPauseReason[] $VALUES;
        public static final enum StabilizationPauseReason CAMERA_CHANGING;
        public static final enum StabilizationPauseReason DRONE_MOVING;
        public static final enum StabilizationPauseReason GIMBAL_MOVING;
        public static final enum StabilizationPauseReason NORMAL;
        public static final enum StabilizationPauseReason OTHER;
        public static final enum StabilizationPauseReason STABLE_FAIL;
        public static final enum StabilizationPauseReason TAP_GO;
        public static final enum StabilizationPauseReason TRACKING;
        public static final enum StabilizationPauseReason UNCHARACTERISTIC;
        private final int data;

        static {
        }

        private StabilizationPauseReason(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static StabilizationPauseReason find(int v) {
        }

        public int value() {
        }

        public static StabilizationPauseReason valueOf(String s) {
            return (StabilizationPauseReason)Enum.valueOf(StabilizationPauseReason.class, s);
        }

        public static StabilizationPauseReason[] values() {
        }
    }

    private boolean isActive;
    private boolean isPaused;
    private StabilizationPauseReason pauseReason;

    public StabilizationState(boolean z, boolean z1, StabilizationPauseReason stabilizationState$StabilizationPauseReason0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public StabilizationPauseReason getPauseReason() {
        return this.pauseReason;
    }

    @Override
    public int hashCode() {
    }

    public boolean isActive() {
    }

    public boolean isPaused() {
    }
}

