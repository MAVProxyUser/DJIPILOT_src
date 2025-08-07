package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorGetFrequency extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorGetFrequency instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFrequency() {
        return (int)(((Integer)this.get(0, 2, Integer.class)));
    }

    public static DataSimulatorGetFrequency getInstance() {
        DataSimulatorGetFrequency dataSimulatorGetFrequency0;
        Class class0 = DataSimulatorGetFrequency.class;
        synchronized(class0) {
            if(DataSimulatorGetFrequency.instance == null) {
                DataSimulatorGetFrequency.instance = new DataSimulatorGetFrequency();
            }
            dataSimulatorGetFrequency0 = DataSimulatorGetFrequency.instance;
        }
        return dataSimulatorGetFrequency0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

