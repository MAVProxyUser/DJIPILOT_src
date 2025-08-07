package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.util.BytesUtil;

public class DataCommonPushFwAnalytics extends DataBase {
    static class SingletonHolder {
        private static final DataCommonPushFwAnalytics kpc;

        static {
            SingletonHolder.kpc = new DataCommonPushFwAnalytics();
        }

        static DataCommonPushFwAnalytics dsl() {
            return SingletonHolder.kpc;
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getData() {
        return BytesUtil.Wwwwww(this._recData, 2, this.getLength());
    }

    public static DataCommonPushFwAnalytics getInstance() {
    }

    public int getLength() {
        return (int)(((Integer)this.get(0, 2, Integer.class)));
    }
}

