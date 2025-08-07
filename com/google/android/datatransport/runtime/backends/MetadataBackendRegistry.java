package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;

class MetadataBackendRegistry implements BackendRegistry {
    static class BackendFactoryProvider {
        private final Context applicationContext;
        private Map backendProviders;

        BackendFactoryProvider(Context context0) {
        }

        private Map discover(Context context0) {
        }

        BackendFactory get(String s) {
        }

        private Map getBackendProviders() {
        }

        private static Bundle getMetadata(Context context0) {
        }
    }

    private static final String BACKEND_KEY_PREFIX;
    private static final String TAG;
    private final BackendFactoryProvider backendFactoryProvider;
    private final Map backends;
    private final CreationContextFactory creationContextFactory;

    MetadataBackendRegistry(Context context0, CreationContextFactory creationContextFactory0) {
    }

    MetadataBackendRegistry(BackendFactoryProvider metadataBackendRegistry$BackendFactoryProvider0, CreationContextFactory creationContextFactory0) {
    }

    @Override  // com.google.android.datatransport.runtime.backends.BackendRegistry
    public TransportBackend get(String s) {
    }
}

