package dji.upgrade.internal.model;

import dji.upgrade.component.database.model.DatabaseUpgradeInformation;

public class DatabaseUpgradeInformationImpl implements DatabaseUpgradeInformation {
    public String ngF;
    public String ngG;

    @Override  // dji.upgrade.component.database.model.DatabaseUpgradeInformation
    public String eei() {
        return this.ngF;
    }

    @Override  // dji.upgrade.component.database.model.DatabaseUpgradeInformation
    public String eej() {
    }
}

