package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdGetSdrConfig extends DataBase implements DJIDataSyncListener {
    private static DataOsdGetSdrConfig instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getBandwidthType() {
    }

    public static DataOsdGetSdrConfig getInstance() {
    }

    public boolean getIsSupportDualBand() {
    }

    public int getSdrBand() {
    }

    public int getSdrNf() {
    }

    public int getSelectionMode() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public boolean isSupport1Dot4G() {
    }

    public boolean isSupport5Dot7G() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

