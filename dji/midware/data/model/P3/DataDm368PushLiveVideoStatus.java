package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataDm368PushLiveVideoStatus extends DataBase {
    static class Holder {
        private static DataDm368PushLiveVideoStatus kqf;

        static {
        }

        static DataDm368PushLiveVideoStatus dsT() {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dsN() {
        return ((short)(((Short)this.get(6, 1, Short.class)))) & 15;
    }

    public int dsO() {
        return ((short)(((Short)this.get(6, 1, Short.class)))) >> 4;
    }

    public boolean dsP() {
    }

    public CameraType dsQ() {
    }

    public int dsR() {
    }

    public int dsS() {
    }

    public CameraVideoStreamInfo getBackUpCameraVideoStream() {
    }

    public CameraVideoStreamInfo getFpvCameraVideoStream() {
    }

    public static DataDm368PushLiveVideoStatus getInstance() {
    }

    public CameraVideoStreamInfo getLeftGimbalCameraVideoStream() {
    }

    public CameraVideoStreamInfo getRightGimbalCameraVideoStream() {
    }
}

