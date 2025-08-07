package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGetPushFloatHintMsgFromPayload extends DataBase {
    private static DataGetPushFloatHintMsgFromPayload instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getData() {
    }

    public int getDataLength() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public static DataGetPushFloatHintMsgFromPayload getInstance() {
        DataGetPushFloatHintMsgFromPayload dataGetPushFloatHintMsgFromPayload0;
        Class class0 = DataGetPushFloatHintMsgFromPayload.class;
        synchronized(class0) {
            if(DataGetPushFloatHintMsgFromPayload.instance == null) {
                DataGetPushFloatHintMsgFromPayload.instance = new DataGetPushFloatHintMsgFromPayload();
            }
            dataGetPushFloatHintMsgFromPayload0 = DataGetPushFloatHintMsgFromPayload.instance;
        }
        return dataGetPushFloatHintMsgFromPayload0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

