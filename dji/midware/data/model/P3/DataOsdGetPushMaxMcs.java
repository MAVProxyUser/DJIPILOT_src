package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataOsdGetPushMaxMcs extends DataBase implements DJIDataAsync2Listener {
    private static DataOsdGetPushMaxMcs instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
    }

    public static DataOsdGetPushMaxMcs getInstance() {
    }

    public int getMaxMcs() {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

