package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataFlycSetFlyForbidAreaData extends DataBase implements DJIDataSyncListener {
    private static DataFlycSetFlyForbidAreaData kuM;
    private List kuN;
    private int kuO;
    private int mRepeatTime;

    static {
    }

    public DataFlycSetFlyForbidAreaData MI(int v) {
    }

    public DataFlycSetFlyForbidAreaData MJ(int v) {
        this.mRepeatTime = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataFlycSetFlyForbidAreaData fW(List list0) {
        if(list0 == null) {
            this.kuN.clear();
            return this;
        }
        this.kuN.clear();
        this.kuN.addAll(list0);
        return this;
    }

    public static DataFlycSetFlyForbidAreaData getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

