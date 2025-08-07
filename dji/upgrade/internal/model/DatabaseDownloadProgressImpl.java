package dji.upgrade.internal.model;

import dji.common.error.DJIError;
import dji.upgrade.component.database.model.DatabaseDownloadProgress;
import dji.upgrade.component.database.model.DatabaseDownloadingProcessState;
import dji.upgrade.component.database.model.DatabaseType;

public class DatabaseDownloadProgressImpl implements DatabaseDownloadProgress {
    public float bcx;
    public DJIError error;
    public DatabaseDownloadingProcessState ngB;
    public DatabaseType ngC;
    public String version;

    @Override  // dji.upgrade.component.database.model.DatabaseDownloadProgress
    public DatabaseDownloadingProcessState eee() {
    }

    @Override  // dji.upgrade.component.database.model.DatabaseDownloadProgress
    public DatabaseType eef() {
    }

    @Override  // dji.upgrade.component.database.model.DatabaseDownloadProgress
    public DJIError getError() {
    }

    @Override  // dji.upgrade.component.database.model.DatabaseDownloadProgress
    public float getProgress() {
    }

    @Override  // dji.upgrade.component.database.model.DatabaseDownloadProgress
    public String getVersion() {
    }
}

