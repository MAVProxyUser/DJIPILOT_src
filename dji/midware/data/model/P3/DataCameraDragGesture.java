package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataCameraDragGesture extends DataBase implements DJIDataAsync2Listener {
    private static DataCameraDragGesture instance;
    private int x;
    private int y;

    static {
    }

    public DataCameraDragGesture() {
        this.x = 0;
        this.y = 0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraDragGesture getInstance() {
    }

    public DataCameraDragGesture setX(int v) {
    }

    public DataCameraDragGesture setY(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

