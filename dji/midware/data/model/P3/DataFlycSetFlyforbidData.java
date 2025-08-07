package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetFlyforbidData extends DataBase implements DJIDataSyncListener {
    public @interface DataType {
    }

    public static final int kuP;
    public static final int kuQ;
    private int kuR;
    private static DataFlycSetFlyforbidData kuS;

    static {
    }

    public DataFlycSetFlyforbidData MK(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycSetFlyforbidData getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

