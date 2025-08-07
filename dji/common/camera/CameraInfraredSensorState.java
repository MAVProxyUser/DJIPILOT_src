package dji.common.camera;

public class CameraInfraredSensorState {
    public static final class Builder {
        private boolean isInfraredSensorBurningProtectionEnabled;
        private boolean isInfraredThermalCameraShutterEnabled;

        public static Builder aCameraInfraredSensorState() {
        }

        public CameraInfraredSensorState build() {
        }

        public Builder isInfraredSensorEnabled(boolean z) {
        }

        public Builder isInfraredSensorProtectionEnabled(boolean z) {
        }
    }

    private boolean isInfraredSensorBurningProtectionEnabled;
    private boolean isInfraredThermalCameraShutterEnabled;

    static boolean access$002(CameraInfraredSensorState cameraInfraredSensorState0, boolean z) {
    }

    static boolean access$102(CameraInfraredSensorState cameraInfraredSensorState0, boolean z) {
        cameraInfraredSensorState0.isInfraredSensorBurningProtectionEnabled = z;
        return z;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public boolean isInfraredSensorBurningProtectionEnabled() {
    }

    public boolean isInfraredThermalCameraShutterEnabled() {
    }
}

