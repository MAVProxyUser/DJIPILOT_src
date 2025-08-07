package dji.midware.data.model.litchis;

import dji.midware.data.config.litchis.DataConfig.CmdId;
import dji.midware.data.config.litchis.DataConfig.CmdType;
import dji.midware.data.packages.litchis.FileSendPack;
import dji.midware.util.BytesUtil;

public class DataRequestAbort extends DataAppRequest {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AbortReason extends Enum {
        public static final enum AbortReason Error;
        public static final enum AbortReason Force;
        public static final enum AbortReason ReadFail;
        public static final enum AbortReason Seek;
        public static final enum AbortReason SizeErr;
        public static final enum AbortReason UNDEFINED;
        private int data;
        private static final AbortReason[] kHV;

        static {
            AbortReason.Error = new AbortReason("Error", 0, 0);
            AbortReason.Force = new AbortReason("Force", 1, 1);
            AbortReason.SizeErr = new AbortReason("SizeErr", 2, 2);
            AbortReason.ReadFail = new AbortReason("ReadFail", 3, 3);
            AbortReason.Seek = new AbortReason("Seek", 4, 4);
            AbortReason.UNDEFINED = new AbortReason("UNDEFINED", 5, 100);
            AbortReason.kHV = new AbortReason[]{AbortReason.Error, AbortReason.Force, AbortReason.SizeErr, AbortReason.ReadFail, AbortReason.Seek, AbortReason.UNDEFINED};
        }

        private AbortReason(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static AbortReason find(int v) {
            AbortReason dataRequestAbort$AbortReason0 = AbortReason.UNDEFINED;
            for(int v1 = 0; v1 < AbortReason.values().length; ++v1) {
                if(AbortReason.values()[v1]._equals(v)) {
                    return AbortReason.values()[v1];
                }
            }
            return dataRequestAbort$AbortReason0;
        }

        public int value() {
            return this.data;
        }

        public static AbortReason valueOf(String s) {
        }

        public static AbortReason[] values() {
        }
    }

    private static DataRequestAbort kHS;
    private CmdId kHT;
    private AbortReason kHU;

    static {
    }

    public DataRequestAbort Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbortReason dataRequestAbort$AbortReason0) {
        this.kHU = dataRequestAbort$AbortReason0;
        return this;
    }

    public DataRequestAbort Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId dataConfig$CmdId0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        FileSendPack fileSendPack0 = new FileSendPack();
        fileSendPack0.cmdId = this.kHT.value();
        fileSendPack0.cmdType = CmdType.ABORT.value();
        AbortReason dataRequestAbort$AbortReason0 = this.kHU;
        if(dataRequestAbort$AbortReason0 != null) {
            fileSendPack0.data = new byte[4];
            System.arraycopy(BytesUtil.getBytes(dataRequestAbort$AbortReason0.value()), 0, fileSendPack0.data, 0, 4);
            this.kHU = AbortReason.Force;
        }
        fileSendPack0.dyq();
        this._sendData = fileSendPack0.buffer;
    }

    public static DataRequestAbort getInstance() {
    }
}

