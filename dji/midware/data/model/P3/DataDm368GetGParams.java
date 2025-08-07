package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.HashMap;

public class DataDm368GetGParams extends DataBase implements DJIDataSyncListener {
    private CmdId cmdId;
    private static DataDm368GetGParams instance;
    private boolean isGetPhoneCharge;
    private boolean isLb2;
    private HashMap mDm368GHm;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int get720PFps() {
    }

    public int getChargingMode() {
    }

    public int getHDMIFormat() {
    }

    public static DataDm368GetGParams getInstance() {
    }

    public boolean getIsDisableUpgradeVoice() {
    }

    public boolean getIsDouble() {
    }

    public boolean getIsShowOsd() {
    }

    public int getOsdMarginBottom() {
    }

    public int getOsdMarginLeft() {
        return (int)(((Integer)this.get(29, 1, Integer.class)));
    }

    public int getOsdMarginRight() {
    }

    public int getOsdMarginTop() {
        return (int)(((Integer)this.get(26, 1, Integer.class)));
    }

    public int getOutputDevice() {
    }

    public boolean getOutputEnable() {
    }

    public int getOutputLocation() {
    }

    public int getOutputMode() {
    }

    public PhoneChargeConfig getPhoneChargeConfig() {
    }

    public int getSDIFormat() {
    }

    public boolean getUnit() {
    }

    public DataDm368GetGParams setGetPhoneCharge(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    public DataDm368GetGParams setType(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public int toInt(Object object0) {
    }
}

