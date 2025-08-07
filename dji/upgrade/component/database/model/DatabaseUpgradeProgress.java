package dji.upgrade.component.database.model;

import dji.common.error.DJIError;

public interface DatabaseUpgradeProgress {
    DatabaseType eef();

    DatabaseUpgradingProcessState eek();

    DJIError getError();

    float getProgress();

    String getVersion();
}

