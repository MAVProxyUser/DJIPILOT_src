package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataDm368SetParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DM368CmdId extends Enum {
        public static final enum DM368CmdId BandwidthPercentage;
        public static final enum DM368CmdId DisableLiveStream;
        public static final enum DM368CmdId EncodeMode;
        public static final enum DM368CmdId OTHER;
        public static final enum DM368CmdId RevertImage;
        public static final enum DM368CmdId SetEncodeFormat;
        public static final enum DM368CmdId SetTransmissionMode;
        private int data;
        private static final DM368CmdId[] kqD;

        static {
            DM368CmdId.DisableLiveStream = new DM368CmdId("DisableLiveStream", 0, 1);
            DM368CmdId.SetEncodeFormat = new DM368CmdId("SetEncodeFormat", 1, 2);
            DM368CmdId.SetTransmissionMode = new DM368CmdId("SetTransmissionMode", 2, 3);
            DM368CmdId.EncodeMode = new DM368CmdId("EncodeMode", 3, 6);
            DM368CmdId.BandwidthPercentage = new DM368CmdId("BandwidthPercentage", 4, 7);
            DM368CmdId.RevertImage = new DM368CmdId("RevertImage", 5, 9);
            DM368CmdId.OTHER = new DM368CmdId("OTHER", 6, 100);
            DM368CmdId.kqD = new DM368CmdId[]{DM368CmdId.DisableLiveStream, DM368CmdId.SetEncodeFormat, DM368CmdId.SetTransmissionMode, DM368CmdId.EncodeMode, DM368CmdId.BandwidthPercentage, DM368CmdId.RevertImage, DM368CmdId.OTHER};
        }

        private DM368CmdId(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DM368CmdId find(int v) {
        }

        public int value() {
        }

        public static DM368CmdId valueOf(String s) {
        }

        public static DM368CmdId[] values() {
        }
    }

    private DM368CmdId cmdId;
    private int value;

    public DataDm368SetParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DM368CmdId dataDm368SetParams$DM368CmdId0, int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

