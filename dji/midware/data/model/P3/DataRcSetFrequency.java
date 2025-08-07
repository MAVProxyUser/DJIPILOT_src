package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSetFrequency extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FreqCcode extends Enum {
        public static final enum FreqCcode Finish;
        public static final enum FreqCcode Idle;
        public static final enum FreqCcode OTHER;
        public static final enum FreqCcode Progress;
        private int data;
        private static final FreqCcode[] kDe;

        static {
        }

        private FreqCcode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FreqCcode find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static FreqCcode valueOf(String s) {
        }

        public static FreqCcode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FreqMode extends Enum {
        public static final enum FreqMode Cancel;
        public static final enum FreqMode Current;
        public static final enum FreqMode Enter;
        public static final enum FreqMode MasterEnter;
        public static final enum FreqMode OTHER;
        public static final enum FreqMode SlaveEnter;
        public static final enum FreqMode SubEnter;
        private int data;
        private static final FreqMode[] kDf;

        static {
        }

        private FreqMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FreqMode find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static FreqMode valueOf(String s) {
        }

        public static FreqMode[] values() {
        }
    }

    private static DataRcSetFrequency kDc;
    private FreqMode kDd;

    static {
    }

    public DataRcSetFrequency Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FreqMode dataRcSetFrequency$FreqMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public FreqCcode dwO() {
    }

    public static DataRcSetFrequency getInstance() {
        DataRcSetFrequency dataRcSetFrequency0;
        Class class0 = DataRcSetFrequency.class;
        synchronized(class0) {
            if(DataRcSetFrequency.kDc == null) {
                DataRcSetFrequency.kDc = new DataRcSetFrequency();
            }
            dataRcSetFrequency0 = DataRcSetFrequency.kDc;
        }
        return dataRcSetFrequency0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

