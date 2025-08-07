package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.camera.ExpansionParamRecvPack;

public class DataCameraGetPushLastStreamSource extends DataBase {
    private static DataCameraGetPushLastStreamSource instance;
    private ExpansionParamRecvPack paramRecPack;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetPushLastStreamSource getInstance() {
    }

    public int getLastStreamSource() {
    }

    public ExpansionParamRecvPack getParamRecPack() {
    }

    protected void setExpansionParamRecPack(ExpansionParamRecvPack expansionParamRecvPack0) {
        this.paramRecPack = expansionParamRecvPack0;
        this.pack = expansionParamRecvPack0.pack;
        this.setPushRecData(expansionParamRecvPack0.data);
    }
}

