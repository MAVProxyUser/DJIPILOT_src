package dji.midware.data.model.P3;

import dji.logic.album.manager.litchis.DJIFileType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.Date;

public class DataCameraGetSpecialFileParams extends DataBase implements DJIDataSyncListener {
    private int index;
    private static DataCameraGetSpecialFileParams instance;
    private int subIndex;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public Date getCreateDate() {
    }

    public long getCreateTimestamp() {
    }

    public int getFileSize() {
    }

    public DJIFileType getFileType() {
    }

    public static DataCameraGetSpecialFileParams getInstance() {
    }

    public long getOrgCreateTimestamp() {
        return (long)(((int)(((Integer)this.get(10, 4, Integer.class)))));
    }

    public int getSubImageNum() {
    }

    public Date parseTime(long v) {
    }

    public DataCameraGetSpecialFileParams setIndex(int v) {
    }

    public DataCameraGetSpecialFileParams setSubindex(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

