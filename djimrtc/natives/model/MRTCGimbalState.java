package djimrtc.natives.model;

public class MRTCGimbalState {
    public static final class Builder {
        private int mode;
        private int pitch;
        private int position;
        private int roll;
        private String serialNumber;
        private UtcTime utcTime;
        private int yaw;

        static String access$000(Builder mRTCGimbalState$Builder0) {
        }

        static int access$100(Builder mRTCGimbalState$Builder0) {
        }

        static int access$200(Builder mRTCGimbalState$Builder0) {
            return mRTCGimbalState$Builder0.position;
        }

        static int access$300(Builder mRTCGimbalState$Builder0) {
        }

        static int access$400(Builder mRTCGimbalState$Builder0) {
        }

        static int access$500(Builder mRTCGimbalState$Builder0) {
            return mRTCGimbalState$Builder0.roll;
        }

        static UtcTime access$600(Builder mRTCGimbalState$Builder0) {
            return mRTCGimbalState$Builder0.utcTime;
        }

        public MRTCGimbalState build() {
        }

        public Builder setMode(int v) {
        }

        public Builder setPitch(int v) {
        }

        public Builder setPosition(int v) {
            this.position = v;
            return this;
        }

        public Builder setRoll(int v) {
            this.roll = v;
            return this;
        }

        public Builder setSerialNumber(String s) {
        }

        public Builder setUtcTime(UtcTime utcTime0) {
        }

        public Builder setYaw(int v) {
        }
    }

    private final int mode;
    private final int pitch;
    private final int position;
    private final int roll;
    private final String serialNumber;
    private final UtcTime utcTime;
    private final int yaw;

    public MRTCGimbalState(Builder mRTCGimbalState$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getMode() {
    }

    public int getPitch() {
    }

    public int getPosition() {
    }

    public int getRoll() {
    }

    public String getSerialNumber() {
    }

    public UtcTime getUtcTime() {
        return this.utcTime;
    }

    public int getYaw() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

