package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.manager.P3.ServiceManager;

public class DataCenterPushBatteryBoxInfo extends DataBase implements Cloneable {
    public @interface BatteryBoxType {
        public static final int SLOT_NUM_12;

    }

    static class SingletonHolder {
        private static final DataCenterPushBatteryBoxInfo koz;

        static {
            SingletonHolder.koz = new DataCenterPushBatteryBoxInfo(null);
        }

        static DataCenterPushBatteryBoxInfo drz() {
        }
    }

    private final int koy;

    private DataCenterPushBatteryBoxInfo() {
    }

    DataCenterPushBatteryBoxInfo(dji.midware.data.model.P3.DataCenterPushBatteryBoxInfo.1 dataCenterPushBatteryBoxInfo$10) {
    }

    private int[] Lk(int v) {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int drr() {
    }

    public int drs() {
    }

    public int[] drt() {
    }

    public int[] dru() {
    }

    public int[] drv() {
    }

    public int[] drw() {
    }

    public int[] drx() {
    }

    public DataCenterPushBatteryBoxInfo dry() {
    }

    public static DataCenterPushBatteryBoxInfo getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public int getPushLoseDelayTime() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushLose() {
        this.isPushLosed = true;
        this.clear();
        if((this.isRegist) && (ServiceManager.getInstance().isConnected()) && !this.isRemoteModel) {
            this.post();
        }
    }

    class dji.midware.data.model.P3.DataCenterPushBatteryBoxInfo.1 {
    }

}

