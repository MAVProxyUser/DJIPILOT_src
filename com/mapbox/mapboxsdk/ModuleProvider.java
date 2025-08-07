package com.mapbox.mapboxsdk;

import com.mapbox.mapboxsdk.http.HttpRequest;

public interface ModuleProvider {
    HttpRequest cpe();

    LibraryLoaderProvider cpf();
}

