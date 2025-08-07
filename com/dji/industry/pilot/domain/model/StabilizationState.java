package com.dji.industry.pilot.domain.model;

public class StabilizationState {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StabilizationPauseReason extends Enum {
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
        private static final StabilizationPauseReason[] dpc;

        static {
        }

        private StabilizationPauseReason(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        private boolean _equals(int v) {
        }

        public static StabilizationPauseReason find(int v) {
            StabilizationPauseReason stabilizationState$StabilizationPauseReason0 = StabilizationPauseReason.OTHER;
            StabilizationPauseReason[] arr_stabilizationState$StabilizationPauseReason = StabilizationPauseReason.values();
            for(int v1 = 0; v1 < arr_stabilizationState$StabilizationPauseReason.length; ++v1) {
                StabilizationPauseReason stabilizationState$StabilizationPauseReason1 = arr_stabilizationState$StabilizationPauseReason[v1];
                if(stabilizationState$StabilizationPauseReason1._equals(v)) {
                    return stabilizationState$StabilizationPauseReason1;
                }
            }
            return stabilizationState$StabilizationPauseReason0;
        }

        public int value() {
            return this.data;
        }

        public static StabilizationPauseReason valueOf(String s) {
        }

        public static StabilizationPauseReason[] values() {
        }
    }

    private StabilizationPauseReason dpb;
    private boolean isActive;
    private boolean isPaused;

    public StabilizationState(boolean z, boolean z1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StabilizationPauseReason stabilizationState$StabilizationPauseReason0) {
    }

    public StabilizationPauseReason aqW() {
    }

    public void dh(boolean z) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = (this.isPaused() * 0x1F + this.isActive()) * 0x1F;
        return this.aqW() == null ? v : v + this.aqW().hashCode();
    }

    public boolean isActive() {
    }

    public boolean isPaused() {
    }

    public void setActive(boolean z) {
        this.isActive = z;
    }

    @Override
    public String toString() {
    }
}

