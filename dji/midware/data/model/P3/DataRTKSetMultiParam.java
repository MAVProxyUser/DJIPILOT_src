package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.nio.charset.Charset;

public class DataRTKSetMultiParam extends DataBase implements DJIDataSyncListener {
    class MGRtkParam {
        public static final int MODE;
        public static final int kBA;
        public static final int kBB;
        public static final int kBC;
        public static final int kBD;
        public static final int kBE;
        public static final int kBF;
        public static final int kBG;
        public static final int kBH;
        public static final int kBI;
        public static final int kBJ;
        public static final int kBK;
        public static final int kBL;
        public static final int kBM;
        public static final int kBN;
        public static final int kBO;
        public static final int kBP;
        public static final int kBQ;
        final DataRTKSetMultiParam kBR;
        public static final int kBz;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class RTKMode extends Enum {
        public static final enum RTKMode kBS;
        public static final enum RTKMode kBT;
        public static final enum RTKMode kBU;
        public static final enum RTKMode kBV;
        public static final enum RTKMode kBW;
        public static final enum RTKMode kBX;
        public static final enum RTKMode kBY;
        private static final RTKMode[] kBZ;
        private final int value;

        static {
        }

        private RTKMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static RTKMode find(int v) {
        }

        public int getValue() {
            return this.value;
        }

        public static RTKMode valueOf(String s) {
        }

        public static RTKMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class SDRPairingAction extends Enum {
        public static final enum SDRPairingAction kCa;
        public static final enum SDRPairingAction kCb;
        public static final enum SDRPairingAction kCc;
        private static final SDRPairingAction[] kCd;
        private final int value;

        static {
        }

        private SDRPairingAction(String s, int v, int v1) {
        }

        public int getValue() {
        }

        public static SDRPairingAction valueOf(String s) {
        }

        public static SDRPairingAction[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class SDRPairingState extends Enum {
        public static final enum SDRPairingState kCe;
        public static final enum SDRPairingState kCf;
        private static final SDRPairingState[] kCg;
        private final int value;

        static {
        }

        private SDRPairingState(String s, int v, int v1) {
        }

        public int getValue() {
            return this.value;
        }

        public static SDRPairingState valueOf(String s) {
        }

        public static SDRPairingState[] values() {
        }
    }

    private byte[] kBy;
    private int kyM;
    private int paramId;

    public DataRTKSetMultiParam Pa(int v) {
        this.paramId = 0;
        this.kyM = 1;
        this.kBy = new byte[]{((byte)v)};
        return this;
    }

    public DataRTKSetMultiParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDRPairingAction dataRTKSetMultiParam$SDRPairingAction0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getResult() {
    }

    public DataRTKSetMultiParam s(String s, String s1) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataRTKSetMultiParam t(String s, String s1) {
    }

    public DataRTKSetMultiParam u(String s, String s1) {
    }

    public DataRTKSetMultiParam yi(String s) {
    }

    public DataRTKSetMultiParam yj(String s) {
        this.paramId = 29;
        this.kBy = s.getBytes(Charset.forName("UTF-8"));
        this.kyM = 0x20;
        return this;
    }

    public DataRTKSetMultiParam yk(String s) {
        this.paramId = 30;
        this.kBy = s.getBytes(Charset.forName("UTF-8"));
        this.kyM = 0x20;
        return this;
    }

    public DataRTKSetMultiParam yl(String s) {
    }

    public DataRTKSetMultiParam ym(String s) {
    }

    public DataRTKSetMultiParam yn(String s) {
    }

    public DataRTKSetMultiParam yo(String s) {
        this.paramId = 34;
        this.kBy = s.getBytes(Charset.forName("UTF-8"));
        this.kyM = 0x20;
        return this;
    }

    public DataRTKSetMultiParam yp(String s) {
        this.paramId = 35;
        this.kBy = s.getBytes(Charset.forName("UTF-8"));
        this.kyM = 0x20;
        return this;
    }

    public DataRTKSetMultiParam yq(String s) {
    }
}

