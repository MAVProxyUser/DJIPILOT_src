package com.dji.industry.pilot.upgrade.database.manager;

import dji.data.upgrade.basic.DataUpgradeModuleInterface.TypeDataUpgrade;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.data.upgrade.logic.DJIDataUpgradeService;

public class P4DatabaseUpgradeManager implements DatabaseUpgradeManager {
    private static final String TAG;
    private boolean guF;
    private boolean mNeedUpgrade;

    static {
        P4DatabaseUpgradeManager.TAG = P4DatabaseUpgradeManager.class.getSimpleName();
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public boolean Gi() {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4DatabaseUpgradeManager p4DatabaseUpgradeManager0, boolean z) {
        p4DatabaseUpgradeManager0.guF = z;
        return z;
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade dataUpgradeModuleInterface$TypeDataUpgrade0) {
        this.mNeedUpgrade = false;
        this.guF = false;
        DJIDataUpgradeService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataUpgradeModuleInterface$TypeDataUpgrade0);
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4DatabaseUpgradeManager p4DatabaseUpgradeManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4DatabaseUpgradeManager p4DatabaseUpgradeManager0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String access$200() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void bDa() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void bHK() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void bHL() {
        this.mNeedUpgrade = false;
        this.guF = false;
        DJIDataUpgradeService.getInstance().cOs();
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
    }
}

