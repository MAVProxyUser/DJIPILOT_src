package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSingleMoveTrackSelect extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MoveCtrlType extends Enum {
        public static final enum MoveCtrlType CONCERN;
        public static final enum MoveCtrlType MODIFY;
        public static final enum MoveCtrlType OTHER;
        private int data;
        private static final MoveCtrlType[] kFc;

        static {
            MoveCtrlType.CONCERN = new MoveCtrlType("CONCERN", 0, 0);
            MoveCtrlType.MODIFY = new MoveCtrlType("MODIFY", 1, 1);
            MoveCtrlType.OTHER = new MoveCtrlType("OTHER", 2, 8);
            MoveCtrlType.kFc = new MoveCtrlType[]{MoveCtrlType.CONCERN, MoveCtrlType.MODIFY, MoveCtrlType.OTHER};
        }

        private MoveCtrlType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static MoveCtrlType find(int v) {
        }

        public int value() {
        }

        public static MoveCtrlType valueOf(String s) {
        }

        public static MoveCtrlType[] values() {
        }
    }

    private float dyv;
    private float gUT;
    private MoveCtrlType kEZ;
    private float kFa;
    private float kFb;

    public DataSingleMoveTrackSelect O000000000(float f, float f1) {
        this.gUT = f;
        this.dyv = f1;
        return this;
    }

    public DataSingleMoveTrackSelect O0000000000(float f, float f1) {
    }

    public DataSingleMoveTrackSelect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveCtrlType dataSingleMoveTrackSelect$MoveCtrlType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

