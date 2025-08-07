package com.mapbox.mapboxsdk.log;

import android.util.Log;

public final class Logger {
    public @interface LogLevel {
    }

    public static final int DEBUG;
    private static final LoggerDefinition DEFAULT;
    public static final int ERROR;
    public static final int INFO;
    public static final int NONE;
    public static final int VERBOSE;
    public static final int WARN;
    private static int logLevel;
    private static volatile LoggerDefinition logger;

    static {
        Logger.DEFAULT = new LoggerDefinition() {
            @Override  // com.mapbox.mapboxsdk.log.LoggerDefinition
            public void d(String s, String s1) {
                Log.d(s, s1);
            }

            @Override  // com.mapbox.mapboxsdk.log.LoggerDefinition
            public void d(String s, String s1, Throwable throwable0) {
            }

            @Override  // com.mapbox.mapboxsdk.log.LoggerDefinition
            public void e(String s, String s1) {
                Log.e(s, s1);
            }

            @Override  // com.mapbox.mapboxsdk.log.LoggerDefinition
            public void e(String s, String s1, Throwable throwable0) {
            }

            @Override  // com.mapbox.mapboxsdk.log.LoggerDefinition
            public void i(String s, String s1) {
            }

            @Override  // com.mapbox.mapboxsdk.log.LoggerDefinition
            public void i(String s, String s1, Throwable throwable0) {
            }

            @Override  // com.mapbox.mapboxsdk.log.LoggerDefinition
            public void v(String s, String s1) {
            }

            @Override  // com.mapbox.mapboxsdk.log.LoggerDefinition
            public void v(String s, String s1, Throwable throwable0) {
                Log.v(s, s1, throwable0);
            }

            @Override  // com.mapbox.mapboxsdk.log.LoggerDefinition
            public void w(String s, String s1) {
                Log.w(s, s1);
            }

            @Override  // com.mapbox.mapboxsdk.log.LoggerDefinition
            public void w(String s, String s1, Throwable throwable0) {
            }
        };
        Logger.logger = Logger.DEFAULT;
    }

    public static void d(String s, String s1) {
    }

    public static void d(String s, String s1, Throwable throwable0) {
        if(Logger.logLevel <= 3) {
            Logger.logger.d(s, s1, throwable0);
        }
    }

    public static void e(String s, String s1) {
        if(Logger.logLevel <= 6) {
            Logger.logger.e(s, s1);
        }
    }

    public static void e(String s, String s1, Throwable throwable0) {
    }

    public static void i(String s, String s1) {
    }

    public static void i(String s, String s1, Throwable throwable0) {
        if(Logger.logLevel <= 4) {
            Logger.logger.i(s, s1, throwable0);
        }
    }

    public static void log(int v, String s, String s1) {
    }

    public static void setLoggerDefinition(LoggerDefinition loggerDefinition0) {
    }

    public static void setVerbosity(int v) {
        Logger.logLevel = v;
    }

    public static void v(String s, String s1) {
        if(Logger.logLevel <= 2) {
            Logger.logger.v(s, s1);
        }
    }

    public static void v(String s, String s1, Throwable throwable0) {
    }

    public static void w(String s, String s1) {
    }

    public static void w(String s, String s1, Throwable throwable0) {
    }
}

