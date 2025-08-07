package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalSetTutorialStep extends DataBase implements DJIDataSyncListener {
    private static DataGimbalSetTutorialStep kxd;
    byte kxe;

    static {
    }

    public DataGimbalSetTutorialStep NV(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalSetTutorialStep getInstance() {
        DataGimbalSetTutorialStep dataGimbalSetTutorialStep0;
        Class class0 = DataGimbalSetTutorialStep.class;
        synchronized(class0) {
            if(DataGimbalSetTutorialStep.kxd == null) {
                DataGimbalSetTutorialStep.kxd = new DataGimbalSetTutorialStep();
            }
            dataGimbalSetTutorialStep0 = DataGimbalSetTutorialStep.kxd;
        }
        return dataGimbalSetTutorialStep0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

