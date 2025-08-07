package com.google.android.datatransport.runtime.backends;

public abstract class BackendRequest {
    public static abstract class Builder {
        public abstract BackendRequest build();

        public abstract Builder setEvents(Iterable arg1);

        public abstract Builder setExtras(byte[] arg1);
    }

    public static Builder builder() {
    }

    public static BackendRequest create(Iterable iterable0) {
    }

    public abstract Iterable getEvents();

    public abstract byte[] getExtras();
}

