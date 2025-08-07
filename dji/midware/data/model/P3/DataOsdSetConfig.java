package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdSetConfig extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class KEY extends Enum {
        public static final enum KEY BandWidthPercentage;
        public static final enum KEY Channel;
        public static final enum KEY FreqStep;
        public static final enum KEY Mcs;
        public static final enum KEY OTHER;
        public static final enum KEY SingleOrDouble;
        public static final enum KEY VideoSource;
        public static final enum KEY WorkingFreq;
        private int data;
        private static final KEY[] kzu;

        static {
        }

        private KEY(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static KEY find(int v) {
        }

        public int value() {
        }

        public static KEY valueOf(String s) {
        }

        public static KEY[] values() {
        }
    }

    private int kpW;
    private static DataOsdSetConfig kzn;
    private int kzo;
    private int kzp;
    private boolean kzq;
    private int kzr;
    private int kzs;
    private int kzt;
    private int receiverType;

    static {
    }

    public DataOsdSetConfig Illllllllllllllllll(int v, int v1, int v2) {
    }

    public DataOsdSetConfig Or(int v) {
    }

    public DataOsdSetConfig Os(int v) {
    }

    public DataOsdSetConfig Ot(int v) {
        this.receiverType = v;
        return this;
    }

    public DataOsdSetConfig Ou(int v) {
    }

    public DataOsdSetConfig Ov(int v) {
    }

    public DataOsdSetConfig Ow(int v) {
    }

    public DataOsdSetConfig Ox(int v) {
    }

    public DataOsdSetConfig Oy(int v) {
    }

    public DataOsdSetConfig cB(int v, int v1) {
    }

    public DataOsdSetConfig cC(int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdSetConfig getInstance() {
    }

    private void reset() {
        this.kzo = 0;
        this.kzp = 0;
        this.kzr = 0;
        this.kzs = 0;
        this.kzt = 0;
    }

    public DataOsdSetConfig sU(boolean z) {
    }

    public DataOsdSetConfig sV(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

