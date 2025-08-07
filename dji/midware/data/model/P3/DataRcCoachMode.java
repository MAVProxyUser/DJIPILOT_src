package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcCoachMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CoachMode extends Enum {
        public static final enum CoachMode DISABLE;
        public static final enum CoachMode ENABLE;
        public static final enum CoachMode UNACTIVE;
        private int _value;
        private static final CoachMode[] kCm;

        static {
            CoachMode.UNACTIVE = new CoachMode("UNACTIVE", 0, 0);
            CoachMode.DISABLE = new CoachMode("DISABLE", 1, 1);
            CoachMode.ENABLE = new CoachMode("ENABLE", 2, 2);
            CoachMode.kCm = new CoachMode[]{CoachMode.UNACTIVE, CoachMode.DISABLE, CoachMode.ENABLE};
        }

        private CoachMode(String s, int v, int v1) {
            super(s, v);
            this._value = 0;
            this._value = v1;
        }

        private boolean _equals(int v) {
        }

        public static CoachMode find(int v) {
            CoachMode[] arr_dataRcCoachMode$CoachMode = CoachMode.values();
            for(int v1 = 0; v1 < arr_dataRcCoachMode$CoachMode.length; ++v1) {
                CoachMode dataRcCoachMode$CoachMode0 = arr_dataRcCoachMode$CoachMode[v1];
                if(dataRcCoachMode$CoachMode0._equals(v)) {
                    return dataRcCoachMode$CoachMode0;
                }
            }
            return CoachMode.DISABLE;
        }

        public int value() {
        }

        public static CoachMode valueOf(String s) {
        }

        public static CoachMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OptMode extends Enum {
        public static final enum OptMode ACTIVE;
        public static final enum OptMode GET;
        public static final enum OptMode SET;
        private int _value;
        private static final OptMode[] kCn;

        static {
        }

        private OptMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static OptMode find(int v) {
        }

        public int value() {
        }

        public static OptMode valueOf(String s) {
        }

        public static OptMode[] values() {
        }
    }

    private static DataRcCoachMode kCi;
    private OptMode kCj;
    private CoachMode kCk;
    private byte[] kCl;

    static {
    }

    public DataRcCoachMode Sssssss(byte[] arr_b) {
    }

    public DataRcCoachMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoachMode dataRcCoachMode$CoachMode0) {
    }

    public DataRcCoachMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OptMode dataRcCoachMode$OptMode0) {
        this.kCj = dataRcCoachMode$OptMode0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public CoachMode dwC() {
    }

    public static DataRcCoachMode getInstance() {
        DataRcCoachMode dataRcCoachMode0;
        Class class0 = DataRcCoachMode.class;
        synchronized(class0) {
            if(DataRcCoachMode.kCi == null) {
                DataRcCoachMode.kCi = new DataRcCoachMode();
            }
            dataRcCoachMode0 = DataRcCoachMode.kCi;
        }
        return dataRcCoachMode0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

