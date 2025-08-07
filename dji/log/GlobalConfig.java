package dji.log;

import android.util.Log;

public class GlobalConfig {
    public static final String BRIDGE_HOST_IP;
    public static final boolean DEBUG;
    public static final boolean FLYSAFE;
    public static final boolean IVT_RUNNING;
    public static final boolean LOG_DEBUGGABLE;
    public static final boolean MOCK;
    public static final String TAG;
    public static final boolean VIDEO_LOG_DEBUGGABLE;
    public static final String VIDEO_TAG;

    static {
        GlobalConfig.LOG_DEBUGGABLE = Log.isLoggable("KDSIJD", 3);
        GlobalConfig.VIDEO_LOG_DEBUGGABLE = Log.isLoggable("GOLKDSIJD", 3);
    }
}

