package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorCtrlMotor extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorCtrlMotor kEj;
    private int[] kEk;

    public DataSimulatorCtrlMotor() {
        this.kEk = new int[8];
    }

    public DataSimulatorCtrlMotor Kkkkkkkkkkk(int[] arr_v) {
        this.kEk = arr_v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorCtrlMotor getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

