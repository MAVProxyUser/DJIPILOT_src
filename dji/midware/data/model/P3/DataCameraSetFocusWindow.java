package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetFocusWindow extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetFocusWindow klo;
    private int klp;
    private int klq;
    private int klr;

    static {
    }

    public DataCameraSetFocusWindow() {
        this.klp = 1;
        this.klq = 1;
        this.klr = 0;
    }

    public DataCameraSetFocusWindow JW(int v) {
        this.klp = v;
        return this;
    }

    public DataCameraSetFocusWindow JX(int v) {
    }

    public DataCameraSetFocusWindow JY(int v) {
        this.klr = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetFocusWindow getInstance() {
        DataCameraSetFocusWindow dataCameraSetFocusWindow0;
        Class class0 = DataCameraSetFocusWindow.class;
        synchronized(class0) {
            if(DataCameraSetFocusWindow.klo == null) {
                DataCameraSetFocusWindow.klo = new DataCameraSetFocusWindow();
            }
            dataCameraSetFocusWindow0 = DataCameraSetFocusWindow.klo;
        }
        return dataCameraSetFocusWindow0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

