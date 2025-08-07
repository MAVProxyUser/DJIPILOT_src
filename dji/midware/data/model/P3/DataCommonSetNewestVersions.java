package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataCommonSetNewestVersions extends DataBase implements DJIDataSyncListener {
    public static class ProductVersionObject {
        public String kpx;
        public String product_id;

        public byte[] dsw() {
        }
    }

    private ArrayList kpw;
    private int mReceiverId;
    private DeviceType mReceiverType;

    public DataCommonSetNewestVersions() {
        this.kpw = new ArrayList();
        this.mReceiverType = DeviceType.DM368;
        this.mReceiverId = 0;
    }

    public DataCommonSetNewestVersions LC(int v) {
        this.mReceiverId = v;
        return this;
    }

    public DataCommonSetNewestVersions Wwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductVersionObject dataCommonSetNewestVersions$ProductVersionObject0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

