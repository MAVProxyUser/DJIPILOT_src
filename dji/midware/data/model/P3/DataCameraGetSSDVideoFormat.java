package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetSSDVideoFormat extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetSSDVideoFormat instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetSSDVideoFormat getInstance() {
        DataCameraGetSSDVideoFormat dataCameraGetSSDVideoFormat0;
        Class class0 = DataCameraGetSSDVideoFormat.class;
        synchronized(class0) {
            if(DataCameraGetSSDVideoFormat.instance == null) {
                DataCameraGetSSDVideoFormat.instance = new DataCameraGetSSDVideoFormat();
            }
            dataCameraGetSSDVideoFormat0 = DataCameraGetSSDVideoFormat.instance;
        }
        return dataCameraGetSSDVideoFormat0;
    }

    public int getSSDFrameRate() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public int getSSDResolution() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

