package dji.common.mission.followme;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FollowMeHeading extends Enum {
    private static final FollowMeHeading[] $VALUES;
    public static final enum FollowMeHeading CONTROLLED_BY_REMOTE_CONTROLLER;
    public static final enum FollowMeHeading TOWARD_FOLLOW_POSITION;
    private int value;

    static {
    }

    private FollowMeHeading(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    private boolean _equals(int v) {
    }

    public static FollowMeHeading find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static FollowMeHeading valueOf(String s) {
    }

    public static FollowMeHeading[] values() {
    }
}

