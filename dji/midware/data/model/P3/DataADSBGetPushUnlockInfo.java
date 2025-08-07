package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.List;

public class DataADSBGetPushUnlockInfo extends DataBase {
    private static DataADSBGetPushUnlockInfo mInstance;
    private List mUnlockAreaIds;
    private boolean mUnlockAreasChanged;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataADSBGetPushUnlockInfo getInstance() {
    }

    public List getUnlockAreaIds() {
    }

    public boolean isUnlockAreasChanged() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void post() {
    }
}

