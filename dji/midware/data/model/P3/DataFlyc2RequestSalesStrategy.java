package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataFlyc2RequestSalesStrategy extends DataBase implements DJIDataSyncListener {
    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean dtK() {
    }

    public int dtL() {
        return (int)(((Integer)this.get(5, 2, Integer.class)));
    }

    public List dtM() {
    }

    public int getAllowToFlyAreaNumbers() {
    }

    public boolean getResult() {
    }

    public int getStrategy() {
    }

    public int getVersion() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

