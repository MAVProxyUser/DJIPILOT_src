package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;

public class DataCameraGetPushExpansionParams extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SubGetCmdId extends Enum {
        private static final SubGetCmdId[] $VALUES;
        public static final enum SubGetCmdId LASER_SERVICE;
        public static final enum SubGetCmdId LAST_STREAM_SOURCE;
        public static final enum SubGetCmdId LIDAR_RANGE_INFO;
        public static final enum SubGetCmdId NONE;
        public static final enum SubGetCmdId VISIBLE_EXPO_INFO;
        public static final enum SubGetCmdId ZOOM_FOV;
        private int value;

        static {
        }

        private SubGetCmdId(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static SubGetCmdId find(int v) {
            SubGetCmdId dataCameraGetPushExpansionParams$SubGetCmdId0 = SubGetCmdId.NONE;
            for(int v1 = 0; v1 < SubGetCmdId.values().length; ++v1) {
                if(SubGetCmdId.values()[v1]._equals(v)) {
                    return SubGetCmdId.values()[v1];
                }
            }
            return dataCameraGetPushExpansionParams$SubGetCmdId0;
        }

        public int value() {
            return this.value;
        }

        public static SubGetCmdId valueOf(String s) {
        }

        public static SubGetCmdId[] values() {
        }
    }

    private static DataCameraGetPushExpansionParams instance;

    static {
    }

    private void dispatchPushRecvPack(Pack pack0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetPushExpansionParams getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    class dji.midware.data.model.P3.DataCameraGetPushExpansionParams.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataCameraGetPushExpansionParams$SubGetCmdId;

        static {
        }
    }

}

