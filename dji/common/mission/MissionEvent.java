package dji.common.mission;

public class MissionEvent {
    public static final MissionEvent CAMERA_MODE_CHANGE;
    public static final MissionEvent CONNECTED;
    public static final MissionEvent DISCONNECTED;
    public static final MissionEvent DOWNLOAD_DONE;
    public static final MissionEvent DOWNLOAD_FAILED;
    public static final MissionEvent ENTER_NAVIGATION_MODE;
    public static final MissionEvent ENTER_POI_MODE;
    public static final MissionEvent EXECUTION_FAILED;
    public static final MissionEvent EXECUTION_FINISHED;
    public static final MissionEvent EXECUTION_INTERRUPTED;
    public static final MissionEvent EXECUTION_PAUSED;
    public static final MissionEvent EXECUTION_PAUSE_FAILED;
    public static final MissionEvent EXECUTION_PROGRESS_UPDATE;
    public static final MissionEvent EXECUTION_RESUMED;
    public static final MissionEvent EXECUTION_RESUME_FAILED;
    public static final MissionEvent EXECUTION_STARTED;
    public static final MissionEvent EXECUTION_START_FAILED;
    public static final MissionEvent EXECUTION_STOPPED;
    public static final MissionEvent EXECUTION_STOP_FAILED;
    public static final MissionEvent EXIT_NAVIGATION_MODE;
    public static final MissionEvent EXIT_POI_MODE;
    public static final MissionEvent INITIALIZED;
    public static final MissionEvent MEASURING_TARGET_STARTED;
    public static final MissionEvent RC_MODE_CHANGED;
    public static final MissionEvent RECOGNIZING_TARGET_FAILED;
    public static final MissionEvent RECOGNIZING_TARGET_STARTED;
    public static final MissionEvent SETUP_DONE;
    public static final MissionEvent SETUP_FAILED;
    public static final MissionEvent UNKNOWN;
    public static final MissionEvent WAITING_FOR_CONFIRMATION;
    private final String name;

    static {
        MissionEvent.INITIALIZED = new MissionEvent("INITIALIZED");
        MissionEvent.ENTER_NAVIGATION_MODE = new MissionEvent("ENTER_NAVIGATION_MODE");
        MissionEvent.EXIT_NAVIGATION_MODE = new MissionEvent("EXIT_NAVIGATION_MODE");
        MissionEvent.RC_MODE_CHANGED = new MissionEvent("RC_MODE_CHANGED");
        MissionEvent.DISCONNECTED = new MissionEvent("DISCONNECTED");
        MissionEvent.CONNECTED = new MissionEvent("CONNECTED");
        MissionEvent.EXECUTION_STARTED = new MissionEvent("EXECUTION_STARTED");
        MissionEvent.EXECUTION_START_FAILED = new MissionEvent("EXECUTION_START_FAILED");
        MissionEvent.EXECUTION_PAUSED = new MissionEvent("EXECUTION_PAUSED");
        MissionEvent.EXECUTION_PAUSE_FAILED = new MissionEvent("EXECUTION_PAUSE_FAILED");
        MissionEvent.EXECUTION_STOPPED = new MissionEvent("EXECUTION_STOPPED");
        MissionEvent.EXECUTION_STOP_FAILED = new MissionEvent("EXECUTION_STOP_FAILED");
        MissionEvent.EXECUTION_RESUMED = new MissionEvent("EXECUTION_RESUMED");
        MissionEvent.EXECUTION_RESUME_FAILED = new MissionEvent("EXECUTION_RESUME_FAILED");
        MissionEvent.EXECUTION_PROGRESS_UPDATE = new MissionEvent("EXECUTION_PROGRESS_UPDATE");
        MissionEvent.EXECUTION_INTERRUPTED = new MissionEvent("EXECUTION_INTERRUPTED");
        MissionEvent.EXECUTION_FINISHED = new MissionEvent("EXECUTION_FINISHED");
        MissionEvent.EXECUTION_FAILED = new MissionEvent("EXECUTION_FAILED");
        MissionEvent.DOWNLOAD_FAILED = new MissionEvent("DOWNLOAD_FAILED");
        MissionEvent.DOWNLOAD_DONE = new MissionEvent("DOWNLOAD_DONE");
        MissionEvent.ENTER_POI_MODE = new MissionEvent("ENTER_POI_MODE");
        MissionEvent.EXIT_POI_MODE = new MissionEvent("EXIT_POI_MODE");
        MissionEvent.RECOGNIZING_TARGET_STARTED = new MissionEvent("RECOGNIZING_TARGET_STARTED");
        MissionEvent.RECOGNIZING_TARGET_FAILED = new MissionEvent("RECOGNIZING_TARGET_FAILED");
        MissionEvent.WAITING_FOR_CONFIRMATION = new MissionEvent("WAITING_FOR_CONFIRMATION");
        MissionEvent.MEASURING_TARGET_STARTED = new MissionEvent("MEASURING_TARGET_STARTED");
        MissionEvent.SETUP_FAILED = new MissionEvent("SETUP_FAILED");
        MissionEvent.UNKNOWN = new MissionEvent("UNKNOWN");
        MissionEvent.SETUP_DONE = new MissionEvent("SETUP_DONE");
        MissionEvent.CAMERA_MODE_CHANGE = new MissionEvent("CAMERA_MODE_CHANGE");
    }

    public MissionEvent(String s) {
    }

    @Override
    public boolean equals(Object object0) {
        if(super.equals(object0)) {
            return true;
        }
        if((object0 instanceof MissionEvent)) {
            String s = ((MissionEvent)object0).getName();
            return this.name.equals(s);
        }
        return false;
    }

    public String getName() {
    }

    @Override
    public int hashCode() {
    }
}

