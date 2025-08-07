package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataCameraGetCaptureRecordingStreams extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetCaptureRecordingStreams instance;
    private int requestType;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetCaptureRecordingStreams getInstance() {
    }

    public List getOriginalStreams() {
    }

    public int getRequestedCurrentScreen() {
    }

    public int getRequestedStreamCount() {
    }

    public DataCameraGetCaptureRecordingStreams setRequestType(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

