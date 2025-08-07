package dji.midware.data.model.P3;

import dji.logic.album.manager.litchis.DJIFileType;
import dji.midware.data.manager.P3.DataBase;

public class DataCameraGetPushRecordingName extends DataBase {
    private static DataCameraGetPushRecordingName instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFileSource() {
    }

    public int getFileType() {
    }

    public int getIndex() {
    }

    public static DataCameraGetPushRecordingName getInstance() {
    }

    public long getSize() {
        return (long)(((Long)this.get(5, 8, Long.class)));
    }

    public int getSourceCamera() {
        return (int)(((Integer)this.get(37, 1, Integer.class)));
    }

    public int getSubIndex() {
    }

    public long getTime() {
        return (long)(((Long)this.get(13, 4, Long.class)));
    }

    public DJIFileType getType() {
    }
}

