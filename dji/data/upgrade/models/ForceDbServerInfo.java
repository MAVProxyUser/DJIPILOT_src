package dji.data.upgrade.models;

import dji.midware.data.forbid.model.IFlyfrbInfoDbTable;

public class ForceDbServerInfo implements IFlyfrbInfoDbTable {
    public String flyc_sn;
    public int id;
    public String mAppDataUrl;
    public boolean mFlagForceUpgrade;
    public boolean mNeedUpgrade;
    public String mOnBoardDataUrl;
    public String mRemoteDbVersion;
    public String mServerDbVersion;

    public boolean isInvalid() {
    }

    public void reset() {
    }
}

