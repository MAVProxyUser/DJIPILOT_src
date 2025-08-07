package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;
import java.util.List;

public class DataADSBGetLicenseId extends DataBase implements DJIDataSyncListener {
    private List mAreaIds;
    private static DataADSBGetLicenseId mInstance;
    private int mRepeatTime;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[this.mAreaIds.size() * 4 + 1];
        this._sendData[0] = (byte)this.mAreaIds.size();
        for(int v = 0; v != this.mAreaIds.size(); ++v) {
            System.arraycopy(BytesUtil.getBytes(((Integer)this.mAreaIds.get(v)).intValue()), 0, this._sendData, v * 4 + 1, 4);
        }
    }

    public static DataADSBGetLicenseId getInstance() {
    }

    public int getLicenseId() {
    }

    public int getResult() {
    }

    public DataADSBGetLicenseId setAreaIds(List list0) {
    }

    public DataADSBGetLicenseId setRepeatTime(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

