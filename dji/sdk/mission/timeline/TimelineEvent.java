package dji.sdk.mission.timeline;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TimelineEvent extends Enum {
    private static final TimelineEvent[] $VALUES;
    public static final enum TimelineEvent FINISHED;
    public static final enum TimelineEvent PAUSED;
    public static final enum TimelineEvent PAUSE_ERROR;
    public static final enum TimelineEvent PROGRESSED;
    public static final enum TimelineEvent RESUMED;
    public static final enum TimelineEvent RESUME_ERROR;
    public static final enum TimelineEvent STARTED;
    public static final enum TimelineEvent START_ERROR;
    public static final enum TimelineEvent STOPPED;
    public static final enum TimelineEvent STOP_ERROR;
    public static final enum TimelineEvent UNKNOWN;
    private int event;

    static {
        TimelineEvent.STARTED = new TimelineEvent("STARTED", 0, 0);
        TimelineEvent.START_ERROR = new TimelineEvent("START_ERROR", 1, 1);
        TimelineEvent.PROGRESSED = new TimelineEvent("PROGRESSED", 2, 3);
        TimelineEvent.PAUSED = new TimelineEvent("PAUSED", 3, 6);
        TimelineEvent.PAUSE_ERROR = new TimelineEvent("PAUSE_ERROR", 4, 7);
        TimelineEvent.RESUMED = new TimelineEvent("RESUMED", 5, 8);
        TimelineEvent.RESUME_ERROR = new TimelineEvent("RESUME_ERROR", 6, 9);
        TimelineEvent.STOPPED = new TimelineEvent("STOPPED", 7, 10);
        TimelineEvent.STOP_ERROR = new TimelineEvent("STOP_ERROR", 8, 11);
        TimelineEvent.FINISHED = new TimelineEvent("FINISHED", 9, 12);
        TimelineEvent.UNKNOWN = new TimelineEvent("UNKNOWN", 10, 0xFF);
        TimelineEvent.$VALUES = new TimelineEvent[]{TimelineEvent.STARTED, TimelineEvent.START_ERROR, TimelineEvent.PROGRESSED, TimelineEvent.PAUSED, TimelineEvent.PAUSE_ERROR, TimelineEvent.RESUMED, TimelineEvent.RESUME_ERROR, TimelineEvent.STOPPED, TimelineEvent.STOP_ERROR, TimelineEvent.FINISHED, TimelineEvent.UNKNOWN};
    }

    private TimelineEvent(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static TimelineEvent find(int v) {
    }

    public static TimelineEvent valueOf(String s) {
    }

    public static TimelineEvent[] values() {
    }
}

