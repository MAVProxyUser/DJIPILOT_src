package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycEIDSwitch extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EIDSwitchAction extends Enum {
        public static final enum EIDSwitchAction DISABLE_SWITCH;
        public static final enum EIDSwitchAction ENABLE__SWITCH;
        public static final enum EIDSwitchAction GET_STATE;
        public static final enum EIDSwitchAction UNKNOWN;
        private int data;
        private static EIDSwitchAction[] kth;
        private static final EIDSwitchAction[] kti;

        static {
            EIDSwitchAction.DISABLE_SWITCH = new EIDSwitchAction("DISABLE_SWITCH", 0, 0);
            EIDSwitchAction.ENABLE__SWITCH = new EIDSwitchAction("ENABLE__SWITCH", 1, 1);
            EIDSwitchAction.GET_STATE = new EIDSwitchAction("GET_STATE", 2, 2);
            EIDSwitchAction.UNKNOWN = new EIDSwitchAction("UNKNOWN", 3, 0xFF);
            EIDSwitchAction.kti = new EIDSwitchAction[]{EIDSwitchAction.DISABLE_SWITCH, EIDSwitchAction.ENABLE__SWITCH, EIDSwitchAction.GET_STATE, EIDSwitchAction.UNKNOWN};
        }

        private EIDSwitchAction(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static EIDSwitchAction find(int v) {
        }

        public static EIDSwitchAction[] getValues() {
        }

        public int value() {
        }

        public static EIDSwitchAction valueOf(String s) {
        }

        public static EIDSwitchAction[] values() {
        }
    }

    private EIDSwitchAction ktg;

    public DataFlycEIDSwitch Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EIDSwitchAction dataFlycEIDSwitch$EIDSwitchAction0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean duc() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

