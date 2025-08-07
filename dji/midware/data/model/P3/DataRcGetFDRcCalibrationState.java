package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetFDRcCalibrationState extends DataBase implements DJIDataSyncListener {
    private static DataRcGetFDRcCalibrationState instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getASegmentFilledUpState() {
    }

    public int getBSegmentFilledUpState() {
    }

    public int getCSegmentFilledUpState() {
    }

    public int getDSegmentFilledUpState() {
        return (int)(((Integer)this.get(13, 4, Integer.class)));
    }

    public int getESegmentFilledUpState() {
    }

    public int getFSegmentFilledUpState() {
        return (int)(((Integer)this.get(21, 4, Integer.class)));
    }

    public int getGSegmentFilledUpState() {
    }

    public int getHSegmentFilledUpState() {
    }

    public static DataRcGetFDRcCalibrationState getInstance() {
    }

    public int getSegmentNumber() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

