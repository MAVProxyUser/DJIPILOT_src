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

public class DataCameraGetWhiteBalance extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ColorType extends Enum {
        private static final ColorType[] $VALUES;
        public static final enum ColorType OTHER;
        public static final enum ColorType T10000K;
        public static final enum ColorType T2000K;
        public static final enum ColorType T2500K;
        public static final enum ColorType T3000K;
        public static final enum ColorType T3500K;
        public static final enum ColorType T4000K;
        public static final enum ColorType T4500K;
        public static final enum ColorType T5000K;
        public static final enum ColorType T5500K;
        public static final enum ColorType T6000K;
        public static final enum ColorType T6500K;
        public static final enum ColorType T7000K;
        public static final enum ColorType T7500K;
        public static final enum ColorType T8000K;
        public static final enum ColorType T8500K;
        public static final enum ColorType T9000K;
        public static final enum ColorType T9500K;
        private int data;

        static {
        }

        private ColorType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ColorType find(int v) {
        }

        public int value() {
        }

        public static ColorType valueOf(String s) {
        }

        public static ColorType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        private static final Type[] $VALUES;
        public static final enum Type AUTO;
        public static final enum Type Cloudy;
        public static final enum Type Color;
        public static final enum Type Filament;
        public static final enum Type FineDay;
        public static final enum Type Fluorescent;
        public static final enum Type OTHER;
        public static final enum Type Water;
        private int data;

        static {
        }

        private Type(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static Type find(int v) {
        }

        public int value() {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private static DataCameraGetWhiteBalance instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public ColorType getColorType() {
    }

    public static DataCameraGetWhiteBalance getInstance() {
        DataCameraGetWhiteBalance dataCameraGetWhiteBalance0;
        Class class0 = DataCameraGetWhiteBalance.class;
        synchronized(class0) {
            if(DataCameraGetWhiteBalance.instance == null) {
                DataCameraGetWhiteBalance.instance = new DataCameraGetWhiteBalance();
            }
            dataCameraGetWhiteBalance0 = DataCameraGetWhiteBalance.instance;
        }
        return dataCameraGetWhiteBalance0;
    }

    public Type getType() {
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
        sendPack0.cmdId = CmdIdType.GetWhiteBalance.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

