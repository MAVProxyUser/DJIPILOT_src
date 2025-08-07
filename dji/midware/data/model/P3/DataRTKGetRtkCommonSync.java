package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRTKGetRtkCommonSync extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Cmd_Type extends Enum {
        private static final Cmd_Type[] $VALUES;
        public static final enum Cmd_Type RTK_SOURCE;
        public static final enum Cmd_Type Unknown;
        private int value;

        static {
        }

        private Cmd_Type(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        static int access$000(Cmd_Type dataRTKGetRtkCommonSync$Cmd_Type0) {
        }

        public int value() {
        }

        public static Cmd_Type valueOf(String s) {
            return (Cmd_Type)Enum.valueOf(Cmd_Type.class, s);
        }

        public static Cmd_Type[] values() {
        }
    }

    private static final int DATA_HEAD_LEN;
    private int cmdType;
    private int[] data;
    private int data_len;
    private DeviceType receiver;
    private int receiverId;
    private int version;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCmdType() {
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public byte[] getData() {
    }

    public int getDataLength() {
    }

    public int getVersion() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public DataRTKGetRtkCommonSync setCmdType(Cmd_Type dataRTKGetRtkCommonSync$Cmd_Type0) {
        this.cmdType = Cmd_Type.access$000(dataRTKGetRtkCommonSync$Cmd_Type0);
        return this;
    }

    public DataRTKGetRtkCommonSync setData(int[] arr_v) {
    }

    public DataRTKGetRtkCommonSync setDataLen(int v) {
    }

    public DataRTKGetRtkCommonSync setReceiver(DeviceType deviceType0, int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

