package com.google.android.datatransport;

public abstract class Event {
    public abstract Integer getCode();

    public abstract Object getPayload();

    public abstract Priority getPriority();

    public static Event ofData(int v, Object object0) {
    }

    public static Event ofData(Object object0) {
    }

    public static Event ofTelemetry(int v, Object object0) {
    }

    public static Event ofTelemetry(Object object0) {
    }

    public static Event ofUrgent(int v, Object object0) {
    }

    public static Event ofUrgent(Object object0) {
    }
}

