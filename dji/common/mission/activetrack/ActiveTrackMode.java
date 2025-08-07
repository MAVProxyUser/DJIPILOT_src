package dji.common.mission.activetrack;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActiveTrackMode extends Enum {
    private static final ActiveTrackMode[] $VALUES;
    public static final enum ActiveTrackMode PROFILE;
    public static final enum ActiveTrackMode QUICK_SHOT;
    public static final enum ActiveTrackMode SPOTLIGHT;
    public static final enum ActiveTrackMode SPOTLIGHT_HEAT_POINT;
    public static final enum ActiveTrackMode SPOTLIGHT_PRO;
    public static final enum ActiveTrackMode TRACE;
    public static final enum ActiveTrackMode UNKNOWN;

    static {
        ActiveTrackMode.TRACE = new ActiveTrackMode("TRACE", 0);
        ActiveTrackMode.PROFILE = new ActiveTrackMode("PROFILE", 1);
        ActiveTrackMode.SPOTLIGHT = new ActiveTrackMode("SPOTLIGHT", 2);
        ActiveTrackMode.SPOTLIGHT_PRO = new ActiveTrackMode("SPOTLIGHT_PRO", 3);
        ActiveTrackMode.QUICK_SHOT = new ActiveTrackMode("QUICK_SHOT", 4);
        ActiveTrackMode.SPOTLIGHT_HEAT_POINT = new ActiveTrackMode("SPOTLIGHT_HEAT_POINT", 5);
        ActiveTrackMode.UNKNOWN = new ActiveTrackMode("UNKNOWN", 6);
        ActiveTrackMode.$VALUES = new ActiveTrackMode[]{ActiveTrackMode.TRACE, ActiveTrackMode.PROFILE, ActiveTrackMode.SPOTLIGHT, ActiveTrackMode.SPOTLIGHT_PRO, ActiveTrackMode.QUICK_SHOT, ActiveTrackMode.SPOTLIGHT_HEAT_POINT, ActiveTrackMode.UNKNOWN};
    }

    private ActiveTrackMode(String s, int v) {
        super(s, v);
    }

    public static ActiveTrackMode valueOf(String s) {
    }

    public static ActiveTrackMode[] values() {
    }
}

