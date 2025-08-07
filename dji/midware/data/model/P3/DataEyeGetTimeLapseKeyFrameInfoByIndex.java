package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeGetTimeLapseKeyFrameInfoByIndex extends DataBase implements DJIDataSyncListener {
    private long mIndex;
    private static DataEyeGetTimeLapseKeyFrameInfoByIndex sInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getAltitude() {
    }

    public float getGimbalPitch() {
    }

    public float getGimbalRoll() {
    }

    public float getGimbalYaw() {
    }

    public float getHeight() {
    }

    public long getIndex() {
    }

    public static DataEyeGetTimeLapseKeyFrameInfoByIndex getInstance() {
        DataEyeGetTimeLapseKeyFrameInfoByIndex dataEyeGetTimeLapseKeyFrameInfoByIndex0;
        Class class0 = DataEyeGetTimeLapseKeyFrameInfoByIndex.class;
        synchronized(class0) {
            if(DataEyeGetTimeLapseKeyFrameInfoByIndex.sInstance == null) {
                DataEyeGetTimeLapseKeyFrameInfoByIndex.sInstance = new DataEyeGetTimeLapseKeyFrameInfoByIndex();
            }
            dataEyeGetTimeLapseKeyFrameInfoByIndex0 = DataEyeGetTimeLapseKeyFrameInfoByIndex.sInstance;
        }
        return dataEyeGetTimeLapseKeyFrameInfoByIndex0;
    }

    public Double getLatitude() {
    }

    public double getLongitude() {
    }

    public byte[] getReceiverData() {
    }

    public int getReturnType() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public float getX() {
    }

    public float getY() {
        return (float)(((Float)this.get(13, 4, Float.class)));
    }

    public float getZ() {
    }

    public DataEyeGetTimeLapseKeyFrameInfoByIndex setIndex(long v) {
        this.mIndex = v;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

