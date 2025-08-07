package com.mapbox.mapboxsdk.module.loader;

import com.mapbox.mapboxsdk.LibraryLoader;
import com.mapbox.mapboxsdk.LibraryLoaderProvider;

public class LibraryLoaderProviderImpl implements LibraryLoaderProvider {
    static class SystemLibraryLoader extends LibraryLoader {
        private SystemLibraryLoader() {
        }

        SystemLibraryLoader(com.mapbox.mapboxsdk.module.loader.LibraryLoaderProviderImpl.1 libraryLoaderProviderImpl$10) {
        }

        @Override  // com.mapbox.mapboxsdk.LibraryLoader
        public void load(String s) {
        }
    }

    @Override  // com.mapbox.mapboxsdk.LibraryLoaderProvider
    public LibraryLoader cpd() {
    }

    class com.mapbox.mapboxsdk.module.loader.LibraryLoaderProviderImpl.1 {
    }

}

