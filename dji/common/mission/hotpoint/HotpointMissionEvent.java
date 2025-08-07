package dji.common.mission.hotpoint;

import dji.common.error.DJIError;

public class HotpointMissionEvent {
    public static final class Builder {
        private HotpointMissionState currentState;
        private DJIError error;
        private float maxAngularVelocity;
        private HotpointMissionState previousState;
        private float radius;

        static DJIError access$000(Builder hotpointMissionEvent$Builder0) {
        }

        static HotpointMissionState access$100(Builder hotpointMissionEvent$Builder0) {
        }

        static HotpointMissionState access$200(Builder hotpointMissionEvent$Builder0) {
        }

        static float access$300(Builder hotpointMissionEvent$Builder0) {
        }

        static float access$400(Builder hotpointMissionEvent$Builder0) {
        }

        public HotpointMissionEvent build() {
        }

        public Builder currentState(HotpointMissionState hotpointMissionState0) {
            this.currentState = hotpointMissionState0;
            return this;
        }

        public Builder error(DJIError dJIError0) {
        }

        public Builder maxAngularVelocity(float f) {
        }

        public Builder previousState(HotpointMissionState hotpointMissionState0) {
        }

        public Builder radius(float f) {
        }
    }

    private final HotpointMissionState currentState;
    private final DJIError error;
    private final float maxAngularVelocity;
    private final HotpointMissionState previousState;
    private final float radius;

    public HotpointMissionEvent(Builder hotpointMissionEvent$Builder0) {
        this.error = Builder.access$000(hotpointMissionEvent$Builder0);
        this.previousState = Builder.access$100(hotpointMissionEvent$Builder0);
        this.currentState = Builder.access$200(hotpointMissionEvent$Builder0);
        this.radius = Builder.access$300(hotpointMissionEvent$Builder0);
        this.maxAngularVelocity = Builder.access$400(hotpointMissionEvent$Builder0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HotpointMissionEvent)) {
            return false;
        }
        if(Float.compare(((HotpointMissionEvent)object0).getRadius(), this.getRadius()) != 0) {
            return false;
        }
        if(Float.compare(((HotpointMissionEvent)object0).getMaxAngularVelocity(), this.getMaxAngularVelocity()) != 0) {
            return false;
        }
        if(this.getPreviousState() != null) {
            if(!this.getPreviousState().equals(((HotpointMissionEvent)object0).getPreviousState())) {
                return false;
            }
        }
        else if(((HotpointMissionEvent)object0).getPreviousState() != null) {
            return false;
        }
        if(this.getCurrentState() != null) {
            if(!this.getCurrentState().equals(((HotpointMissionEvent)object0).getCurrentState())) {
                return false;
            }
        }
        else if(((HotpointMissionEvent)object0).getCurrentState() != null) {
            return false;
        }
        return this.getError() != null ? this.getError().equals(((HotpointMissionEvent)object0).getError()) : ((HotpointMissionEvent)object0).getError() == null;
    }

    public HotpointMissionState getCurrentState() {
    }

    public DJIError getError() {
        return this.error;
    }

    public float getMaxAngularVelocity() {
    }

    public HotpointMissionState getPreviousState() {
    }

    public float getRadius() {
        return this.radius;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getPreviousState() == null ? 0 : this.getPreviousState().hashCode();
        int v2 = this.getCurrentState() == null ? 0 : this.getCurrentState().hashCode();
        int v3 = this.getRadius() == 0.0f ? 0 : Float.floatToIntBits(this.getRadius());
        int v4 = this.getMaxAngularVelocity() == 0.0f ? 0 : Float.floatToIntBits(this.getMaxAngularVelocity());
        if(this.getError() != null) {
            v = this.getError().hashCode();
        }
        return (((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v;
    }
}

