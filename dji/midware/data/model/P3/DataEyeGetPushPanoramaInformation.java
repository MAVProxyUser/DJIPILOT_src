package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushPanoramaInformation extends DataBase {
    private static DataEyeGetPushPanoramaInformation instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getException() {
    }

    public int getIndex() {
    }

    public static DataEyeGetPushPanoramaInformation getInstance() {
        DataEyeGetPushPanoramaInformation dataEyeGetPushPanoramaInformation0;
        Class class0 = DataEyeGetPushPanoramaInformation.class;
        synchronized(class0) {
            if(DataEyeGetPushPanoramaInformation.instance == null) {
                DataEyeGetPushPanoramaInformation.instance = new DataEyeGetPushPanoramaInformation();
            }
            dataEyeGetPushPanoramaInformation0 = DataEyeGetPushPanoramaInformation.instance;
        }
        return dataEyeGetPushPanoramaInformation0;
    }

    public int getMode() {
    }

    public int getPhotoNeeded() {
    }

    public int getStatus() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

