package dji.data.upgrade.models;

import dji.midware.data.forbid.model.IFlyfrbInfoDbTable;

public class ForceDbUpgradeVersionInfo implements IFlyfrbInfoDbTable {
    public String flyc_sn;
    public int id;
    public String remote_db_version;

    public ForceDbUpgradeVersionInfo() {
    }

    public ForceDbUpgradeVersionInfo(String s, String s1) {
    }
}

