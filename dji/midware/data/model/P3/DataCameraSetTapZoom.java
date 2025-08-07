package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetTapZoom extends DataBase implements DJIDataSyncListener {
    private boolean enabled;
    private static DataCameraSetTapZoom knj;
    private int knk;

    static {
    }

    public DataCameraSetTapZoom Kz(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetTapZoom getInstance() {
        DataCameraSetTapZoom dataCameraSetTapZoom0;
        Class class0 = DataCameraSetTapZoom.class;
        synchronized(class0) {
            if(DataCameraSetTapZoom.knj == null) {
                DataCameraSetTapZoom.knj = new DataCameraSetTapZoom();
            }
            dataCameraSetTapZoom0 = DataCameraSetTapZoom.knj;
        }
        return dataCameraSetTapZoom0;
    }

    public DataCameraSetTapZoom rA(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

