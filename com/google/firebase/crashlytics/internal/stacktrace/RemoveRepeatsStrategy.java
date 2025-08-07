package com.google.firebase.crashlytics.internal.stacktrace;

public class RemoveRepeatsStrategy implements StackTraceTrimmingStrategy {
    private final int maxRepetitions;

    public RemoveRepeatsStrategy() {
        this(1);
    }

    public RemoveRepeatsStrategy(int v) {
    }

    @Override  // com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy
    public StackTraceElement[] getTrimmedStackTrace(StackTraceElement[] arr_stackTraceElement) {
    }

    private static boolean isRepeatingSequence(StackTraceElement[] arr_stackTraceElement, int v, int v1) {
    }

    private static StackTraceElement[] trimRepeats(StackTraceElement[] arr_stackTraceElement, int v) {
    }
}

