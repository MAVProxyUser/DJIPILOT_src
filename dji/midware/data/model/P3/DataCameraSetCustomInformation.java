package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCamera.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetCustomInformation extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataId extends Enum {
        public static final enum DataId DIR_NAME;
        public static final enum DataId FILE_NAME;
        public static final enum DataId UNKNOWN;
        public static final enum DataId XMP_DATA;
        private static final DataId[] kkc;
        private int value;

        static {
        }

        private DataId(String s, int v, int v1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataId dataCameraSetCustomInformation$DataId0) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static DataId find(int v) {
        }

        public int value() {
        }

        public static DataId valueOf(String s) {
        }

        public static DataId[] values() {
            return (DataId[])DataId.kkc.clone();
        }
    }

    protected byte[] data;
    protected DataId dataId;
    protected int dataLength;
    private static DataCameraSetCustomInformation kkb;

    static {
    }

    public DataCameraSetCustomInformation JF(int v) {
    }

    public DataCameraSetCustomInformation OO000(byte[] arr_b) {
    }

    public DataCameraSetCustomInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataId dataCameraSetCustomInformation$DataId0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        byte[] arr_b = this.data;
        if(arr_b != null) {
            this.dataLength = arr_b.length;
        }
        this._sendData = new byte[this.dataLength + 2];
        this._sendData[0] = (byte)DataId.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dataId);
        this._sendData[1] = (byte)this.dataLength;
        byte[] arr_b1 = this.data;
        if(arr_b1 != null) {
            System.arraycopy(arr_b1, 0, this._sendData, 2, this.dataLength);
        }
    }

    public static DataCameraSetCustomInformation getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.CAMERA.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.CAMERA.value();
        sendPack0.cmdId = CmdIdType.SetUserCustomInfo.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

