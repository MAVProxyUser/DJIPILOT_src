package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSetUpgradeParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Action extends Enum {
        public static final enum Action COMPATIBLE_CHECK;
        private static final Action[] kEg;
        byte[] value;

        static {
        }

        private Action(String s, int v, byte[] arr_b) {
        }

        public byte[] value() {
            return this.value;
        }

        public static Action valueOf(String s) {
        }

        public static Action[] values() {
        }
    }

    private Action kEf;

    public DataSetUpgradeParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action dataSetUpgradeParams$Action0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

