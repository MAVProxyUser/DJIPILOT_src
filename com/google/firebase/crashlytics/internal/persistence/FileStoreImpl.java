package com.google.firebase.crashlytics.internal.persistence;

import android.content.Context;
import android.os.Environment;
import com.google.firebase.crashlytics.internal.Logger;
import java.io.File;

public class FileStoreImpl implements FileStore {
    public static final String FILES_PATH;
    private final Context context;

    public FileStoreImpl(Context context0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.persistence.FileStore
    public File getFilesDir() {
        return this.prepare(new File(this.context.getFilesDir(), ".com.google.firebase.crashlytics"));
    }

    @Override  // com.google.firebase.crashlytics.internal.persistence.FileStore
    public String getFilesDirPath() {
    }

    boolean isExternalStorageAvailable() {
        if(!"mounted".equals(Environment.getExternalStorageState())) {
            Logger.getLogger().w("External Storage is not mounted and/or writable\nHave you declared android.permission.WRITE_EXTERNAL_STORAGE in the manifest?");
            return false;
        }
        return true;
    }

    File prepare(File file0) {
        if(file0 != null) {
            if(!file0.exists() && !file0.mkdirs()) {
                Logger.getLogger().w("Couldn\'t create file");
                return null;
            }
            return file0;
        }
        Logger.getLogger().d("Null File");
        return null;
    }
}

