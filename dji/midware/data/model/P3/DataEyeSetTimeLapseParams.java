package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdEYE.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataEyeSetTimeLapseParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamType extends Enum {
        public static final enum ParamType ADD_ONE_PLUS;
        public static final enum ParamType CLOCKWISE;
        public static final enum ParamType FRAME_NUMBER;
        public static final enum ParamType INTERVAL;
        public static final enum ParamType SPEED_LOCKED;
        public static final enum ParamType TIME;
        public static final enum ParamType TOTAL_COUNT;
        Class classType;
        private static final ParamType[] ksf;
        int length;
        int type;

        static {
        }

        private ParamType(String s, int v, int v1, int v2, Class class0) {
        }

        public static ParamType valueOf(String s) {
        }

        public static ParamType[] values() {
        }
    }

    private int id;
    private ParamType ksd;
    private static DataEyeSetTimeLapseParams kse;
    private int length;
    private Number value;

    static {
    }

    public DataEyeSetTimeLapseParams Mb(int v) {
    }

    public DataEyeSetTimeLapseParams Wwwwwwwwww(Number number0) {
    }

    public DataEyeSetTimeLapseParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamType dataEyeSetTimeLapseParams$ParamType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        byte b = 1;
        if(this.id != -1) {
            this._sendData = new byte[6];
            this._sendData[0] = (byte)this.id;
            this._sendData[1] = (byte)this.length;
            System.arraycopy(BytesUtil.O0000(this.value.floatValue()), 0, this._sendData, 2, 4);
            return;
        }
        this._sendData = new byte[this.ksd.length + 2];
        this._sendData[0] = (byte)this.ksd.type;
        this._sendData[1] = (byte)this.ksd.length;
        byte[] arr_b = new byte[this.ksd.length];
        if(this.ksd.classType == Integer.class) {
            arr_b = BytesUtil.getBytes(this.value.intValue());
        }
        else if(this.ksd.classType == Float.class) {
            arr_b = BytesUtil.O0000(this.value.floatValue());
        }
        else if(this.ksd.classType == Boolean.class) {
            arr_b = new byte[1];
            if(this.value.intValue() != 1) {
                b = 0;
            }
            arr_b[0] = b;
        }
        else if(this.ksd.classType == Double.class) {
            arr_b = BytesUtil.Sssssssss(this.value.doubleValue());
        }
        System.arraycopy(arr_b, 0, this._sendData, 2, this.ksd.length);
    }

    public static DataEyeSetTimeLapseParams getInstance() {
        DataEyeSetTimeLapseParams dataEyeSetTimeLapseParams0;
        Class class0 = DataEyeSetTimeLapseParams.class;
        synchronized(class0) {
            if(DataEyeSetTimeLapseParams.kse == null) {
                DataEyeSetTimeLapseParams.kse = new DataEyeSetTimeLapseParams();
            }
            dataEyeSetTimeLapseParams0 = DataEyeSetTimeLapseParams.kse;
        }
        return dataEyeSetTimeLapseParams0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.SINGLE.value();
        sendPack0.receiverId = 7;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.EYE.value();
        sendPack0.cmdId = CmdIdType.SetTimeLapseParams.value();
        sendPack0.iYL = 3000;
        sendPack0.repeatTimes = 1;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

