package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdDm368 extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType GetForesightShowed;
        public static final enum CmdIdType GetGParams;
        public static final enum CmdIdType GetParams;
        public static final enum CmdIdType GetPushStatus;
        public static final enum CmdIdType GetWifiCurCodeRate;
        public static final enum CmdIdType OnDemandIStatus;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType PushLiveVideoStatus;
        public static final enum CmdIdType PushVideoSourceStatus;
        public static final enum CmdIdType SendHeartBeat;
        public static final enum CmdIdType SetActiveTrackCamera;
        public static final enum CmdIdType SetActiveTrackCameraV2;
        public static final enum CmdIdType SetCurrentCamera;
        public static final enum CmdIdType SetForesightShowed;
        public static final enum CmdIdType SetGParams;
        public static final enum CmdIdType SetLiveVideoParams;
        public static final enum CmdIdType SetParams;
        public static final enum CmdIdType SetVideoCameras;
        public static final enum CmdIdType SetVideoChannelStream;
        public static final enum CmdIdType SetWifiCodeRate;
        public static final enum CmdIdType SubscribeLiveViewStatus;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private static CmdIdType[] kdc;
        private static final CmdIdType[] kdd;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
            return false;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
        }

        public static CmdIdType valueOf(String s) {
        }

        public static CmdIdType[] values() {
            return (CmdIdType[])CmdIdType.kdd.clone();
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
        return this.cr(v, v2);
    }

    public String cr(int v, int v1) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
    }
}

