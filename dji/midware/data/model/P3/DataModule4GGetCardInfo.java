package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataModule4GGetCardInfo extends DataBase implements DJIDataSyncListener {
    @interface CardInfoCmd {
    }

    public static final int SEARCH_4G_TYPE;
    public static final int SEARCH_MCC;
    public static final int SEARCH_MNC;
    public static final int SEARCH_VERSION;
    public static final int SEARCH_WIDTH_BAND;
    private DeviceType mReceiver;
    private int mRequestCmd;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataModule4GCardType get4GCardType() {
    }

    public int getMCC() {
    }

    public int getMNC() {
    }

    public int getRequestId() {
    }

    public long getRxWidthBand() {
    }

    public long getTxWidthBand() {
    }

    public long getVersion() {
    }

    public DataModule4GGetCardInfo setReceiverType(DeviceType deviceType0) {
    }

    public DataModule4GGetCardInfo setRequestCmd(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

