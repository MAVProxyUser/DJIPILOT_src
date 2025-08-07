package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataCameraDeleteFile extends DataBase implements DJIDataSyncListener {
    private static final int DATA_LEN;
    private ArrayList indexes;
    private static DataCameraDeleteFile instance;
    private int num;
    private Storage storage;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public ArrayList getFailIndexes() {
    }

    public ArrayList getIndexes() {
    }

    public static DataCameraDeleteFile getInstance() {
    }

    public int getNum() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public DataCameraDeleteFile setIndexes(ArrayList arrayList0) {
    }

    public DataCameraDeleteFile setNum(int v) {
    }

    public DataCameraDeleteFile setStorageLoaction(Storage dataCameraSetStorageInfo$Storage0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

