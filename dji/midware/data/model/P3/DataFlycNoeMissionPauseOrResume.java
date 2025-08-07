package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycNoeMissionPauseOrResume extends DataBase implements DJIDataSyncListener {
    private boolean isPause;
    private static DataFlycNoeMissionPauseOrResume ktC;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataFlycNoeMissionPauseOrResume dud() {
    }

    public DataFlycNoeMissionPauseOrResume due() {
        this.isPause = false;
        return this;
    }

    public static DataFlycNoeMissionPauseOrResume getInstance() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

