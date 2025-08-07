package com.google.android.datatransport.runtime;

import java.util.Map;

final class AutoValue_EventInternal extends EventInternal {
    static final class Builder extends com.google.android.datatransport.runtime.EventInternal.Builder {
        private Map autoMetadata;
        private Integer code;
        private EncodedPayload encodedPayload;
        private Long eventMillis;
        private String transportName;
        private Long uptimeMillis;

        @Override  // com.google.android.datatransport.runtime.EventInternal$Builder
        public EventInternal build() {
            String s = this.transportName == null ? " transportName" : "";
            if(this.encodedPayload == null) {
                s = s + " encodedPayload";
            }
            if(this.eventMillis == null) {
                s = s + " eventMillis";
            }
            if(this.uptimeMillis == null) {
                s = s + " uptimeMillis";
            }
            if(this.autoMetadata == null) {
                s = s + " autoMetadata";
            }
            if(s.isEmpty()) {
                return new AutoValue_EventInternal(this.transportName, this.code, this.encodedPayload, ((long)this.eventMillis), ((long)this.uptimeMillis), this.autoMetadata, null);
            }
            throw new IllegalStateException("Missing required properties:" + s);
        }

        @Override  // com.google.android.datatransport.runtime.EventInternal$Builder
        protected Map getAutoMetadata() {
        }

        @Override  // com.google.android.datatransport.runtime.EventInternal$Builder
        protected com.google.android.datatransport.runtime.EventInternal.Builder setAutoMetadata(Map map0) {
            if(map0 != null) {
                this.autoMetadata = map0;
                return this;
            }
            throw new NullPointerException("Null autoMetadata");
        }

        @Override  // com.google.android.datatransport.runtime.EventInternal$Builder
        public com.google.android.datatransport.runtime.EventInternal.Builder setCode(Integer integer0) {
            this.code = integer0;
            return this;
        }

        @Override  // com.google.android.datatransport.runtime.EventInternal$Builder
        public com.google.android.datatransport.runtime.EventInternal.Builder setEncodedPayload(EncodedPayload encodedPayload0) {
        }

        @Override  // com.google.android.datatransport.runtime.EventInternal$Builder
        public com.google.android.datatransport.runtime.EventInternal.Builder setEventMillis(long v) {
        }

        @Override  // com.google.android.datatransport.runtime.EventInternal$Builder
        public com.google.android.datatransport.runtime.EventInternal.Builder setTransportName(String s) {
        }

        @Override  // com.google.android.datatransport.runtime.EventInternal$Builder
        public com.google.android.datatransport.runtime.EventInternal.Builder setUptimeMillis(long v) {
        }
    }

    private final Map autoMetadata;
    private final Integer code;
    private final EncodedPayload encodedPayload;
    private final long eventMillis;
    private final String transportName;
    private final long uptimeMillis;

    private AutoValue_EventInternal(String s, Integer integer0, EncodedPayload encodedPayload0, long v, long v1, Map map0) {
    }

    AutoValue_EventInternal(String s, Integer integer0, EncodedPayload encodedPayload0, long v, long v1, Map map0, com.google.android.datatransport.runtime.AutoValue_EventInternal.1 autoValue_EventInternal$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.android.datatransport.runtime.EventInternal
    protected Map getAutoMetadata() {
    }

    @Override  // com.google.android.datatransport.runtime.EventInternal
    public Integer getCode() {
    }

    @Override  // com.google.android.datatransport.runtime.EventInternal
    public EncodedPayload getEncodedPayload() {
    }

    @Override  // com.google.android.datatransport.runtime.EventInternal
    public long getEventMillis() {
    }

    @Override  // com.google.android.datatransport.runtime.EventInternal
    public String getTransportName() {
    }

    @Override  // com.google.android.datatransport.runtime.EventInternal
    public long getUptimeMillis() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    class com.google.android.datatransport.runtime.AutoValue_EventInternal.1 {
    }

}

