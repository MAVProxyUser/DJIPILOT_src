package dji.common.mission.intelligenthotpoint;

import android.graphics.RectF;
import dji.common.error.DJIError;
import dji.common.flightcontroller.flightassistant.IntelligentHotpointMissionMode;
import dji.common.model.LocationCoordinate2D;

public class IntelligentHotpointMissionEvent {
    public static final class Builder {
        private float angularVelocity;
        private float currentAltitude;
        private float currentRadius;
        private IntelligentHotpointMissionState currentState;
        private DJIError error;
        private LocationCoordinate2D hotpoint;
        private float maxAngularVelocity;
        private IntelligentHotpointMissionMode missionMode;
        private IntelligentHotpointMissionState previousState;
        private float targetAltitude;
        private float targetRadius;
        private RectF targetRectF;

        static IntelligentHotpointMissionState access$000(Builder intelligentHotpointMissionEvent$Builder0) {
        }

        static IntelligentHotpointMissionState access$100(Builder intelligentHotpointMissionEvent$Builder0) {
        }

        static IntelligentHotpointMissionMode access$1000(Builder intelligentHotpointMissionEvent$Builder0) {
        }

        static DJIError access$1100(Builder intelligentHotpointMissionEvent$Builder0) {
        }

        static float access$200(Builder intelligentHotpointMissionEvent$Builder0) {
        }

        static float access$300(Builder intelligentHotpointMissionEvent$Builder0) {
        }

        static float access$400(Builder intelligentHotpointMissionEvent$Builder0) {
            return intelligentHotpointMissionEvent$Builder0.currentAltitude;
        }

        static float access$500(Builder intelligentHotpointMissionEvent$Builder0) {
            return intelligentHotpointMissionEvent$Builder0.targetAltitude;
        }

        static float access$600(Builder intelligentHotpointMissionEvent$Builder0) {
        }

        static float access$700(Builder intelligentHotpointMissionEvent$Builder0) {
        }

        static LocationCoordinate2D access$800(Builder intelligentHotpointMissionEvent$Builder0) {
        }

        static RectF access$900(Builder intelligentHotpointMissionEvent$Builder0) {
        }

        public Builder altitude(float f) {
        }

        public Builder angularVelocity(float f) {
        }

        public IntelligentHotpointMissionEvent build() {
        }

        public Builder currentState(IntelligentHotpointMissionState intelligentHotpointMissionState0) {
        }

        public Builder error(DJIError dJIError0) {
        }

        public Builder hotpoint(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder maxAngularVelocity(float f) {
        }

        public Builder missionMode(IntelligentHotpointMissionMode intelligentHotpointMissionMode0) {
        }

        public Builder previousState(IntelligentHotpointMissionState intelligentHotpointMissionState0) {
        }

        public Builder radius(float f) {
            this.currentRadius = f;
            return this;
        }

        public Builder targetAltitude(float f) {
        }

        public Builder targetRadius(float f) {
        }

        public Builder targetRectF(RectF rectF0) {
        }
    }

    private final float angularVelocity;
    private final float currentAltitude;
    private final float currentRadius;
    private final IntelligentHotpointMissionState currentState;
    private final DJIError error;
    private final LocationCoordinate2D hotpoint;
    private final float maxAngularVelocity;
    private final IntelligentHotpointMissionMode missionMode;
    private final IntelligentHotpointMissionState previousState;
    private final float targetAltitude;
    private final float targetRadius;
    private final RectF targetRectF;

    public IntelligentHotpointMissionEvent(Builder intelligentHotpointMissionEvent$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getAltitude() {
    }

    public float getAngularVelocity() {
    }

    public IntelligentHotpointMissionState getCurrentState() {
    }

    public DJIError getError() {
    }

    public LocationCoordinate2D getHotpoint() {
    }

    public float getMaxAngularVelocity() {
    }

    public IntelligentHotpointMissionMode getMissionMode() {
        return this.missionMode;
    }

    public IntelligentHotpointMissionState getPreviousState() {
    }

    public float getRadius() {
    }

    public float getTargetAltitude() {
    }

    public float getTargetRadius() {
    }

    public RectF getTargetRectF() {
    }

    @Override
    public int hashCode() {
    }
}

