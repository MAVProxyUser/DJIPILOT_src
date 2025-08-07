package com.google.firebase.platforminfo;

import java.util.Collections;
import java.util.Set;

public class GlobalLibraryVersionRegistrar {
    private static volatile GlobalLibraryVersionRegistrar INSTANCE;
    private final Set infos;

    public static GlobalLibraryVersionRegistrar getInstance() {
    }

    Set getRegisteredVersions() {
        Set set0 = this.infos;
        synchronized(set0) {
            return Collections.unmodifiableSet(this.infos);
        }
    }

    public void registerVersion(String s, String s1) {
        Set set0 = this.infos;
        synchronized(set0) {
            LibraryVersion libraryVersion0 = LibraryVersion.create(s, s1);
            this.infos.add(libraryVersion0);
            return;
        }
    }
}

