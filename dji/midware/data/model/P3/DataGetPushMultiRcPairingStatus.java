package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGetPushMultiRcPairingStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BaseStationPairingState extends Enum {
        private static final BaseStationPairingState[] $VALUES;
        public static final enum BaseStationPairingState CONNECTED;
        public static final enum BaseStationPairingState IN_USE;
        public static final enum BaseStationPairingState PAIRED_WITHOUT_CONNECTION;
        public static final enum BaseStationPairingState UNKNOWN;
        public static final enum BaseStationPairingState UNPAIRED;
        private int value;

        static {
        }

        private BaseStationPairingState(String s, int v, int v1) {
        }

        private boolean equals(int v) {
        }

        public static BaseStationPairingState find(int v) {
        }

        public int value() {
        }

        public static BaseStationPairingState valueOf(String s) {
            return (BaseStationPairingState)Enum.valueOf(BaseStationPairingState.class, s);
        }

        public static BaseStationPairingState[] values() {
        }
    }

    private static DataGetPushMultiRcPairingStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public PairState getAircraftPairingStatus() {
    }

    public BaseStationPairingState getBaseStationLTEPairingState() {
    }

    public BaseStationPairingState getBaseStationSDRPairingState() {
    }

    public int getBaseStationSignalQuality() {
    }

    public static DataGetPushMultiRcPairingStatus getInstance() {
        DataGetPushMultiRcPairingStatus dataGetPushMultiRcPairingStatus0;
        Class class0 = DataGetPushMultiRcPairingStatus.class;
        synchronized(class0) {
            if(DataGetPushMultiRcPairingStatus.instance == null) {
                DataGetPushMultiRcPairingStatus.instance = new DataGetPushMultiRcPairingStatus();
            }
            dataGetPushMultiRcPairingStatus0 = DataGetPushMultiRcPairingStatus.instance;
        }
        return dataGetPushMultiRcPairingStatus0;
    }

    public int getRcIndex() {
    }

    public boolean isUsingGroundSystem() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

