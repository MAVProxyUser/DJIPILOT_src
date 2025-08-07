package com.google.firebase.platforminfo;

import javax.annotation.Nonnull;

final class AutoValue_LibraryVersion extends LibraryVersion {
    private final String libraryName;
    private final String version;

    AutoValue_LibraryVersion(String s, String s1) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if((object0 instanceof LibraryVersion)) {
            String s = ((LibraryVersion)object0).getLibraryName();
            if(this.libraryName.equals(s)) {
                String s1 = ((LibraryVersion)object0).getVersion();
                return this.version.equals(s1);
            }
            return false;
        }
        return false;
    }

    @Override  // com.google.firebase.platforminfo.LibraryVersion
    @Nonnull
    public String getLibraryName() {
        return this.libraryName;
    }

    @Override  // com.google.firebase.platforminfo.LibraryVersion
    @Nonnull
    public String getVersion() {
        return this.version;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

