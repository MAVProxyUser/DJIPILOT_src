package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonGetPushLogInfoRequest extends DataBase implements DJIDataSyncListener {
    static class Holder {
        private static DataCommonGetPushLogInfoRequest INSTANCE;

        static {
        }

        static DataCommonGetPushLogInfoRequest access$000() {
        }
    }

    private String domain;
    private String ip;
    private String key;
    private String value;
    private int value_len;

    private DataCommonGetPushLogInfoRequest() {
    }

    DataCommonGetPushLogInfoRequest(dji.midware.data.model.P3.DataCommonGetPushLogInfoRequest.1 dataCommonGetPushLogInfoRequest$10) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCommonGetPushLogInfoRequest getInstance() {
    }

    public int getRetCode() {
    }

    public DataCommonGetPushLogInfoRequest setDomain(String s) {
    }

    public DataCommonGetPushLogInfoRequest setIp(String s) {
    }

    public DataCommonGetPushLogInfoRequest setKey(String s) {
    }

    public DataCommonGetPushLogInfoRequest setValue(String s) {
    }

    public DataCommonGetPushLogInfoRequest setValue_len(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    class dji.midware.data.model.P3.DataCommonGetPushLogInfoRequest.1 {
    }

}

