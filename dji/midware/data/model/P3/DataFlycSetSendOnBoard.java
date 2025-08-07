package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetSendOnBoard extends DataBase implements DJIDataSyncListener {
    private byte[] data;
    private static DataFlycSetSendOnBoard kvJ;

    static {
    }

    public DataFlycSetSendOnBoard Sssssssssss(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycSetSendOnBoard getInstance() {
        DataFlycSetSendOnBoard dataFlycSetSendOnBoard0;
        Class class0 = DataFlycSetSendOnBoard.class;
        synchronized(class0) {
            if(DataFlycSetSendOnBoard.kvJ == null) {
                DataFlycSetSendOnBoard.kvJ = new DataFlycSetSendOnBoard();
            }
            dataFlycSetSendOnBoard0 = DataFlycSetSendOnBoard.kvJ;
        }
        return dataFlycSetSendOnBoard0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

