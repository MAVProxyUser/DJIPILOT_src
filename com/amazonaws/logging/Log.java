package com.amazonaws.logging;

public interface Log {
    void debug(Object arg1);

    void debug(Object arg1, Throwable arg2);

    void error(Object arg1);

    void error(Object arg1, Throwable arg2);

    void info(Object arg1);

    void info(Object arg1, Throwable arg2);

    boolean isDebugEnabled();

    boolean isErrorEnabled();

    boolean isInfoEnabled();

    boolean isTraceEnabled();

    boolean isWarnEnabled();

    void setLevel(Level arg1);

    void trace(Object arg1);

    void trace(Object arg1, Throwable arg2);

    void warn(Object arg1);

    void warn(Object arg1, Throwable arg2);
}

