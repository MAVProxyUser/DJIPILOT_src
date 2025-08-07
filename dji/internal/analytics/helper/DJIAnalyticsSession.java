package dji.internal.analytics.helper;

import dji.internal.DJIAnalyticsSharedPrefs;

public class DJIAnalyticsSession {
    private static final String CONNECTED_SESSION_ID;
    private static final String DISCONNECTED_TIME;
    private static final String INSTALL_ID;
    private static final String IS_CONNECTED_SESSION;
    private static final String REGISTERED_SESSION_ID;

    // String Decryptor: 1 succeeded, 0 failed
    public static String getConnectedSessionId() {
    }

    public static String getInstallId() {
    }

    public static long getLastDisconnectedTime() {
    }

    public static String getRegisteredSessionId() {
    }

    public static void init() {
    }

    public static boolean isConnectedSession() {
    }

    public static void setConnectedSessionId(String s) {
        DJIAnalyticsSharedPrefs.Cc("connected_session_id", s);
    }

    public static void setDisconnectedTime() {
    }

    public static void setInstallId(String s) {
    }

    public static void setIsConnectedSession(boolean z) {
    }

    public static void setRegisteredSessionId(String s) {
    }
}

