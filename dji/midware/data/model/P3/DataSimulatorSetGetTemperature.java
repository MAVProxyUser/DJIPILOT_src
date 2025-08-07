package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorSetGetTemperature extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorSetGetTemperature instance;
    private int mFlag;
    private float mTemperature;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorSetGetTemperature getInstance() {
        DataSimulatorSetGetTemperature dataSimulatorSetGetTemperature0;
        Class class0 = DataSimulatorSetGetTemperature.class;
        synchronized(class0) {
            if(DataSimulatorSetGetTemperature.instance == null) {
                DataSimulatorSetGetTemperature.instance = new DataSimulatorSetGetTemperature();
            }
            dataSimulatorSetGetTemperature0 = DataSimulatorSetGetTemperature.instance;
        }
        return dataSimulatorSetGetTemperature0;
    }

    public DataSimulatorSetGetTemperature setAckFlag(boolean z) {
    }

    public DataSimulatorSetGetTemperature setInitFlag(boolean z) {
    }

    public DataSimulatorSetGetTemperature setTemperature(float f) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

