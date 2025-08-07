package dji.common.mission.intelligenthotpoint;

import android.graphics.RectF;
import dji.common.error.DJIError;
import dji.common.flightcontroller.flightassistant.IntelligentHotpointMissionMode;
import dji.common.flightcontroller.flightassistant.PointOfInterestExecutingState;
import dji.common.model.LocationCoordinate2D;
import dji.midware.data.model.P3.DataEyeGetPushPOIExecutionParams;
import dji.midware.data.model.P3.DataEyeGetPushPOITargetInformation;

public class IntelligentHotpointExecutionData {
    private float currentAltitude;
    private float currentRadius;
    private DJIError error;
    private LocationCoordinate2D hotpoint;
    private boolean isInitializing;
    private float maxVelocity;
    private IntelligentHotpointMissionMode missionMode;
    private RectF rectF;
    private PointOfInterestExecutingState state;
    private float targetAltitude;
    private float targetRadius;
    private float velocity;

    @Override
    public boolean equals(Object object0) {
    }

    public float getAltitude() {
    }

    public float getAngularVelocity() {
    }

    public DJIError getError() {
    }

    public LocationCoordinate2D getHotpoint() {
        return this.hotpoint;
    }

    public float getMaxAngularVelocity() {
    }

    public IntelligentHotpointMissionMode getMissionMode() {
    }

    public float getRadius() {
    }

    public float getTargetAltitude() {
    }

    public float getTargetRadius() {
        return this.targetRadius;
    }

    public RectF getTargetRectF() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isInitializing() {
        return this.isInitializing;
    }

    private boolean isObjectEqual(IntelligentHotpointExecutionData intelligentHotpointExecutionData0) {
    }

    public void setRectF(DataEyeGetPushPOITargetInformation dataEyeGetPushPOITargetInformation0) {
    }

    public void updateMissionData(DataEyeGetPushPOIExecutionParams dataEyeGetPushPOIExecutionParams0, DJIError dJIError0) {
    }
}

