package djimrtc.natives.model;

public class MRTCFlightState {
    public static final class Builder {
        private int heading;
        private int pitch;
        private int relativeHeight;
        private int roll;
        private int speedX;
        private int speedY;
        private int speedZ;
        private UtcTime utcTime;
        private int yaw;

        static int access$000(Builder mRTCFlightState$Builder0) {
        }

        static int access$100(Builder mRTCFlightState$Builder0) {
            return mRTCFlightState$Builder0.speedY;
        }

        static int access$200(Builder mRTCFlightState$Builder0) {
        }

        static int access$300(Builder mRTCFlightState$Builder0) {
        }

        static int access$400(Builder mRTCFlightState$Builder0) {
        }

        static int access$500(Builder mRTCFlightState$Builder0) {
        }

        static int access$600(Builder mRTCFlightState$Builder0) {
        }

        static int access$700(Builder mRTCFlightState$Builder0) {
        }

        static UtcTime access$800(Builder mRTCFlightState$Builder0) {
        }

        public MRTCFlightState build() {
        }

        public Builder setHeading(int v) {
            this.heading = v;
            return this;
        }

        public Builder setPitch(int v) {
        }

        public Builder setRelativeHeight(int v) {
        }

        public Builder setRoll(int v) {
        }

        public Builder setSpeedX(int v) {
        }

        public Builder setSpeedY(int v) {
        }

        public Builder setSpeedZ(int v) {
            this.speedZ = v;
            return this;
        }

        public Builder setUtcTime(UtcTime utcTime0) {
        }

        public Builder setYaw(int v) {
            this.yaw = v;
            return this;
        }
    }

    private final int heading;
    private final int pitch;
    private final int relativeHeight;
    private final int roll;
    private final int speedX;
    private final int speedY;
    private final int speedZ;
    private final UtcTime utcTime;
    private final int yaw;

    public MRTCFlightState(Builder mRTCFlightState$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getHeading() {
    }

    public int getPitch() {
    }

    public int getRelativeHeight() {
    }

    public int getRoll() {
    }

    public int getSpeedX() {
    }

    public int getSpeedY() {
    }

    public int getSpeedZ() {
    }

    public UtcTime getUtcTime() {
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

