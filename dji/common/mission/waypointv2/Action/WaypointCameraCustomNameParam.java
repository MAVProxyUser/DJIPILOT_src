package dji.common.mission.waypointv2.Action;

public class WaypointCameraCustomNameParam {
    public static final class Builder {
        private String customName;
        private CameraCustomNameType type;

        public WaypointCameraCustomNameParam build() {
            return new WaypointCameraCustomNameParam(this);
        }

        public Builder customName(String s) {
        }

        public Builder type(CameraCustomNameType actionTypes$CameraCustomNameType0) {
        }
    }

    private String customName;
    private CameraCustomNameType type;

    public WaypointCameraCustomNameParam(Builder waypointCameraCustomNameParam$Builder0) {
        this.type = waypointCameraCustomNameParam$Builder0.type;
        this.customName = waypointCameraCustomNameParam$Builder0.customName;
    }

    public String getCustomName() {
        return this.customName;
    }

    public CameraCustomNameType getType() {
    }
}

