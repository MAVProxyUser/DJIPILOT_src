package com.google.android.datatransport.runtime;

import java.util.Map;

public abstract class EventInternal {
    public static abstract class Builder {
        public final Builder addMetadata(String s, int v) {
        }

        public final Builder addMetadata(String s, long v) {
        }

        public final Builder addMetadata(String s, String s1) {
        }

        public abstract EventInternal build();

        protected abstract Map getAutoMetadata();

        protected abstract Builder setAutoMetadata(Map arg1);

        public abstract Builder setCode(Integer arg1);

        public abstract Builder setEncodedPayload(EncodedPayload arg1);

        public abstract Builder setEventMillis(long arg1);

        public abstract Builder setTransportName(String arg1);

        public abstract Builder setUptimeMillis(long arg1);
    }

    public static Builder builder() {
    }

    public final String get(String s) {
    }

    protected abstract Map getAutoMetadata();

    public abstract Integer getCode();

    public abstract EncodedPayload getEncodedPayload();

    public abstract long getEventMillis();

    public final int getInteger(String s) {
    }

    public final long getLong(String s) {
    }

    public final Map getMetadata() {
    }

    public final String getOrDefault(String s, String s1) {
    }

    @Deprecated
    public byte[] getPayload() {
        return this.getEncodedPayload().getBytes();
    }

    public abstract String getTransportName();

    public abstract long getUptimeMillis();

    public Builder toBuilder() {
    }
}

