package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;

public class DataCameraGetPushFovParam extends DJICameraDataBase {
    private static DataCameraGetPushFovParam instance;
    private float mFovH;
    private float mFovV;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getFovH() {
    }

    public float getFovV() {
    }

    public int getImageHeight() {
    }

    public int getImageHeight(int v) {
    }

    public int getImageRatio() {
    }

    public int getImageWidth() {
    }

    public int getImageWidth(int v) {
        return (int)(((Integer)this.get(0, 4, Integer.class, v)));
    }

    public static DataCameraGetPushFovParam getInstance() {
    }

    public int getLensFocalLength() {
        return this.getLensFocalLength(-1);
    }

    public int getLensFocalLength(int v) {
    }

    public boolean hasFovData() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }
}

