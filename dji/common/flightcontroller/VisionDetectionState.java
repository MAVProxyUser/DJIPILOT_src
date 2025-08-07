package dji.common.flightcontroller;

public final class VisionDetectionState {
    public interface Callback {
        void onUpdate(VisionDetectionState arg1);
    }

    private final VisionSystemWarning SystemWarning;
    private final int avoidAlertLevel;
    private final ObstacleDetectionSector[] detectionSectors;
    private final boolean isDisabled;
    private final double obstacleDistanceInMeters;
    private final VisionSensorPosition position;
    private final boolean sensorBeingUsed;

    private VisionDetectionState(boolean z, double f, VisionSystemWarning visionSystemWarning0, ObstacleDetectionSector[] arr_obstacleDetectionSector, VisionSensorPosition visionSensorPosition0, boolean z1, int v) {
    }

    public static VisionDetectionState createInstance(boolean z, double f, VisionSystemWarning visionSystemWarning0, ObstacleDetectionSector[] arr_obstacleDetectionSector, VisionSensorPosition visionSensorPosition0, boolean z1, int v) {
        return new VisionDetectionState(z, f, visionSystemWarning0, arr_obstacleDetectionSector, visionSensorPosition0, z1, v);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getAvoidAlertLevel() {
    }

    public ObstacleDetectionSector[] getDetectionSectors() {
    }

    public double getObstacleDistanceInMeters() {
    }

    public VisionSensorPosition getPosition() {
    }

    public VisionSystemWarning getSystemWarning() {
    }

    @Override
    public int hashCode() {
        long v = Double.doubleToLongBits(this.obstacleDistanceInMeters);
        int v1 = (this.sensorBeingUsed * 0x1F + ((int)(v ^ v >>> 0x20))) * 0x1F;
        int v2 = 0;
        int v3 = this.SystemWarning == null ? 0 : this.SystemWarning.hashCode();
        int v4 = this.position == null ? 0 : this.position.hashCode();
        ObstacleDetectionSector[] arr_obstacleDetectionSector = this.detectionSectors;
        if(arr_obstacleDetectionSector != null) {
            v2 = arr_obstacleDetectionSector.hashCode();
        }
        return (((v1 + v3) * 0x1F + v4) * 0x1F + v2) * 0x1F + this.isDisabled;
    }

    public boolean isDisabled() {
    }

    public boolean isSensorBeingUsed() {
    }
}

