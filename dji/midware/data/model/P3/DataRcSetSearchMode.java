package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSetSearchMode extends DataBase implements DJIDataSyncListener {
    private boolean isOpen;
    private static DataRcSetSearchMode kDC;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcSetSearchMode getInstance() {
        DataRcSetSearchMode dataRcSetSearchMode0;
        Class class0 = DataRcSetSearchMode.class;
        synchronized(class0) {
            if(DataRcSetSearchMode.kDC == null) {
                DataRcSetSearchMode.kDC = new DataRcSetSearchMode();
            }
            dataRcSetSearchMode0 = DataRcSetSearchMode.kDC;
        }
        return dataRcSetSearchMode0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataRcSetSearchMode ti(boolean z) {
    }
}

