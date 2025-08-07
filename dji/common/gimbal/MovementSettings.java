package dji.common.gimbal;

public class MovementSettings {
    public interface Callback {
        void onUpdate(MovementSettings arg1);
    }

    int pitchControllerSmoothingFactor;
    int pitchControllerSpeedCoefficient;
    int pitchSmoothTrackAcceleration;
    int pitchSmoothTrackDeadband;
    boolean pitchSmoothTrackEnable;
    int pitchSmoothTrackSpeed;
    MovementSettingsProfile profile;
    int yawControllerSmoothingFactor;
    int yawControllerSpeedCoefficient;
    int yawSmoothTrackAcceleration;
    int yawSmoothTrackDeadband;
    boolean yawSmoothTrackEnable;
    int yawSmoothTrackSpeed;

    public MovementSettings(MovementSettingsProfile movementSettingsProfile0, boolean z, boolean z1, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8, int v9) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getPitchControllerSmoothingFactor() {
    }

    public int getPitchControllerSpeedCoefficient() {
    }

    public int getPitchSmoothTrackAcceleration() {
    }

    public int getPitchSmoothTrackDeadband() {
        return this.pitchSmoothTrackDeadband;
    }

    public int getPitchSmoothTrackSpeed() {
    }

    public MovementSettingsProfile getProfile() {
    }

    public int getYawControllerSmoothingFactor() {
    }

    public int getYawControllerSpeedCoefficient() {
    }

    public int getYawSmoothTrackAcceleration() {
    }

    public int getYawSmoothTrackDeadband() {
    }

    public int getYawSmoothTrackSpeed() {
        return this.yawSmoothTrackSpeed;
    }

    @Override
    public int hashCode() {
    }

    public boolean isPitchSmoothTrackEnabled() {
    }

    public boolean isYawSmoothTrackEnabled() {
    }
}

