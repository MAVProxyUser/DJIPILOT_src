package dji.common.flightcontroller.flightassistant;

public class PerceptionInformation {
    public static final class Builder {
        private int dataPackageIndex;
        private int downDistance;
        private int[] everyAngleDistance;
        private int horizontalObstaclesCount;
        private int upDistance;

        public PerceptionInformation build() {
        }

        public Builder dataPackageIndex(int v) {
            this.dataPackageIndex = v;
            return this;
        }

        public Builder downDistance(int v) {
        }

        public Builder everyAngleDistance(int[] arr_v) {
        }

        public Builder horizontalDistanceCount(int v) {
        }

        public Builder upDistance(int v) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIFlightAssistantObstacleSensingDirection extends Enum {
        private static final DJIFlightAssistantObstacleSensingDirection[] $VALUES;
        public static final enum DJIFlightAssistantObstacleSensingDirection Downward;
        public static final enum DJIFlightAssistantObstacleSensingDirection Horizontal;
        public static final enum DJIFlightAssistantObstacleSensingDirection Upward;
        private int data;

        static {
        }

        private DJIFlightAssistantObstacleSensingDirection(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean equals(int v) {
        }

        private int value() {
        }

        public static DJIFlightAssistantObstacleSensingDirection valueOf(String s) {
            return (DJIFlightAssistantObstacleSensingDirection)Enum.valueOf(DJIFlightAssistantObstacleSensingDirection.class, s);
        }

        public static DJIFlightAssistantObstacleSensingDirection[] values() {
        }
    }

    private int dataPackageIndex;
    private int downwardObstacleDistance;
    private int[] everyAngleDistance;
    private int horizontalObstaclesCount;
    private int upwardObstacleDistance;

    private PerceptionInformation(Builder perceptionInformation$Builder0) {
        this.everyAngleDistance = perceptionInformation$Builder0.everyAngleDistance;
        this.upwardObstacleDistance = perceptionInformation$Builder0.upDistance;
        this.downwardObstacleDistance = perceptionInformation$Builder0.downDistance;
        this.dataPackageIndex = perceptionInformation$Builder0.dataPackageIndex;
        this.horizontalObstaclesCount = perceptionInformation$Builder0.horizontalObstaclesCount;
    }

    PerceptionInformation(Builder perceptionInformation$Builder0, dji.common.flightcontroller.flightassistant.PerceptionInformation.1 perceptionInformation$10) {
    }

    public float getAngleInterval() {
    }

    public int getDataPackageIndex() {
    }

    public int[] getDistances() {
    }

    public int getDownwardObstacleDistance() {
    }

    public int getUpwardObstacleDistance() {
    }

    @Override
    public String toString() {
    }

    class dji.common.flightcontroller.flightassistant.PerceptionInformation.1 {
    }

}

