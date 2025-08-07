package djimrtc.natives.model;

public class MRTCFlightWindState {
    public static final class Builder {
        private int direction;
        private float speed;
        private UtcTime utcTime;

        static float access$000(Builder mRTCFlightWindState$Builder0) {
        }

        static int access$100(Builder mRTCFlightWindState$Builder0) {
        }

        static UtcTime access$200(Builder mRTCFlightWindState$Builder0) {
        }

        public MRTCFlightWindState build() {
        }

        public Builder setDirection(int v) {
        }

        public Builder setSpeed(float f) {
        }

        public Builder setUtcTime(UtcTime utcTime0) {
            this.utcTime = utcTime0;
            return this;
        }
    }

    private final int direction;
    private final float speed;
    private final UtcTime utcTime;

    public MRTCFlightWindState(Builder mRTCFlightWindState$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getDirection() {
    }

    public float getSpeed() {
    }

    public UtcTime getUtcTime() {
        return this.utcTime;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

