package dji.upgrade.internal.model;

import dji.upgrade.component.database.model.DatabaseUpgradeCheckState;
import dji.upgrade.component.database.model.DatabaseUpgradeCheckStateModel;

public class DatabaseUpgradeCheckStateModelImpl implements DatabaseUpgradeCheckStateModel {
    public DatabaseUpgradeCheckState ngD;
    public DatabaseUpgradeCheckState ngE;
    public String ngF;
    public String ngG;

    public DatabaseUpgradeCheckStateModelImpl() {
        this.ngD = DatabaseUpgradeCheckState.UNKNOWN;
        this.ngE = DatabaseUpgradeCheckState.UNKNOWN;
        this.ngF = "";
        this.ngG = "";
    }

    @Override  // dji.upgrade.component.database.model.DatabaseUpgradeCheckStateModel
    public DatabaseUpgradeCheckState eeg() {
    }

    @Override  // dji.upgrade.component.database.model.DatabaseUpgradeCheckStateModel
    public DatabaseUpgradeCheckState eeh() {
    }

    @Override  // dji.upgrade.component.database.model.DatabaseUpgradeCheckStateModel
    public String eei() {
    }

    @Override  // dji.upgrade.component.database.model.DatabaseUpgradeCheckStateModel
    public String eej() {
    }
}

