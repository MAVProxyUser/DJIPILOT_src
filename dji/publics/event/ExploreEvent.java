package dji.publics.event;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ExploreEvent extends Enum {
    public static final enum ExploreEvent GOTO_DEVICE;
    public static final enum ExploreEvent GOTO_EXPLORE;
    public static final enum ExploreEvent GOTO_LIBRARY;
    public static final enum ExploreEvent USER_LOGIN;
    public static final enum ExploreEvent USER_LOGOUT;
    public static final enum ExploreEvent USER_MSG;
    private static final ExploreEvent[] lBd;

    static {
    }

    private ExploreEvent(String s, int v) {
    }

    public static ExploreEvent valueOf(String s) {
    }

    public static ExploreEvent[] values() {
    }
}

