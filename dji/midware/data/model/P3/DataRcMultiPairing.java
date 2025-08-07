package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdRc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcMultiPairing extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PairAction extends Enum {
        public static final enum PairAction ENTER_PAIRING;
        public static final enum PairAction EXIT_PAIRING;
        public static final enum PairAction GET_CP_STATE;
        public static final enum PairAction GET_PAIR_STATE;
        public static final enum PairAction UNKNOWN;
        private static final PairAction[] kCu;
        private int value;

        static {
        }

        private PairAction(String s, int v, int v1) {
        }

        private boolean equals(int v) {
        }

        public static PairAction find(int v) {
            PairAction[] arr_dataRcMultiPairing$PairAction = PairAction.values();
            for(int v1 = 0; v1 < arr_dataRcMultiPairing$PairAction.length; ++v1) {
                PairAction dataRcMultiPairing$PairAction0 = arr_dataRcMultiPairing$PairAction[v1];
                if(dataRcMultiPairing$PairAction0.equals(v)) {
                    return dataRcMultiPairing$PairAction0;
                }
            }
            return PairAction.UNKNOWN;
        }

        public int value() {
            return this.value;
        }

        public static PairAction valueOf(String s) {
            return (PairAction)Enum.valueOf(PairAction.class, s);
        }

        public static PairAction[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PairMode extends Enum {
        public static final enum PairMode AGRICULTURE;
        public static final enum PairMode OTHER;
        private static final PairMode[] kCv;
        private int value;

        static {
        }

        private PairMode(String s, int v, int v1) {
        }

        private boolean equals(int v) {
            return this.value == v;
        }

        public static PairMode find(int v) {
        }

        public int value() {
        }

        public static PairMode valueOf(String s) {
        }

        public static PairMode[] values() {
            return (PairMode[])PairMode.kCv.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PairState extends Enum {
        public static final enum PairState PAIRED;
        public static final enum PairState PAIRING;
        public static final enum PairState UNKNOWN;
        public static final enum PairState UNPAIRED;
        private static final PairState[] kCw;
        private int value;

        static {
            PairState.UNPAIRED = new PairState("UNPAIRED", 0, 0);
            PairState.PAIRING = new PairState("PAIRING", 1, 1);
            PairState.PAIRED = new PairState("PAIRED", 2, 2);
            PairState.UNKNOWN = new PairState("UNKNOWN", 3, 0xFF);
            PairState.kCw = new PairState[]{PairState.UNPAIRED, PairState.PAIRING, PairState.PAIRED, PairState.UNKNOWN};
        }

        private PairState(String s, int v, int v1) {
        }

        private boolean equals(int v) {
            return this.value == v;
        }

        public static PairState find(int v) {
        }

        public int value() {
        }

        public static PairState valueOf(String s) {
        }

        public static PairState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PairTarget extends Enum {
        public static final enum PairTarget AIRCRAFT;
        public static final enum PairTarget BS;
        public static final enum PairTarget GS;
        public static final enum PairTarget UNKONWN;
        private static final PairTarget[] kCx;
        private int value;

        static {
        }

        private PairTarget(String s, int v, int v1) {
        }

        private boolean equals(int v) {
            return this.value == v;
        }

        public static PairTarget find(int v) {
        }

        public int value() {
        }

        public static PairTarget valueOf(String s) {
        }

        public static PairTarget[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SDRPairState extends Enum {
        public static final enum SDRPairState AMT;
        public static final enum SDRPairState ERROR;
        public static final enum SDRPairState LOST;
        public static final enum SDRPairState PAIRED;
        public static final enum SDRPairState PAIRING;
        public static final enum SDRPairState UNKNOWN;
        public static final enum SDRPairState UNPAIRED;
        private static final SDRPairState[] kCy;
        private int value;

        static {
        }

        private SDRPairState(String s, int v, int v1) {
        }

        private boolean equals(int v) {
        }

        public static SDRPairState find(int v) {
        }

        public int value() {
        }

        public static SDRPairState valueOf(String s) {
            return (SDRPairState)Enum.valueOf(SDRPairState.class, s);
        }

        public static SDRPairState[] values() {
        }
    }

    private int cMw;
    private PairAction kCr;
    private PairMode kCs;
    private PairTarget kCt;

    public DataRcMultiPairing Pd(int v) {
        if(v > 9) {
            return this.dwF();
        }
        this.cMw = v * 16 - 1;
        return this;
    }

    public DataRcMultiPairing Pe(int v) {
        this.cMw = v;
        return this;
    }

    public DataRcMultiPairing Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PairAction dataRcMultiPairing$PairAction0) {
        this.kCr = dataRcMultiPairing$PairAction0;
        return this;
    }

    public DataRcMultiPairing Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PairMode dataRcMultiPairing$PairMode0) {
    }

    public DataRcMultiPairing Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PairTarget dataRcMultiPairing$PairTarget0) {
        this.kCt = dataRcMultiPairing$PairTarget0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataRcMultiPairing dwF() {
    }

    public PairState dwG() {
    }

    public SDRPairState dwH() {
        return SDRPairState.find(((Integer)this.get(1, 1, Integer.class)).intValue());
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.OSD.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.RC.value();
        sendPack0.cmdId = CmdIdType.MultiRcPairing.value();
        sendPack0.iYL = 3000;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

