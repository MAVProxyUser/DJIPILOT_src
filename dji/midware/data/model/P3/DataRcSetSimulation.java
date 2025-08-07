package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSetSimulation extends DataBase implements DJIDataSyncListener {
    private static DataRcSetSimulation kDD;
    private boolean mEnable;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataRcSetSimulation dwT() {
    }

    public DataRcSetSimulation dwU() {
    }

    public static DataRcSetSimulation getInstance() {
        DataRcSetSimulation dataRcSetSimulation0;
        Class class0 = DataRcSetSimulation.class;
        synchronized(class0) {
            if(DataRcSetSimulation.kDD == null) {
                DataRcSetSimulation.kDD = new DataRcSetSimulation();
            }
            dataRcSetSimulation0 = DataRcSetSimulation.kDD;
        }
        return dataRcSetSimulation0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

