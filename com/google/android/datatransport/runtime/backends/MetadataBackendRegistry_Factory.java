package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class MetadataBackendRegistry_Factory implements Factory {
    private final Provider applicationContextProvider;
    private final Provider creationContextFactoryProvider;

    public MetadataBackendRegistry_Factory(Provider provider0, Provider provider1) {
    }

    public static MetadataBackendRegistry_Factory create(Provider provider0, Provider provider1) {
        return new MetadataBackendRegistry_Factory(provider0, provider1);
    }

    public MetadataBackendRegistry get() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }

    public static MetadataBackendRegistry newInstance(Context context0, Object object0) {
        return new MetadataBackendRegistry(context0, ((CreationContextFactory)object0));
    }
}

