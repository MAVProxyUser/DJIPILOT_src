package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetExpansionParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SubSetCmdId extends Enum {
        public static final enum SubSetCmdId CAM_FLIP;
        public static final enum SubSetCmdId CAM_HDR_VIDEO_LTC;
        public static final enum SubSetCmdId CAM_HDR_VIDEO_RATIO;
        public static final enum SubSetCmdId LIDAR_MODULE_CONF;
        public static final enum SubSetCmdId LIDAR_RANGE_CTRL;
        public static final enum SubSetCmdId NONE;
        private static final SubSetCmdId[] kkA;
        private int value;

        static {
        }

        private SubSetCmdId(String s, int v, int v1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubSetCmdId dataCameraSetExpansionParams$SubSetCmdId0) {
            return dataCameraSetExpansionParams$SubSetCmdId0.value;
        }

        private boolean _equals(int v) {
        }

        public static SubSetCmdId find(int v) {
        }

        public int value() {
        }

        public static SubSetCmdId valueOf(String s) {
        }

        public static SubSetCmdId[] values() {
            return (SubSetCmdId[])SubSetCmdId.kkA.clone();
        }
    }

    private static final int kkt;
    private int kku;
    private int kkv;
    protected int kkw;
    protected int[] kkx;
    protected int kky;
    private static DataCameraSetExpansionParams kkz;

    static {
    }

    public DataCameraSetExpansionParams JL(int v) {
    }

    public DataCameraSetExpansionParams JM(int v) {
    }

    public DataCameraSetExpansionParams Kkkkkkkkkkkkkkk(int[] arr_v) {
    }

    public DataCameraSetExpansionParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubSetCmdId dataCameraSetExpansionParams$SubSetCmdId0) {
        this.kkw = dataCameraSetExpansionParams$SubSetCmdId0.value();
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetExpansionParams getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

