package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class DefaultCmdIdForAll implements CmdIdInterface {
    private static DefaultCmdIdForAll kef;

    static {
    }

    @Override  // dji.midware.interfaces.CmdIdInterface
    public DataBase getDataBase() {
    }

    @Override  // dji.midware.interfaces.CmdIdInterface
    public Class getDataModel() {
        return null;
    }

    public static DefaultCmdIdForAll getInstance() {
    }

    @Override  // dji.midware.interfaces.CmdIdInterface
    public boolean isBlock() {
        return true;
    }

    @Override  // dji.midware.interfaces.CmdIdInterface
    public boolean isMix() {
    }

    @Override  // dji.midware.interfaces.CmdIdInterface
    public boolean isNeedCcode() {
    }

    @Override  // dji.midware.interfaces.CmdIdInterface
    public int value() {
        return 0;
    }
}

