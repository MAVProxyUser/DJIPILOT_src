package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdSetSDRImageTransmMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SDRImageTransmMode extends Enum {
        public static final enum SDRImageTransmMode HD;
        public static final enum SDRImageTransmMode NONE;
        public static final enum SDRImageTransmMode SMOOTH;
        private int data;
        private static final SDRImageTransmMode[] kAd;

        static {
            SDRImageTransmMode.SMOOTH = new SDRImageTransmMode("SMOOTH", 0, 0);
            SDRImageTransmMode.HD = new SDRImageTransmMode("HD", 1, 1);
            SDRImageTransmMode.NONE = new SDRImageTransmMode("NONE", 2, 10);
            SDRImageTransmMode.kAd = new SDRImageTransmMode[]{SDRImageTransmMode.SMOOTH, SDRImageTransmMode.HD, SDRImageTransmMode.NONE};
        }

        private SDRImageTransmMode(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public static SDRImageTransmMode find(int v) {
            SDRImageTransmMode[] arr_dataOsdSetSDRImageTransmMode$SDRImageTransmMode = SDRImageTransmMode.values();
            for(int v1 = 0; v1 != arr_dataOsdSetSDRImageTransmMode$SDRImageTransmMode.length; ++v1) {
                if(v == arr_dataOsdSetSDRImageTransmMode$SDRImageTransmMode[v1].value()) {
                    return arr_dataOsdSetSDRImageTransmMode$SDRImageTransmMode[v1];
                }
            }
            return SDRImageTransmMode.NONE;
        }

        public int value() {
        }

        public static SDRImageTransmMode valueOf(String s) {
        }

        public static SDRImageTransmMode[] values() {
        }
    }

    private static DataOsdSetSDRImageTransmMode kAb;
    private SDRImageTransmMode kAc;

    static {
    }

    public DataOsdSetSDRImageTransmMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDRImageTransmMode dataOsdSetSDRImageTransmMode$SDRImageTransmMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdSetSDRImageTransmMode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

