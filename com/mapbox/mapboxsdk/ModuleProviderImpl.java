package com.mapbox.mapboxsdk;

import com.mapbox.mapboxsdk.http.HttpRequest;
import com.mapbox.mapboxsdk.module.loader.LibraryLoaderProviderImpl;

public class ModuleProviderImpl implements ModuleProvider {
    @Override  // com.mapbox.mapboxsdk.ModuleProvider
    public HttpRequest cpe() {
    }

    @Override  // com.mapbox.mapboxsdk.ModuleProvider
    public LibraryLoaderProvider cpf() {
        return new LibraryLoaderProviderImpl();
    }
}

