package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataUpgradeSelfRequest extends DataBase implements DJIDataAsync2Listener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ControlCmd extends Enum {
        public static final enum ControlCmd DO;
        public static final enum ControlCmd OTHER;
        public static final enum ControlCmd UNDO;
        private int data;
        private static final ControlCmd[] kFV;

        static {
        }

        private ControlCmd(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ControlCmd find(int v) {
        }

        public int value() {
        }

        public static ControlCmd valueOf(String s) {
        }

        public static ControlCmd[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SelfState extends Enum {
        public static final enum SelfState CHECKING;
        public static final enum SelfState FINISH_CHECKING;
        public static final enum SelfState FORCE;
        public static final enum SelfState H22_FORCE;
        public static final enum SelfState NEED;
        public static final enum SelfState UNKNOWN;
        private static final SelfState[] kFW;
        private int value;

        static {
        }

        private SelfState(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public static SelfState find(int v) {
        }

        public static SelfState valueOf(String s) {
        }

        public static SelfState[] values() {
        }
    }

    private static DataUpgradeSelfRequest kFT;
    private ControlCmd kFU;

    static {
    }

    public DataUpgradeSelfRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlCmd dataUpgradeSelfRequest$ControlCmd0) {
    }

    public boolean anL() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public SelfState dxt() {
        return SelfState.find(((Integer)this.get(0, 1, Integer.class)).intValue());
    }

    public static DataUpgradeSelfRequest getInstance() {
    }

    public int getSenderDeviceId() {
    }

    public DeviceType getSenderDeviceType() {
    }

    public int getSeq() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

