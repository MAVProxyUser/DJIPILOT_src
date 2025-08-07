package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataNarrowBandBaseInfoConfig extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdType extends Enum {
        public static final enum CmdType NARROW_BAND_SHIELD_UP_CMD;
        public static final enum CmdType NARROW_BAND_SLAVE_MASTER_PARAMS;
        public static final enum CmdType NARROW_BAND_STATUS;
        public static final enum CmdType OTHER;
        private final int data;
        private static final CmdType[] kxZ;

        static {
            CmdType.NARROW_BAND_SHIELD_UP_CMD = new CmdType("NARROW_BAND_SHIELD_UP_CMD", 0, 0x20);
            CmdType.NARROW_BAND_STATUS = new CmdType("NARROW_BAND_STATUS", 1, 33);
            CmdType.NARROW_BAND_SLAVE_MASTER_PARAMS = new CmdType("NARROW_BAND_SLAVE_MASTER_PARAMS", 2, 34);
            CmdType.OTHER = new CmdType("OTHER", 3, 100);
            CmdType.kxZ = new CmdType[]{CmdType.NARROW_BAND_SHIELD_UP_CMD, CmdType.NARROW_BAND_STATUS, CmdType.NARROW_BAND_SLAVE_MASTER_PARAMS, CmdType.OTHER};
        }

        private CmdType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static CmdType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static CmdType valueOf(String s) {
        }

        public static CmdType[] values() {
            return (CmdType[])CmdType.kxZ.clone();
        }
    }

    private static final int kxQ;
    private static final int kxR;
    private static final int kxS;
    private static DataNarrowBandBaseInfoConfig kxT;
    private CmdType kxU;
    private byte kxV;
    private byte[] kxW;
    private byte[] kxX;
    private int kxY;
    private byte mValue;

    static {
    }

    public DataNarrowBandBaseInfoConfig Wwwwwwwwwwww(byte b) {
    }

    public DataNarrowBandBaseInfoConfig Wwwwwwwwwwwww(byte b) {
    }

    public DataNarrowBandBaseInfoConfig Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdType dataNarrowBandBaseInfoConfig$CmdType0) {
    }

    public DataNarrowBandBaseInfoConfig Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, byte b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        if(this.kxU == CmdType.NARROW_BAND_SLAVE_MASTER_PARAMS) {
            this._sendData = new byte[this.kxV + 3];
            this._sendData[0] = (byte)this.kxU.value();
            this._sendData[1] = this.mValue;
            this._sendData[2] = this.kxV;
            System.arraycopy(this.kxW, 0, this._sendData, 3, ((int)this.kxV));
            return;
        }
        if(this.kxU == CmdType.NARROW_BAND_STATUS) {
            if((this.kxV & 0x40) != 0x40 && (this.kxV & 0x80) != 0x80) {
                this._sendData = new byte[3];
                this._sendData[0] = (byte)this.kxU.value();
                this._sendData[1] = this.mValue;
                this._sendData[2] = this.kxV;
                return;
            }
            this._sendData = new byte[this.kxY + 7];
            this._sendData[0] = (byte)this.kxU.value();
            this._sendData[1] = this.mValue;
            this._sendData[2] = this.kxV;
            byte[] arr_b = this.kxX;
            if(arr_b != null && arr_b.length >= 3) {
                System.arraycopy(arr_b, 0, this._sendData, 3, 3);
            }
            this._sendData[6] = (byte)this.kxY;
            byte[] arr_b1 = this.kxW;
            if(arr_b1 != null) {
                System.arraycopy(arr_b1, 0, this._sendData, 7, this.kxY);
                return;
            }
        }
        else if(CmdType.NARROW_BAND_SHIELD_UP_CMD == this.kxU) {
            this._sendData = new byte[2];
            this._sendData[0] = (byte)this.kxU.value();
            this._sendData[1] = this.mValue;
        }
    }

    public CmdType dvj() {
    }

    public boolean dvk() {
    }

    public boolean dvl() {
    }

    public boolean dvm() {
    }

    public boolean dvn() {
    }

    public boolean dvo() {
    }

    public int dvp() {
    }

    public String dvq() {
    }

    public String dvr() {
    }

    public String dvs() {
    }

    public static DataNarrowBandBaseInfoConfig getInstance() {
    }

    public int getValue() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void post() {
        super.post();
    }

    public DataNarrowBandBaseInfoConfig r(String s, String s1) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataNarrowBandBaseInfoConfig yg(String s) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdType.NARROW_BAND_SLAVE_MASTER_PARAMS);
        this.Wwwwwwwwwwwww(1);
        this.kxV = (byte)BytesUtil.os(s).length;
        this.kxW = BytesUtil.os(s);
        return this;
    }
}

