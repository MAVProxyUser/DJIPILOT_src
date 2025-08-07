package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.params.P3.SdkKeyInfo;

public class DataRcGetPushSdkKeyInfo extends DataBase {
    static class Holder {
        public static final DataRcGetPushSdkKeyInfo INSTANCE;

        static {
        }
    }

    private DataRcGetPushSdkKeyInfo() {
    }

    DataRcGetPushSdkKeyInfo(dji.midware.data.model.P3.DataRcGetPushSdkKeyInfo.1 dataRcGetPushSdkKeyInfo$10) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private int getComponent() {
    }

    private int getFrom() {
    }

    private int getIndex() {
    }

    public static DataRcGetPushSdkKeyInfo getInstance() {
        return Holder.INSTANCE;
    }

    private int getParamKeyIndex() {
    }

    public SdkKeyInfo getSdkKeyInfo() {
    }

    private int getSubComponent() {
    }

    private int getSubIndex() {
    }

    private int getTo() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }

    private int mapData(int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    class dji.midware.data.model.P3.DataRcGetPushSdkKeyInfo.1 {
    }

}

