package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.params.P3.LiveViewTypeParam;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetGetLiveViewType extends DataBase implements DJIDataSyncListener {
    static class Holder {
        public static final DataCameraSetGetLiveViewType INSTANCE;

        static {
        }
    }

    private LiveViewTypeParam mParam;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCameraLiveViewType() {
    }

    public static DataCameraSetGetLiveViewType getInstance() {
    }

    public DataCameraSetGetLiveViewType setLiveViewTypeParam(LiveViewTypeParam liveViewTypeParam0) {
        this.mParam = liveViewTypeParam0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

