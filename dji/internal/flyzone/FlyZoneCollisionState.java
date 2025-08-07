package dji.internal.flyzone;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlyZoneCollisionState extends Enum {
    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneCollisionState arg1);
    }

    public static final enum FlyZoneCollisionState CLEAR;
    public static final enum FlyZoneCollisionState COLLISION_WITH_AUTHORIZED_ZONE;
    public static final enum FlyZoneCollisionState COLLISION_WITH_AUTHORIZED_ZONE_HAS_LICENSE;
    public static final enum FlyZoneCollisionState COLLISION_WITH_CUSTOM_UNLOCK_ZONE;
    public static final enum FlyZoneCollisionState COLLISION_WITH_HEIGHT_LIMIT_ZONE;
    public static final enum FlyZoneCollisionState COLLISION_WITH_RESTRICTED_ZONE;
    public static final enum FlyZoneCollisionState COLLISION_WITH_RESTRICTED_ZONE_WHEN_GO_HOME;
    public static final enum FlyZoneCollisionState UNKNOWN;
    private int data;
    private static final FlyZoneCollisionState[] jxF;

    static {
        FlyZoneCollisionState.CLEAR = new FlyZoneCollisionState("CLEAR", 0, 0);
        FlyZoneCollisionState.COLLISION_WITH_CUSTOM_UNLOCK_ZONE = new FlyZoneCollisionState("COLLISION_WITH_CUSTOM_UNLOCK_ZONE", 1, 1);
        FlyZoneCollisionState.COLLISION_WITH_RESTRICTED_ZONE = new FlyZoneCollisionState("COLLISION_WITH_RESTRICTED_ZONE", 2, 2);
        FlyZoneCollisionState.COLLISION_WITH_RESTRICTED_ZONE_WHEN_GO_HOME = new FlyZoneCollisionState("COLLISION_WITH_RESTRICTED_ZONE_WHEN_GO_HOME", 3, 3);
        FlyZoneCollisionState.COLLISION_WITH_AUTHORIZED_ZONE_HAS_LICENSE = new FlyZoneCollisionState("COLLISION_WITH_AUTHORIZED_ZONE_HAS_LICENSE", 4, 4);
        FlyZoneCollisionState.COLLISION_WITH_AUTHORIZED_ZONE = new FlyZoneCollisionState("COLLISION_WITH_AUTHORIZED_ZONE", 5, 5);
        FlyZoneCollisionState.COLLISION_WITH_HEIGHT_LIMIT_ZONE = new FlyZoneCollisionState("COLLISION_WITH_HEIGHT_LIMIT_ZONE", 6, 6);
        FlyZoneCollisionState.UNKNOWN = new FlyZoneCollisionState("UNKNOWN", 7, 0xFF);
        FlyZoneCollisionState.jxF = new FlyZoneCollisionState[]{FlyZoneCollisionState.CLEAR, FlyZoneCollisionState.COLLISION_WITH_CUSTOM_UNLOCK_ZONE, FlyZoneCollisionState.COLLISION_WITH_RESTRICTED_ZONE, FlyZoneCollisionState.COLLISION_WITH_RESTRICTED_ZONE_WHEN_GO_HOME, FlyZoneCollisionState.COLLISION_WITH_AUTHORIZED_ZONE_HAS_LICENSE, FlyZoneCollisionState.COLLISION_WITH_AUTHORIZED_ZONE, FlyZoneCollisionState.COLLISION_WITH_HEIGHT_LIMIT_ZONE, FlyZoneCollisionState.UNKNOWN};
    }

    private FlyZoneCollisionState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static FlyZoneCollisionState find(int v) {
        FlyZoneCollisionState flyZoneCollisionState0 = FlyZoneCollisionState.UNKNOWN;
        for(int v1 = 0; v1 < FlyZoneCollisionState.values().length; ++v1) {
            if(FlyZoneCollisionState.values()[v1]._equals(v)) {
                return FlyZoneCollisionState.values()[v1];
            }
        }
        return flyZoneCollisionState0;
    }

    public int value() {
        return this.data;
    }

    public static FlyZoneCollisionState valueOf(String s) {
    }

    public static FlyZoneCollisionState[] values() {
        return (FlyZoneCollisionState[])FlyZoneCollisionState.jxF.clone();
    }
}

