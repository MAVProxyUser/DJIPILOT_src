package com.mapbox.mapboxsdk.log;

public interface LoggerDefinition {
    void d(String arg1, String arg2);

    void d(String arg1, String arg2, Throwable arg3);

    void e(String arg1, String arg2);

    void e(String arg1, String arg2, Throwable arg3);

    void i(String arg1, String arg2);

    void i(String arg1, String arg2, Throwable arg3);

    void v(String arg1, String arg2);

    void v(String arg1, String arg2, Throwable arg3);

    void w(String arg1, String arg2);

    void w(String arg1, String arg2, Throwable arg3);
}

