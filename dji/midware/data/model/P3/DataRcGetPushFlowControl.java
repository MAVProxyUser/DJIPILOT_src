package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRcGetPushFlowControl extends DataBase {
    private static DataRcGetPushFlowControl instance;

    static {
    }

    public boolean canSendFlow() {
        return ((int)(((Integer)this.get(0, 1, Integer.class)))) == 0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetPushFlowControl getInstance() {
    }
}

