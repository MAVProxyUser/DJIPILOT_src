package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorMomentum extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorMomentum kEs;
    private int kEt;
    private int kEu;
    private int kEv;
    private int kEw;

    public DataSimulatorMomentum PH(int v) {
    }

    public DataSimulatorMomentum PI(int v) {
    }

    public DataSimulatorMomentum PJ(int v) {
    }

    public DataSimulatorMomentum PK(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorMomentum getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

