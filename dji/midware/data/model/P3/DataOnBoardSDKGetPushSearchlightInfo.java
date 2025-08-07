package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOnBoardSDKGetPushSearchlightInfo extends DataBase {
    static class SingletonHolder {
        private static final DataOnBoardSDKGetPushSearchlightInfo instance;

        static {
        }

        static DataOnBoardSDKGetPushSearchlightInfo access$000() {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOnBoardSDKGetPushSearchlightInfo getInstance() {
        return SingletonHolder.access$000();
    }

    public int getSearchlightPower() {
    }

    public short getSearchlightTemperature() {
        return (short)(((Short)this.get(2, 2, Short.class)));
    }

    public boolean isSearchlightEnabled() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 1) == 1;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

