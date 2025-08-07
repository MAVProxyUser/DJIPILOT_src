package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class DataEyePushSmartTrackStatePush extends DJICommonDataBase {
    private static DataEyePushSmartTrackStatePush kqW;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dtm() {
    }

    public int dtn() {
    }

    public int getControlMode() {
        return ((int)(((Integer)this.get(4, 1, Integer.class)))) & 7;
    }

    public int getDesiredCircleRadius() {
    }

    public int getDesiredCircleVelocity() {
        return (int)(((Integer)this.get(28, 4, Integer.class)));
    }

    public static DataEyePushSmartTrackStatePush getInstance() {
        DataEyePushSmartTrackStatePush dataEyePushSmartTrackStatePush0;
        Class class0 = DataEyePushSmartTrackStatePush.class;
        synchronized(class0) {
            if(DataEyePushSmartTrackStatePush.kqW == null) {
                DataEyePushSmartTrackStatePush.kqW = new DataEyePushSmartTrackStatePush();
            }
            dataEyePushSmartTrackStatePush0 = DataEyePushSmartTrackStatePush.kqW;
        }
        return dataEyePushSmartTrackStatePush0;
    }

    public int getMaxCircleRadius() {
    }

    public int getMaxCircleVelocity() {
    }

    public int getMaxEquivalentFocalLength() {
    }

    public int getMinCircleRadius() {
    }

    public int getMinEquivalentFocalLength() {
    }

    public int getSubMode() {
    }

    public int getVersion() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isControllingDrone() {
    }

    public boolean isControllingPayload0() {
    }

    public boolean isControllingPayload1() {
    }

    public boolean isControllingPayload2() {
        return ((int)(((Integer)this.get(7, 1, Integer.class)))) != 0;
    }

    public boolean isHandlingCommand() {
    }
}

