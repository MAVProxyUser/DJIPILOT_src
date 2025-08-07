package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetVideoFormat extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetVideoFormat instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFov() {
        return (short)(((Short)this.get(2, 1, Short.class)));
    }

    public int getFps() {
        return (short)(((Short)this.get(1, 1, Short.class)));
    }

    public static DataCameraGetVideoFormat getInstance() {
        DataCameraGetVideoFormat dataCameraGetVideoFormat0;
        Class class0 = DataCameraGetVideoFormat.class;
        synchronized(class0) {
            if(DataCameraGetVideoFormat.instance == null) {
                DataCameraGetVideoFormat.instance = new DataCameraGetVideoFormat();
            }
            dataCameraGetVideoFormat0 = DataCameraGetVideoFormat.instance;
        }
        return dataCameraGetVideoFormat0;
    }

    public int getRatio() {
        return (short)(((Short)this.get(0, 1, Short.class)));
    }

    public int getSecondOpen() {
        return (short)(((Short)this.get(3, 1, Short.class)));
    }

    public int getSecondRatio() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

