package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataEyeGetQuickMovieParams extends DataBase implements DJIDataSyncListener {
    private static DataEyeGetQuickMovieParams instance;
    private ArrayList requestedIndexs;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        ArrayList arrayList0 = this.requestedIndexs;
        if(arrayList0 == null) {
            this._sendData = new byte[1];
            return;
        }
        this._sendData = new byte[arrayList0.size()];
        for(int v = 0; v < this.requestedIndexs.size(); ++v) {
            byte[] arr_b = this._sendData;
            arr_b[v] = (byte)(((int)(((Integer)this.requestedIndexs.get(v)))));
        }
    }

    public static DataEyeGetQuickMovieParams getInstance() {
    }

    public ArrayList getQuickMovieParams() {
    }

    public DataEyeGetQuickMovieParams setRequestedIndex(ArrayList arrayList0) {
        this.requestedIndexs = arrayList0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

