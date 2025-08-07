package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataWhiteListRequestLicense extends DataBase implements DJIDataSyncListener {
    private static final int HEADER_LENGTH;
    private int kGq;
    private static DataWhiteListRequestLicense kGr;
    private static final int kGs;
    private static final int kGt;
    private static final int kGu;
    private static final int kGv;
    private static final int kGw;
    private static final int kGx;
    private static final int kGy;
    private static final int kGz;

    public DataWhiteListRequestLicense() {
        this.kGq = -1;
    }

    public DataWhiteListRequestLicense Qd(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.kGq;
    }

    public byte[] dxA() {
    }

    public byte[] dxB() {
    }

    public byte[] dxC() {
    }

    public byte[] dxD() {
    }

    public List dxE() {
    }

    public float dxF() {
        return ((float)(((int)(((Integer)this.get(40, 4, Integer.class)))))) * 1.0f / 1000000.0f;
    }

    public float dxG() {
    }

    public int dxH() {
    }

    public int dxI() {
    }

    public int dxJ() {
    }

    public int dxK() {
    }

    public int[] dxL() {
    }

    public float[][] dxM() {
    }

    public int dxz() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public byte[] getData() {
    }

    public static DataWhiteListRequestLicense getInstance() {
        DataWhiteListRequestLicense dataWhiteListRequestLicense0;
        Class class0 = DataWhiteListRequestLicense.class;
        synchronized(class0) {
            if(DataWhiteListRequestLicense.kGr == null) {
                DataWhiteListRequestLicense.kGr = new DataWhiteListRequestLicense();
            }
            dataWhiteListRequestLicense0 = DataWhiteListRequestLicense.kGr;
        }
        return dataWhiteListRequestLicense0;
    }

    public int getLevel() {
    }

    public int getLicenseId() {
    }

    public int getResult() {
    }

    public int getType() {
    }

    public boolean isEnable() {
    }

    public boolean isValid() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

