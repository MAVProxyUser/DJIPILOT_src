package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataFlyc2SetLimitLiftedGoHomeHeight extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdType extends Enum {
        public static final enum CmdType GET_GO_HOME_HEIGHT;
        public static final enum CmdType SET_GO_HOME_HEIGHT;
        private static final CmdType[] ksS;
        byte value;

        static {
        }

        private CmdType(String s, int v, int v1) {
        }

        public byte getValue() {
        }

        public static CmdType valueOf(String s) {
        }

        public static CmdType[] values() {
        }
    }

    private int goHomeHeight;
    private CmdType ksR;

    public DataFlyc2SetLimitLiftedGoHomeHeight Mp(int v) {
    }

    public DataFlyc2SetLimitLiftedGoHomeHeight Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdType dataFlyc2SetLimitLiftedGoHomeHeight$CmdType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[3];
        this._sendData[0] = BytesUtil.getByte(this.ksR.getValue());
        System.arraycopy(BytesUtil.Rr(this.goHomeHeight), 0, this._sendData, 1, 2);
    }

    public boolean dtN() {
    }

    public int getGoHomeHeight() {
        return (int)(((Integer)this.get(1, 2, Integer.class)));
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

