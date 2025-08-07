package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;
import java.util.List;

public class DataWhiteListNewSetLicenseEnabled extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LicenseOpCode extends Enum {
        public static final enum LicenseOpCode CLOSE;
        public static final enum LicenseOpCode OPEN;
        public static final enum LicenseOpCode OTHER;
        public static final enum LicenseOpCode QUERY;
        private int data;
        private static final LicenseOpCode[] kGp;

        static {
        }

        private LicenseOpCode(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static LicenseOpCode find(int v) {
        }

        public int value() {
        }

        public static LicenseOpCode valueOf(String s) {
        }

        public static LicenseOpCode[] values() {
        }
    }

    private int jBt;
    private static DataWhiteListNewSetLicenseEnabled kGl;
    private boolean kGm;
    private LicenseOpCode kGn;
    private List kGo;
    private int mRepeatTime;

    public DataWhiteListNewSetLicenseEnabled Qb(int v) {
    }

    public DataWhiteListNewSetLicenseEnabled Qc(int v) {
    }

    public DataWhiteListNewSetLicenseEnabled Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseOpCode dataWhiteListNewSetLicenseEnabled$LicenseOpCode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[7];
        this._sendData[0] = 0;
        System.arraycopy(BytesUtil.getBytes(this.jBt), 0, this._sendData, 1, 4);
        this._sendData[5] = (byte)this.kGn.value();
        if(this.kGm) {
            this._sendData[6] = 1;
            return;
        }
        this._sendData[6] = 0;
    }

    private int dxx() {
    }

    public List dxy() {
    }

    public static DataWhiteListNewSetLicenseEnabled getInstance() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataWhiteListNewSetLicenseEnabled uh(boolean z) {
    }
}

