package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Priority;
import java.util.Arrays;

final class AutoValue_TransportContext extends TransportContext {
    static final class Builder extends com.google.android.datatransport.runtime.TransportContext.Builder {
        private String backendName;
        private byte[] extras;
        private Priority priority;

        @Override  // com.google.android.datatransport.runtime.TransportContext$Builder
        public TransportContext build() {
        }

        @Override  // com.google.android.datatransport.runtime.TransportContext$Builder
        public com.google.android.datatransport.runtime.TransportContext.Builder setBackendName(String s) {
        }

        @Override  // com.google.android.datatransport.runtime.TransportContext$Builder
        public com.google.android.datatransport.runtime.TransportContext.Builder setExtras(byte[] arr_b) {
        }

        @Override  // com.google.android.datatransport.runtime.TransportContext$Builder
        public com.google.android.datatransport.runtime.TransportContext.Builder setPriority(Priority priority0) {
            if(priority0 != null) {
                this.priority = priority0;
                return this;
            }
            throw new NullPointerException("Null priority");
        }
    }

    private final String backendName;
    private final byte[] extras;
    private final Priority priority;

    private AutoValue_TransportContext(String s, byte[] arr_b, Priority priority0) {
    }

    AutoValue_TransportContext(String s, byte[] arr_b, Priority priority0, com.google.android.datatransport.runtime.AutoValue_TransportContext.1 autoValue_TransportContext$10) {
        this(s, arr_b, priority0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.android.datatransport.runtime.TransportContext
    public String getBackendName() {
    }

    @Override  // com.google.android.datatransport.runtime.TransportContext
    public byte[] getExtras() {
    }

    @Override  // com.google.android.datatransport.runtime.TransportContext
    public Priority getPriority() {
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.extras);
        return ((this.backendName.hashCode() ^ 1000003) * 1000003 ^ v) * 1000003 ^ this.priority.hashCode();
    }

    class com.google.android.datatransport.runtime.AutoValue_TransportContext.1 {
    }

}

