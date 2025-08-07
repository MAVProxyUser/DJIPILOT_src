package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSingleCheckPointPosValid extends DataBase implements DJIDataSyncListener {
    private float edq;
    private static DataSingleCheckPointPosValid kEP;
    private float kEQ;
    private short kER;

    static {
    }

    public DataSingleCheckPointPosValid IIl(float f, float f1) {
    }

    public DataSingleCheckPointPosValid Www(short v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSingleCheckPointPosValid getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

