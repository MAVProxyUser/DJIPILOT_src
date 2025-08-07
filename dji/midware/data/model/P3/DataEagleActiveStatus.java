package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus.TYPE;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.HashMap;

public class DataEagleActiveStatus extends DataAbstractGetPushActiveStatus {
    private static DataEagleActiveStatus kqH;
    public static HashMap kqI;
    public static HashMap kqJ;
    public static boolean kqK;
    public static String mActiveTimeForTest;
    byte[] mData;
    byte[] mNonce;

    static {
    }

    public void QQOOO(byte[] arr_b) {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void clear() {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void doPack() {
        if(this.type == TYPE.EagleUserInfo) {
            this._sendData = new byte[0x86];
            this._sendData[0] = (byte)this.type.value();
            byte[] arr_b = this.mNonce;
            if(arr_b != null) {
                System.arraycopy(arr_b, 0, this._sendData, 37, this.mNonce.length);
                return;
            }
        }
        else {
            if(this.type == TYPE.EagleSet) {
                this._sendData = this.mData;
                return;
            }
            this._sendData = new byte[1];
            this._sendData[0] = (byte)this.type.value();
        }
    }

    public int dtg() {
    }

    public DeviceType dth() {
        return DeviceType.find(((Integer)this.get(38, 1, Integer.class)).intValue());
    }

    public byte[] dti() {
    }

    public static String getActiveDeviceSn(byte[] arr_b) {
    }

    public static DeviceType getActiveDeviceType(byte[] arr_b) {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public boolean getActiveStatus() {
    }

    public static DataEagleActiveStatus getInstance() {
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
    public TYPE getType() {
        return TYPE.findV3(((Integer)this.get(0, 1, Integer.class)).intValue());
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }

    public void setData(byte[] arr_b) {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void setPushRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

