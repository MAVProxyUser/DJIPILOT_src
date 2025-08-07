package dji.common.mission.hotpoint;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HotpointHeading extends Enum {
    private static final HotpointHeading[] $VALUES;
    public static final enum HotpointHeading ALONG_CIRCLE_LOOKING_BACKWARDS;
    public static final enum HotpointHeading ALONG_CIRCLE_LOOKING_FORWARDS;
    public static final enum HotpointHeading AWAY_FROM_HOT_POINT;
    public static final enum HotpointHeading CONTROLLED_BY_REMOTE_CONTROLLER;
    public static final enum HotpointHeading TOWARDS_HOT_POINT;
    public static final enum HotpointHeading USING_INITIAL_HEADING;
    private int value;

    static {
    }

    private HotpointHeading(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static HotpointHeading find(int v) {
    }

    public int value() {
    }

    public static HotpointHeading valueOf(String s) {
        return (HotpointHeading)Enum.valueOf(HotpointHeading.class, s);
    }

    public static HotpointHeading[] values() {
    }
}

