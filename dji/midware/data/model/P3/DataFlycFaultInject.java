package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycFaultInject extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class INJECT_CMD extends Enum {
        public static final enum INJECT_CMD FIT_CMD_OPEN;
        public static final enum INJECT_CMD FIT_CMD_SEND;
        public static final enum INJECT_CMD FIT_CMD_STOP;
        private int data;
        private static final INJECT_CMD[] ktz;

        static {
        }

        private INJECT_CMD(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static INJECT_CMD find(int v) {
            INJECT_CMD dataFlycFaultInject$INJECT_CMD0 = INJECT_CMD.FIT_CMD_STOP;
            for(int v1 = 0; v1 < INJECT_CMD.values().length; ++v1) {
                if(INJECT_CMD.values()[v1]._equals(v)) {
                    return INJECT_CMD.values()[v1];
                }
            }
            return dataFlycFaultInject$INJECT_CMD0;
        }

        public int value() {
            return this.data;
        }

        public static INJECT_CMD valueOf(String s) {
        }

        public static INJECT_CMD[] values() {
            return (INJECT_CMD[])INJECT_CMD.ktz.clone();
        }
    }

    private static DataFlycFaultInject ktn;
    private INJECT_CMD kto;
    private int ktp;
    private int ktq;
    private int ktr;
    private int kts;
    private int ktt;
    private float ktu;
    private float ktv;
    private float ktw;
    private float ktx;
    private long kty;
    private int length;
    private long version;

    static {
    }

    public DataFlycFaultInject() {
        this.version = 1L;
        this.length = 0x20;
        this.kto = INJECT_CMD.FIT_CMD_STOP;
        this.ktp = 0;
        this.ktq = 0;
        this.ktr = 0;
        this.kts = 0;
        this.ktt = 0;
        this.ktu = 0.0f;
        this.ktv = 0.0f;
        this.ktw = 0.0f;
        this.ktx = 0.0f;
        this.kty = 0L;
    }

    public DataFlycFaultInject Mt(int v) {
        this.ktp = v;
        return this;
    }

    public DataFlycFaultInject Mu(int v) {
    }

    public DataFlycFaultInject Mv(int v) {
        this.ktr = v;
        return this;
    }

    public DataFlycFaultInject Mw(int v) {
    }

    public DataFlycFaultInject Mx(int v) {
    }

    public DataFlycFaultInject U(long v) {
    }

    public DataFlycFaultInject Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(INJECT_CMD dataFlycFaultInject$INJECT_CMD0) {
        this.kto = dataFlycFaultInject$INJECT_CMD0;
        return this;
    }

    public DataFlycFaultInject dc(float f) {
    }

    public DataFlycFaultInject dd(float f) {
        this.ktv = f;
        return this;
    }

    public DataFlycFaultInject de(float f) {
        this.ktw = f;
        return this;
    }

    public DataFlycFaultInject df(float f) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycFaultInject getInstance() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

