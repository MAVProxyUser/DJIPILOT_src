package dji.midware.component.battery;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.model.P3.DataSmartBatteryGetStaticData.SmartBatteryType;
import dji.midware.data.model.P3.DataSmartBatteryGetStaticData;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.link.DJILinkDaemonService;
import dji.midware.link.DJILinkType;
import dji.midware.util.DJIEventBusUtil;
import dji.midware.util.RepeatDataBase;

public class DJIBatteryDetectHelper {
    static class SingletonHolder {
        private static final DJIBatteryDetectHelper kcl;

        static {
        }

        static DJIBatteryDetectHelper doo() {
        }
    }

    private static final String TAG;
    private DataSmartBatteryGetStaticData kci;

    static {
    }

    private DJIBatteryDetectHelper() {
    }

    DJIBatteryDetectHelper(dji.midware.component.battery.DJIBatteryDetectHelper.1 dJIBatteryDetectHelper$10) {
    }

    static DataSmartBatteryGetStaticData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBatteryDetectHelper dJIBatteryDetectHelper0, DataSmartBatteryGetStaticData dataSmartBatteryGetStaticData0) {
        dJIBatteryDetectHelper0.kci = dataSmartBatteryGetStaticData0;
        return dataSmartBatteryGetStaticData0;
    }

    static String access$300() {
    }

    public void destroy() {
        DJIEventBusUtil.fj(this);
    }

    public DataSmartBatteryGetStaticData dok() {
    }

    public SmartBatteryType dol() {
        return this.kci == null ? null : SmartBatteryType.find(((Integer)this.kci.get(40, 1, Integer.class)).intValue());
    }

    private void dom() {
        if(this.kci == null) {
            DataSmartBatteryGetStaticData dataSmartBatteryGetStaticData0 = new DataSmartBatteryGetStaticData();
            dataSmartBatteryGetStaticData0.setIndex(0);
            new RepeatDataBase(dataSmartBatteryGetStaticData0, 6, 500, new DJIDataCallBack(dataSmartBatteryGetStaticData0) {
                final DataSmartBatteryGetStaticData kcj;
                final DJIBatteryDetectHelper kck;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                    DJIBatteryDetectHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kck, this.kcj);
                    DJIEventBusUtil.getDefault().post(this.kck);
                }
            }).start();
        }
    }

    private void don() {
        if(this.kci != null) {
            this.kci = null;
            DJIEventBusUtil.getDefault().post(this);
        }
    }

    public static final DJIBatteryDetectHelper getInstance() {
        return SingletonHolder.doo();
    }

    public void init() {
        DJIEventBusUtil.register(this);
        if(DJILinkDaemonService.getInstance().dyH() == DJILinkType.NON) {
            this.onEvent3BackgroundThread(DataCameraEvent.ConnectLose);
            return;
        }
        this.onEvent3BackgroundThread(DataCameraEvent.ConnectOK);
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }
}

