package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataCenterRTKPushBaseStationStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BaseStationLocationState extends Enum {
        public static final enum BaseStationLocationState CONVERGENCE;
        public static final enum BaseStationLocationState MANUAL_INPUT;
        private static final BaseStationLocationState[] koB;
        private final int mValue;

        static {
        }

        private BaseStationLocationState(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static BaseStationLocationState find(int v) {
        }

        public int value() {
            return this.mValue;
        }

        public static BaseStationLocationState valueOf(String s) {
            return (BaseStationLocationState)Enum.valueOf(BaseStationLocationState.class, s);
        }

        public static BaseStationLocationState[] values() {
        }
    }

    private static DataCenterRTKPushBaseStationStatus koA;

    static {
    }

    public DataCenterRTKPushBaseStationStatus(boolean z) {
        this.isNeedPushLosed = z;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public BaseStationLocationState drA() {
        return BaseStationLocationState.find(((Integer)this.get(1, 1, Integer.class)).intValue());
    }

    public static DataCenterRTKPushBaseStationStatus getInstance() {
        if(DataCenterRTKPushBaseStationStatus.koA == null) {
            DataCenterRTKPushBaseStationStatus.koA = new DataCenterRTKPushBaseStationStatus(true);
        }
        return DataCenterRTKPushBaseStationStatus.koA;
    }
}

