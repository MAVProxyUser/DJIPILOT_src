package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import javax.inject.Provider;

final class DaggerTransportRuntimeComponent extends TransportRuntimeComponent {
    static final class Builder implements com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder {
        private Context setApplicationContext;

        private Builder() {
        }

        Builder(com.google.android.datatransport.runtime.DaggerTransportRuntimeComponent.1 daggerTransportRuntimeComponent$10) {
        }

        @Override  // com.google.android.datatransport.runtime.TransportRuntimeComponent$Builder
        public TransportRuntimeComponent build() {
        }

        public Builder setApplicationContext(Context context0) {
        }

        @Override  // com.google.android.datatransport.runtime.TransportRuntimeComponent$Builder
        public com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder setApplicationContext(Context context0) {
        }
    }

    private Provider configProvider;
    private Provider creationContextFactoryProvider;
    private Provider defaultSchedulerProvider;
    private Provider executorProvider;
    private Provider metadataBackendRegistryProvider;
    private Provider sQLiteEventStoreProvider;
    private Provider schemaManagerProvider;
    private Provider setApplicationContextProvider;
    private Provider transportRuntimeProvider;
    private Provider uploaderProvider;
    private Provider workInitializerProvider;
    private Provider workSchedulerProvider;

    private DaggerTransportRuntimeComponent(Context context0) {
    }

    DaggerTransportRuntimeComponent(Context context0, com.google.android.datatransport.runtime.DaggerTransportRuntimeComponent.1 daggerTransportRuntimeComponent$10) {
        this(context0);
    }

    public static com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder builder() {
    }

    @Override  // com.google.android.datatransport.runtime.TransportRuntimeComponent
    EventStore getEventStore() {
    }

    @Override  // com.google.android.datatransport.runtime.TransportRuntimeComponent
    TransportRuntime getTransportRuntime() {
    }

    private void initialize(Context context0) {
    }

    class com.google.android.datatransport.runtime.DaggerTransportRuntimeComponent.1 {
    }

}

