package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSetPOIAction extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ActionType extends Enum {
        public static final enum ActionType ESTIMATE;
        public static final enum ActionType PAUSE;
        public static final enum ActionType RESUME;
        public static final enum ActionType STOP;
        public static final enum ActionType UNKNOWN;
        int data;
        private static final ActionType[] kru;

        static {
        }

        private ActionType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ActionType find(int v) {
            ActionType dataEyeSetPOIAction$ActionType0 = ActionType.UNKNOWN;
            ActionType[] arr_dataEyeSetPOIAction$ActionType = ActionType.values();
            for(int v1 = 0; v1 < arr_dataEyeSetPOIAction$ActionType.length; ++v1) {
                ActionType dataEyeSetPOIAction$ActionType1 = arr_dataEyeSetPOIAction$ActionType[v1];
                if(dataEyeSetPOIAction$ActionType1._equals(v)) {
                    return dataEyeSetPOIAction$ActionType1;
                }
            }
            return dataEyeSetPOIAction$ActionType0;
        }

        public int value() {
        }

        public static ActionType valueOf(String s) {
        }

        public static ActionType[] values() {
        }
    }

    private int cmdId;
    private static DataEyeSetPOIAction krt;

    static {
    }

    public DataEyeSetPOIAction LT(int v) {
    }

    public DataEyeSetPOIAction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionType dataEyeSetPOIAction$ActionType0) {
        this.cmdId = dataEyeSetPOIAction$ActionType0.data;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.cmdId;
    }

    public static DataEyeSetPOIAction getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

