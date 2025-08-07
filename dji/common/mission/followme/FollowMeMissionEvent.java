package dji.common.mission.followme;

import dji.common.error.DJIError;

public class FollowMeMissionEvent {
    public static final class Builder {
        private FollowMeMissionState currentState;
        private float distanceToTarget;
        private DJIError error;
        private FollowMeMissionState previousState;

        static DJIError access$000(Builder followMeMissionEvent$Builder0) {
        }

        static FollowMeMissionState access$100(Builder followMeMissionEvent$Builder0) {
        }

        static FollowMeMissionState access$200(Builder followMeMissionEvent$Builder0) {
        }

        static float access$300(Builder followMeMissionEvent$Builder0) {
        }

        public FollowMeMissionEvent build() {
        }

        public Builder currentState(FollowMeMissionState followMeMissionState0) {
        }

        public Builder distanceToTarget(float f) {
            this.distanceToTarget = f;
            return this;
        }

        public Builder error(DJIError dJIError0) {
        }

        public Builder previousState(FollowMeMissionState followMeMissionState0) {
        }
    }

    private final FollowMeMissionState currentState;
    private final float distanceToTarget;
    private final DJIError error;
    private final FollowMeMissionState previousState;

    public FollowMeMissionEvent(Builder followMeMissionEvent$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public FollowMeMissionState getCurrentState() {
    }

    public float getDistanceToTarget() {
        return this.distanceToTarget;
    }

    public DJIError getError() {
    }

    public FollowMeMissionState getPreviousState() {
    }

    @Override
    public int hashCode() {
    }
}

