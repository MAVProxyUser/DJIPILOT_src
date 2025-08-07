package dji.upgrade.component.database.model;

import dji.common.error.DJIError;

public interface DatabaseDownloadProgress {
    DatabaseDownloadingProcessState eee();

    DatabaseType eef();

    DJIError getError();

    float getProgress();

    String getVersion();
}

