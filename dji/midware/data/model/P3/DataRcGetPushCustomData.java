package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.params.P3.CustomDataInfo;

public class DataRcGetPushCustomData extends DataBase {
    static class Holder {
        public static final DataRcGetPushCustomData INSTANCE;

        static {
        }
    }

    private DataRcGetPushCustomData() {
    }

    DataRcGetPushCustomData(dji.midware.data.model.P3.DataRcGetPushCustomData.1 dataRcGetPushCustomData$10) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public CustomDataInfo getCustomDataInfo() {
    }

    private byte[] getData() {
    }

    private int getFrom() {
    }

    public static DataRcGetPushCustomData getInstance() {
        return Holder.INSTANCE;
    }

    private int getTo() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    private int mapData(int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    class dji.midware.data.model.P3.DataRcGetPushCustomData.1 {
    }

}

