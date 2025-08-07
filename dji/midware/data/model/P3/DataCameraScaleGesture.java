package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataCameraScaleGesture extends DataBase implements DJIDataAsync2Listener {
    private static DataCameraScaleGesture instance;
    private int scale;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraScaleGesture getInstance() {
        DataCameraScaleGesture dataCameraScaleGesture0;
        Class class0 = DataCameraScaleGesture.class;
        synchronized(class0) {
            if(DataCameraScaleGesture.instance == null) {
                DataCameraScaleGesture.instance = new DataCameraScaleGesture();
            }
            dataCameraScaleGesture0 = DataCameraScaleGesture.instance;
        }
        return dataCameraScaleGesture0;
    }

    public DataCameraScaleGesture setScale(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

