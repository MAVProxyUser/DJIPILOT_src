package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.camera.ExpansionParamRecvPack;

public class DataCameraGetPushLaserService extends DataBase {
    private static DataCameraGetPushLaserService instance;
    private ExpansionParamRecvPack paramRecPack;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetPushLaserService getInstance() {
    }

    public int getLaserCtrlEnable() {
    }

    public int getLaserCtrlEnable(int v) {
    }

    public ExpansionParamRecvPack getRecvPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public void setExpansionParamRecPack(ExpansionParamRecvPack expansionParamRecvPack0) {
    }
}

