package dji.midware.data.manager.packplugin.record;

import com.google.protobuf.ByteString;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.packages.P3.Pack;
import dji.midware.interfaces.CmdIdInterface;
import java.util.Set;

public class DJIPackRecordPlugin {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PackType4Plugin extends Enum {
        public static final enum PackType4Plugin ACK;
        public static final enum PackType4Plugin PUSH;
        public static final enum PackType4Plugin SEND;
        public static final enum PackType4Plugin UNKNOWN;
        private int data;
        private static PackType4Plugin[] khH;
        private static final PackType4Plugin[] khI;

        static {
            PackType4Plugin.PUSH = new PackType4Plugin("PUSH", 0, 0);
            PackType4Plugin.ACK = new PackType4Plugin("ACK", 1, 1);
            PackType4Plugin.SEND = new PackType4Plugin("SEND", 2, 2);
            PackType4Plugin.UNKNOWN = new PackType4Plugin("UNKNOWN", 3, 0xFF);
            PackType4Plugin.khI = new PackType4Plugin[]{PackType4Plugin.PUSH, PackType4Plugin.ACK, PackType4Plugin.SEND, PackType4Plugin.UNKNOWN};
            PackType4Plugin.khH = PackType4Plugin.values();
        }

        private PackType4Plugin(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        private boolean _equals(int v) {
        }

        public static PackType4Plugin find(int v) {
        }

        public int value() {
        }

        public static PackType4Plugin valueOf(String s) {
        }

        public static PackType4Plugin[] values() {
        }
    }

    private static final String eAU;
    private static DJIPackRecordPlugin khC;
    private static final boolean khD;
    private DJIPackRecordSaveEngine khE;
    private Set khF;
    private Set khG;

    static {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdSet cmdSet0, CmdIdInterface cmdIdInterface0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pack pack0, PackType4Plugin dJIPackRecordPlugin$PackType4Plugin0) {
        if(dJIPackRecordPlugin$PackType4Plugin0 == PackType4Plugin.PUSH && (this.khF.contains(Integer.valueOf(this.ct(pack0.cmdSet, pack0.cmdId))))) {
            return;
        }
        if((dJIPackRecordPlugin$PackType4Plugin0 == PackType4Plugin.SEND || dJIPackRecordPlugin$PackType4Plugin0 == PackType4Plugin.ACK) && (this.khG.contains(Integer.valueOf(this.ct(pack0.cmdSet, pack0.cmdId))))) {
            return;
        }
        Builder cmdPackPlugin$DJIV1Pack4Save$Builder0 = DJIV1Pack4Save.newBuilder();
        cmdPackPlugin$DJIV1Pack4Save$Builder0.IR(pack0.cmdSet).IS(pack0.cmdId).IT(pack0.senderType).IU(pack0.senderId).IW(pack0.seq).IV(dJIPackRecordPlugin$PackType4Plugin0.value()).P(System.currentTimeMillis());
        if(pack0.data != null) {
            cmdPackPlugin$DJIV1Pack4Save$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString.copyFrom(pack0.data));
        }
        DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0 = cmdPackPlugin$DJIV1Pack4Save$Builder0.dpZ();
        this.khE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cmdPackPlugin$DJIV1Pack4Save0);
    }

    private int ct(int v, int v1) {
        return v * 0x101 + v1;
    }

    private void dqk() {
    }

    public static DJIPackRecordPlugin getInstance() {
    }

    public void onDestroy() {
    }
}

