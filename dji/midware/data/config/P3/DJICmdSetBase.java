package dji.midware.data.config.P3;

import android.util.SparseArray;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public abstract class DJICmdSetBase {
    SparseArray kdY;

    public CmdIdInterface IB(int v) {
    }

    public boolean IC(int v) {
        return ((CmdIdInterface)this.kdY.get(v, DefaultCmdIdForAll.getInstance())).isMix();
    }

    public boolean ID(int v) {
    }

    public boolean IE(int v) {
    }

    public Class IF(int v) {
    }

    public DataBase IG(int v) {
        return ((CmdIdInterface)this.kdY.get(v, DefaultCmdIdForAll.getInstance())).getDataBase();
    }

    public abstract String Illllllllllllllllllll(int arg1, int arg2, int arg3);

    protected abstract CmdIdInterface[] doO();
}

