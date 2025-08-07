package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;

public class DataCameraGetSuperResolutionStateInfo extends DJICameraDataBase {
    private static DataCameraGetSuperResolutionStateInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCaptureMatrixColumnNum() {
    }

    public int getCaptureMatrixRowNum() {
        return (short)(((Short)this.get(36, 1, Short.class)));
    }

    public int getCaptureRemainingTime() {
    }

    public static DataCameraGetSuperResolutionStateInfo getInstance() {
    }

    public float getMaxLeftTopPointX() {
    }

    public float getMaxLeftTopPointY() {
    }

    public float getMaxRightBottomX() {
    }

    public float getMaxRightBottomY() {
        return (float)(((Float)this.get(0x1F, 4, Float.class)));
    }

    public int getProgress() {
        return (short)(((Short)this.get(40, 1, Short.class)));
    }

    public float getRealLeftTopPointX() {
    }

    public float getRealLeftTopPointY() {
    }

    public float getRealRightBottomX() {
        return (float)(((Float)this.get(11, 4, Float.class)));
    }

    public float getRealRightBottomY() {
    }

    public int getSessionId() {
    }

    public int getStatus() {
    }

    public int getStorageOverFlow() {
    }

    public int getWideCapturedCount() {
    }

    public int getWideTotalCount() {
        return (int)(((Integer)this.get(0x2F, 2, Integer.class)));
    }

    public int getZoomCapturedCount() {
    }

    public int getZoomTotalCount() {
    }
}

