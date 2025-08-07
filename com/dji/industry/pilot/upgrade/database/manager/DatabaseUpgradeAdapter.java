package com.dji.industry.pilot.upgrade.database.manager;

import com.dji.industry.pilot.utils.ProductTypeUtils;
import dji.data.upgrade.basic.DataUpgradeModuleInterface.TypeDataUpgrade;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;

public class DatabaseUpgradeAdapter implements DatabaseUpgradeManager {
    private DatabaseUpgradeManager gvl;
    private DatabaseUpgradeManager gvm;

    public DatabaseUpgradeAdapter(DatabaseUpgradeManager databaseUpgradeManager0, DatabaseUpgradeManager databaseUpgradeManager1) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public boolean Gi() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade dataUpgradeModuleInterface$TypeDataUpgrade0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void bDa() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void bHK() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void bHL() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public boolean bHM() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public String bHN() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public String bHO() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public boolean isStarted() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void kK(boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void lf(String s) {
        if(ProductTypeUtils.bOO()) {
            this.gvl.lf(s);
            return;
        }
        this.gvm.lf(s);
    }
}

