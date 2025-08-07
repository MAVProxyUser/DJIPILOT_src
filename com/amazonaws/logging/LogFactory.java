package com.amazonaws.logging;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

public class LogFactory {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Level extends Enum {
        private static final Level[] $VALUES;
        public static final enum Level ALL;
        public static final enum Level DEBUG;
        public static final enum Level ERROR;
        public static final enum Level INFO;
        public static final enum Level OFF;
        public static final enum Level TRACE;
        public static final enum Level WARN;
        private int value;

        static {
        }

        private Level(String s, int v, int v1) {
        }

        public int getValue() {
        }

        public static Level valueOf(String s) {
        }

        public static Level[] values() {
        }
    }

    private static final String APACHE_COMMONS_LOGGING_LOGFACTORY;
    private static final String TAG;
    private static Level globalLogLevel;
    private static Map logMap;

    static {
        LogFactory.TAG = LogFactory.class.getSimpleName();
        LogFactory.globalLogLevel = null;
        LogFactory.logMap = new HashMap();
    }

    private static boolean checkApacheCommonsLoggingExists() {
        try {
            Class.forName("org.apache.commons.logging.LogFactory");
            return true;
        }
        catch(ClassNotFoundException unused_ex) {
            return false;
        }
        catch(Exception exception0) {
        }
        Log.e(LogFactory.TAG, exception0.getMessage());
        return false;
    }

    public static Level getLevel() {
        return LogFactory.globalLogLevel;
    }

    public static com.amazonaws.logging.Log getLog(Class class0) {
    }

    public static com.amazonaws.logging.Log getLog(String s) {
    }

    private static String getTruncatedLogTag(String s) {
    }

    public static void setLevel(Level logFactory$Level0) {
    }
}

