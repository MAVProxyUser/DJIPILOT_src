package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushSdrLteStatus extends DataBase {
    static class Holder {
        private static DataOsdGetPushSdrLteStatus INSTANCE;

        static {
        }

        static DataOsdGetPushSdrLteStatus access$000() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LinkType extends Enum {
        private static final LinkType[] $VALUES;
        public static final enum LinkType AUTO;
        public static final enum LinkType LTE;
        public static final enum LinkType SDR;

        static {
        }

        private LinkType(String s, int v) {
        }

        public static LinkType valueOf(String s) {
        }

        public static LinkType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NetLinkState extends Enum {
        private static final NetLinkState[] $VALUES;
        public static final enum NetLinkState CONNECTED;
        public static final enum NetLinkState PAIRED_NOT_CONNECT;
        public static final enum NetLinkState UNKNOWN;
        public static final enum NetLinkState UNPAIRED;
        public static final enum NetLinkState USING;
        int value;

        static {
        }

        private NetLinkState(String s, int v, int v1) {
        }

        public static NetLinkState find(int v) {
            NetLinkState dataOsdGetPushSdrLteStatus$NetLinkState0 = NetLinkState.UNKNOWN;
            NetLinkState[] arr_dataOsdGetPushSdrLteStatus$NetLinkState = NetLinkState.values();
            for(int v1 = 0; v1 < arr_dataOsdGetPushSdrLteStatus$NetLinkState.length; ++v1) {
                NetLinkState dataOsdGetPushSdrLteStatus$NetLinkState1 = arr_dataOsdGetPushSdrLteStatus$NetLinkState[v1];
                if(dataOsdGetPushSdrLteStatus$NetLinkState1.value == v) {
                    return dataOsdGetPushSdrLteStatus$NetLinkState1;
                }
            }
            return dataOsdGetPushSdrLteStatus$NetLinkState0;
        }

        public static NetLinkState valueOf(String s) {
        }

        public static NetLinkState[] values() {
        }
    }

    public static class P2PNetLinkStatus {
        private static final int LINK_TYPE_AUTO;
        private static final int LINK_TYPE_LTE;
        private static final int LINK_TYPE_SDR;
        private int mDroneType;
        private int mLTEBar;
        private NetLinkState mLTEStatus;
        private int mLinkType;
        private int mSDRBar;
        private NetLinkState mSDRStatus;

        public P2PNetLinkStatus(byte[] arr_b) {
        }

        public int getDroneType() {
        }

        public LinkType getLinkType() {
        }

        public int getLteBar() {
        }

        public NetLinkState getLteState() {
        }

        public int getSdrBar() {
        }

        public NetLinkState getSdrState() {
        }
    }

    private static final int LINK_STATUS_DATA_LEN;

    private P2PNetLinkStatus createLinkStatus(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public P2PNetLinkStatus getDrone2MasterRcLink() {
    }

    public P2PNetLinkStatus getDrone2RTKLink() {
    }

    public P2PNetLinkStatus getDrone2SlaveRcLink() {
        return !this.isGetted() || this._recData.length < 25 ? null : this.createLinkStatus(19);
    }

    public static DataOsdGetPushSdrLteStatus getInstance() {
    }

    public P2PNetLinkStatus getMasterRc2DroneLink() {
    }

    public P2PNetLinkStatus getRTK2DroneLink() {
    }

    public P2PNetLinkStatus getSlaveRc2DroneLink() {
        return !this.isGetted() || this._recData.length < 19 ? null : this.createLinkStatus(13);
    }
}

