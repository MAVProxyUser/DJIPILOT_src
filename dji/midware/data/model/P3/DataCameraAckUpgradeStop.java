package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataCameraAckUpgradeStop extends DataBase implements DJIDataAsync2Listener {
    private static DataCameraAckUpgradeStop instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraAckUpgradeStop getInstance() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

