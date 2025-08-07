package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.IOException;

class CrashlyticsFileMarker {
    private final FileStore fileStore;
    private final String markerName;

    public CrashlyticsFileMarker(String s, FileStore fileStore0) {
    }

    public boolean create() {
        try {
            return this.getMarkerFile().createNewFile();
        }
        catch(IOException iOException0) {
            Logger.getLogger().e("Error creating marker: " + this.markerName, iOException0);
            return false;
        }
    }

    private File getMarkerFile() {
    }

    public boolean isPresent() {
    }

    public boolean remove() {
    }
}

