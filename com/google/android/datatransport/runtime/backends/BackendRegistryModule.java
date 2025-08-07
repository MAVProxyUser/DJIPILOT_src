package com.google.android.datatransport.runtime.backends;

import dagger.Binds;

public abstract class BackendRegistryModule {
    @Binds
    abstract BackendRegistry backendRegistry(MetadataBackendRegistry arg1);
}

