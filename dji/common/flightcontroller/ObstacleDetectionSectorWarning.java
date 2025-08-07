package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ObstacleDetectionSectorWarning extends Enum {
    private static final ObstacleDetectionSectorWarning[] $VALUES;
    public static final enum ObstacleDetectionSectorWarning INVALID;
    public static final enum ObstacleDetectionSectorWarning LEVEL_1;
    public static final enum ObstacleDetectionSectorWarning LEVEL_2;
    public static final enum ObstacleDetectionSectorWarning LEVEL_3;
    public static final enum ObstacleDetectionSectorWarning LEVEL_4;
    public static final enum ObstacleDetectionSectorWarning LEVEL_5;
    public static final enum ObstacleDetectionSectorWarning LEVEL_6;
    public static final enum ObstacleDetectionSectorWarning UNKNOWN;
    private int value;

    static {
    }

    private ObstacleDetectionSectorWarning(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static ObstacleDetectionSectorWarning find(int v) {
        ObstacleDetectionSectorWarning obstacleDetectionSectorWarning0 = ObstacleDetectionSectorWarning.UNKNOWN;
        for(int v1 = 0; v1 < ObstacleDetectionSectorWarning.values().length; ++v1) {
            if(ObstacleDetectionSectorWarning.values()[v1]._equals(v)) {
                return ObstacleDetectionSectorWarning.values()[v1];
            }
        }
        return obstacleDetectionSectorWarning0;
    }

    public int value() {
        return this.value;
    }

    public static ObstacleDetectionSectorWarning valueOf(String s) {
    }

    public static ObstacleDetectionSectorWarning[] values() {
        return (ObstacleDetectionSectorWarning[])ObstacleDetectionSectorWarning.$VALUES.clone();
    }
}

