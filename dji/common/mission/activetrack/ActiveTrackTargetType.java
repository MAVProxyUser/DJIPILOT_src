package dji.common.mission.activetrack;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActiveTrackTargetType extends Enum {
    private static final ActiveTrackTargetType[] $VALUES;
    public static final enum ActiveTrackTargetType BIKE;
    public static final enum ActiveTrackTargetType BOAT;
    public static final enum ActiveTrackTargetType CAR;
    public static final enum ActiveTrackTargetType HOT_POINT;
    public static final enum ActiveTrackTargetType HUMAN;
    public static final enum ActiveTrackTargetType UNKNOWN;
    public static final enum ActiveTrackTargetType VAN;

    static {
        ActiveTrackTargetType.HUMAN = new ActiveTrackTargetType("HUMAN", 0);
        ActiveTrackTargetType.CAR = new ActiveTrackTargetType("CAR", 1);
        ActiveTrackTargetType.VAN = new ActiveTrackTargetType("VAN", 2);
        ActiveTrackTargetType.BIKE = new ActiveTrackTargetType("BIKE", 3);
        ActiveTrackTargetType.BOAT = new ActiveTrackTargetType("BOAT", 4);
        ActiveTrackTargetType.HOT_POINT = new ActiveTrackTargetType("HOT_POINT", 5);
        ActiveTrackTargetType.UNKNOWN = new ActiveTrackTargetType("UNKNOWN", 6);
        ActiveTrackTargetType.$VALUES = new ActiveTrackTargetType[]{ActiveTrackTargetType.HUMAN, ActiveTrackTargetType.CAR, ActiveTrackTargetType.VAN, ActiveTrackTargetType.BIKE, ActiveTrackTargetType.BOAT, ActiveTrackTargetType.HOT_POINT, ActiveTrackTargetType.UNKNOWN};
    }

    private ActiveTrackTargetType(String s, int v) {
    }

    public static ActiveTrackTargetType valueOf(String s) {
    }

    public static ActiveTrackTargetType[] values() {
    }
}

