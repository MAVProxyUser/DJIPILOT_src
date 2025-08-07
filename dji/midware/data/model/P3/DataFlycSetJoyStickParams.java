package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataFlycSetJoyStickParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlycMode extends Enum {
        public static final enum FlycMode A;
        public static final enum FlycMode F;
        public static final enum FlycMode OTHER;
        public static final enum FlycMode P;
        private int data;
        private static final FlycMode[] kvv;

        static {
        }

        private FlycMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FlycMode find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static FlycMode valueOf(String s) {
            return (FlycMode)Enum.valueOf(FlycMode.class, s);
        }

        public static FlycMode[] values() {
        }
    }

    private static DataFlycSetJoyStickParams kva;
    private boolean kvb;
    private boolean kvc;
    private boolean kvd;
    private int kve;
    private int kvf;
    private int kvg;
    private int kvh;
    private int kvi;
    private int kvj;
    private int kvk;
    private int kvl;
    private byte kvm;
    private boolean kvn;
    private int kvo;
    private int kvp;
    private int kvq;
    private int kvr;
    private int kvt;
    private int kvu;
    private int shutter;
    private int symbol;

    static {
    }

    public DataFlycSetJoyStickParams(boolean z) {
    }

    public DataFlycSetJoyStickParams Kkkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2, int v3) {
    }

    public DataFlycSetJoyStickParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMode dataFlycSetJoyStickParams$FlycMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private byte[] duu() {
    }

    public int duv() {
    }

    public int duw() {
    }

    public int dux() {
    }

    public int duy() {
        if(this._recData != null) {
            byte[] arr_b = new byte[2];
            arr_b[0] = (byte)((this._recData[5] & 0xFF) >>> 1);
            arr_b[0] = (byte)(arr_b[0] | (this._recData[6] & 0xFF) << 7);
            arr_b[1] = (byte)((this._recData[6] & 0xFF) >>> 1);
            arr_b[1] = (byte)(arr_b[1] & 7);
            return BytesUtil.Llllllllllll(arr_b);
        }
        return 0x400;
    }

    public int duz() {
        return this._recData == null ? -1 : this._recData[12] >> 2 & 3;
    }

    public byte[] getDataForRecord() {
        return this._sendData;
    }

    public static DataFlycSetJoyStickParams getInstance() {
    }

    public void start() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

