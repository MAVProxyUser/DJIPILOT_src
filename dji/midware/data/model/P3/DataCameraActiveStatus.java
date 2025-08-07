package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus;
import dji.midware.interfaces.DJIDataCallBack;

public class DataCameraActiveStatus extends DataAbstractGetPushActiveStatus {
    private byte[] activePushData;
    private static DataCameraActiveStatus instance;
    public static String mActiveTimeForTest;
    private byte[] mData;
    private byte[] mNonce;

    static {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void doPack() {
    }

    public byte[] getActivePushData() {
    }

    public static DataCameraActiveStatus getInstance() {
    }

    public byte[] getNonce() {
        byte[] arr_b = new byte[16];
        if(this._recData != null && this._recData.length > 21) {
            System.arraycopy(this._recData, 5, arr_b, 0, 16);
        }
        return arr_b;
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public String getPushSN() {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public String getSN() {
    }

    public void setData(byte[] arr_b) {
    }

    public DataCameraActiveStatus setNonce(byte[] arr_b) {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void setPushRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public DataBase setReceiverId(int v) {
    }

    public DataCameraActiveStatus setReceiverId(int v) {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

