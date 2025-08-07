package dji.midware.util;

import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class MultipleDataBase implements DJIDataCallBack {
    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Ccode arg2);

        void onSuccess();
    }

    public final String TAG;
    private int index;
    private DJIDataSyncListener[] lqy;
    private Callback lqz;

    public MultipleDataBase(DJIDataSyncListener[] arr_dJIDataSyncListener) {
        this.TAG = "MultipleDataBase";
        this.index = 0;
        this.lqy = arr_dJIDataSyncListener;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback multipleDataBase$Callback0) {
        DJIDataSyncListener[] arr_dJIDataSyncListener = this.lqy;
        if(arr_dJIDataSyncListener != null && arr_dJIDataSyncListener.length > 0) {
            this.lqz = multipleDataBase$Callback0;
            arr_dJIDataSyncListener[this.index].start(this);
            return;
        }
        if(multipleDataBase$Callback0 != null) {
            multipleDataBase$Callback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-1, null);
        }
    }

    @Override  // dji.midware.interfaces.DJIDataCallBack
    public void onFailure(Ccode ccode0) {
    }

    @Override  // dji.midware.interfaces.DJIDataCallBack
    public void onSuccess(Object object0) {
        ++this.index;
        int v = this.index;
        DJIDataSyncListener[] arr_dJIDataSyncListener = this.lqy;
        if(v < arr_dJIDataSyncListener.length) {
            arr_dJIDataSyncListener[v].start(this);
            return;
        }
        Callback multipleDataBase$Callback0 = this.lqz;
        if(multipleDataBase$Callback0 != null) {
            multipleDataBase$Callback0.onSuccess();
        }
    }
}

