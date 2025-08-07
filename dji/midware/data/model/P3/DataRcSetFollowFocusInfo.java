package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;

public class DataRcSetFollowFocusInfo extends DataBase {
    private final String TAG;
    private static DataRcSetFollowFocusInfo kCZ;
    private int kDa;
    private int kDb;

    static {
    }

    public DataRcSetFollowFocusInfo Pj(int v) {
    }

    public DataRcSetFollowFocusInfo Pk(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcSetFollowFocusInfo getInstance() {
        DataRcSetFollowFocusInfo dataRcSetFollowFocusInfo0;
        Class class0 = DataRcSetFollowFocusInfo.class;
        synchronized(class0) {
            if(DataRcSetFollowFocusInfo.kCZ == null) {
                DataRcSetFollowFocusInfo.kCZ = new DataRcSetFollowFocusInfo();
            }
            dataRcSetFollowFocusInfo0 = DataRcSetFollowFocusInfo.kCZ;
        }
        return dataRcSetFollowFocusInfo0;
    }

    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

