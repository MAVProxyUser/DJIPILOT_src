package com.google.firebase.crashlytics.internal.stacktrace;

public class TrimmedThrowableData {
    public final TrimmedThrowableData cause;
    public final String className;
    public final String localizedMessage;
    public final StackTraceElement[] stacktrace;

    public TrimmedThrowableData(Throwable throwable0, StackTraceTrimmingStrategy stackTraceTrimmingStrategy0) {
    }
}

