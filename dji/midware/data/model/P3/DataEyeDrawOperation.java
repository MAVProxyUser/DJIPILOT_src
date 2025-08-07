package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeDrawOperation extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OperateCmd extends Enum {
        public static final enum OperateCmd OTHER;
        public static final enum OperateCmd PAUSE;
        public static final enum OperateCmd PREPARE;
        public static final enum OperateCmd RESUME;
        public static final enum OperateCmd START;
        public static final enum OperateCmd STOP;
        public static final enum OperateCmd UNPREPARE;
        private final int data;
        private static final OperateCmd[] kqN;

        static {
        }

        private OperateCmd(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static OperateCmd find(int v) {
            OperateCmd dataEyeDrawOperation$OperateCmd0 = OperateCmd.START;
            OperateCmd[] arr_dataEyeDrawOperation$OperateCmd = OperateCmd.values();
            for(int v1 = 0; v1 < arr_dataEyeDrawOperation$OperateCmd.length; ++v1) {
                OperateCmd dataEyeDrawOperation$OperateCmd1 = arr_dataEyeDrawOperation$OperateCmd[v1];
                if(dataEyeDrawOperation$OperateCmd1._equals(v)) {
                    return dataEyeDrawOperation$OperateCmd1;
                }
            }
            return dataEyeDrawOperation$OperateCmd0;
        }

        public int value() {
        }

        public static OperateCmd valueOf(String s) {
        }

        public static OperateCmd[] values() {
            return (OperateCmd[])OperateCmd.kqN.clone();
        }
    }

    private static DataEyeDrawOperation kqL;
    private OperateCmd kqM;
    private int mRepeatTime;

    static {
    }

    public DataEyeDrawOperation LS(int v) {
    }

    public DataEyeDrawOperation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OperateCmd dataEyeDrawOperation$OperateCmd0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.kqM.value();
    }

    public static DataEyeDrawOperation getInstance() {
        DataEyeDrawOperation dataEyeDrawOperation0;
        Class class0 = DataEyeDrawOperation.class;
        synchronized(class0) {
            if(DataEyeDrawOperation.kqL == null) {
                DataEyeDrawOperation.kqL = new DataEyeDrawOperation();
            }
            dataEyeDrawOperation0 = DataEyeDrawOperation.kqL;
        }
        return dataEyeDrawOperation0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

