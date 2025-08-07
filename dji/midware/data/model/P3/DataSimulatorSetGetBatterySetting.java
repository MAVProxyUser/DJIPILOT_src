package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorSetGetBatterySetting extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorSetGetBatterySetting instance;
    private int mCellNum;
    private int mCellVoltage;
    private int mCycleCnt;
    private int mDesignCapacity;
    private int mErrorCnt;
    private int mFlag;
    private int mInitialCapPer;
    private float mInitialTemperature;
    private float mInternalResistance;
    private int mManufactureDate;
    private int mSequenceNum;
    private float mStandbyCurrent;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorSetGetBatterySetting getInstance() {
    }

    public DataSimulatorSetGetBatterySetting setAckFlag(boolean z) {
    }

    public void setmCellNum(int v) {
    }

    public void setmCellVoltage(int v) {
    }

    public void setmCycleCnt(int v) {
        this.mCycleCnt = v;
    }

    public void setmDesignCapacity(int v) {
    }

    public void setmErrorCnt(int v) {
    }

    public void setmInitialCapPer(int v) {
    }

    public void setmInitialTemperature(float f) {
    }

    public void setmInternalResistance(float f) {
    }

    public void setmManufactureDate(int v) {
        this.mManufactureDate = v;
    }

    public void setmSequenceNum(int v) {
        this.mSequenceNum = v;
    }

    public void setmStandbyCurrent(float f) {
        this.mStandbyCurrent = f;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

