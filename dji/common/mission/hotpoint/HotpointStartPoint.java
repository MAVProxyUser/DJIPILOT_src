package dji.common.mission.hotpoint;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HotpointStartPoint extends Enum {
    private static final HotpointStartPoint[] $VALUES;
    public static final enum HotpointStartPoint EAST;
    public static final enum HotpointStartPoint NEAREST;
    public static final enum HotpointStartPoint NORTH;
    public static final enum HotpointStartPoint SOUTH;
    public static final enum HotpointStartPoint WEST;
    private int value;

    static {
        HotpointStartPoint.NORTH = new HotpointStartPoint("NORTH", 0, 0);
        HotpointStartPoint.SOUTH = new HotpointStartPoint("SOUTH", 1, 1);
        HotpointStartPoint.WEST = new HotpointStartPoint("WEST", 2, 2);
        HotpointStartPoint.EAST = new HotpointStartPoint("EAST", 3, 3);
        HotpointStartPoint.NEAREST = new HotpointStartPoint("NEAREST", 4, 4);
        HotpointStartPoint.$VALUES = new HotpointStartPoint[]{HotpointStartPoint.NORTH, HotpointStartPoint.SOUTH, HotpointStartPoint.WEST, HotpointStartPoint.EAST, HotpointStartPoint.NEAREST};
    }

    private HotpointStartPoint(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static HotpointStartPoint find(int v) {
        HotpointStartPoint hotpointStartPoint0 = HotpointStartPoint.NORTH;
        for(int v1 = 0; v1 < HotpointStartPoint.values().length; ++v1) {
            if(HotpointStartPoint.values()[v1]._equals(v)) {
                return HotpointStartPoint.values()[v1];
            }
        }
        return hotpointStartPoint0;
    }

    public int value() {
    }

    public static HotpointStartPoint valueOf(String s) {
    }

    public static HotpointStartPoint[] values() {
    }
}

