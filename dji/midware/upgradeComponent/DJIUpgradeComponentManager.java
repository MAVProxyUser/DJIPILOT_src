package dji.midware.upgradeComponent;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataCommonGetDeviceInfo;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.BackgroundLooper;
import dji.midware.util.DJIEventBusUtil;
import java.util.Locale;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIUpgradeComponentManager {
    interface ModelTypeCallback {
        void onCompleted();
    }

    static class SingletonHolder {
        private static final DJIUpgradeComponentManager llX;

        static {
        }

        static DJIUpgradeComponentManager dHF() {
        }
    }

    private static final String TAG;
    private DataCommonGetVersion jan;
    private DataCommonGetDeviceInfo jao;
    private DJIUpgradeModelType llN;
    private DJIUpgradeModelType llO;
    private DJIUpgradeComponent llP;
    private static final int llQ;
    private static final int llR;
    private static final int llS;
    private Runnable llT;

    private DJIUpgradeComponentManager() {
    }

    DJIUpgradeComponentManager(dji.midware.upgradeComponent.DJIUpgradeComponentManager.1 dJIUpgradeComponentManager$10) {
    }

    public static void LOGD(String s, String s1) {
    }

    static DJIUpgradeModelType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeComponentManager dJIUpgradeComponentManager0) {
    }

    static DataCommonGetDeviceInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeComponentManager dJIUpgradeComponentManager0) {
    }

    static DJIUpgradeModelType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeComponentManager dJIUpgradeComponentManager0) {
        return dJIUpgradeComponentManager0.llN;
    }

    static DJIUpgradeModelType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeComponentManager dJIUpgradeComponentManager0, DJIUpgradeModelType dJIUpgradeModelType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ModelTypeCallback dJIUpgradeComponentManager$ModelTypeCallback0) {
        DJIUpgradeComponentManager.LOGD("DJIUpgradeComponentManager", "Drone Model Type: serviceManager is remote OK? " + ServiceManager.getInstance().isRemoteOK());
        if(!ServiceManager.getInstance().isRemoteOK()) {
            if(dJIUpgradeComponentManager$ModelTypeCallback0 != null) {
                dJIUpgradeComponentManager$ModelTypeCallback0.onCompleted();
            }
            return;
        }
        this.jao.setReceiveType(DeviceType.DM368);
        this.jao.setReceiveId(1);
        this.jao.start(new DJIDataCallBack(dJIUpgradeComponentManager$ModelTypeCallback0) {
            final DJIUpgradeComponentManager llU;
            final ModelTypeCallback llW;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = DJIUpgradeComponentManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.llU).getInfo().toLowerCase(Locale.ENGLISH);
                DJIUpgradeComponentManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeComponentManager.getInstance(), DJIUpgradeModelType.getDJIUpgradeModelTypeFromDroneInfo(s));
                DJIUpgradeComponentManager.LOGD("DJIUpgradeComponentManager", "Get droneModelType success:info:" + s + "-name:" + DJIUpgradeComponentManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.llU).name());
                ModelTypeCallback dJIUpgradeComponentManager$ModelTypeCallback0 = this.llW;
                if(dJIUpgradeComponentManager$ModelTypeCallback0 != null) {
                    dJIUpgradeComponentManager$ModelTypeCallback0.onCompleted();
                }
            }
        }, 1000, 20);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeComponentManager dJIUpgradeComponentManager0) {
    }

    static DJIUpgradeModelType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeComponentManager dJIUpgradeComponentManager0, DJIUpgradeModelType dJIUpgradeModelType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ModelTypeCallback dJIUpgradeComponentManager$ModelTypeCallback0) {

        class dji.midware.upgradeComponent.DJIUpgradeComponentManager.3 implements DJIDataCallBack {
            final DJIUpgradeComponentManager llU;
            final ModelTypeCallback llW;

            dji.midware.upgradeComponent.DJIUpgradeComponentManager.3(DJIUpgradeComponentManager dJIUpgradeComponentManager0, ModelTypeCallback dJIUpgradeComponentManager$ModelTypeCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeComponentManager dJIUpgradeComponentManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeComponentManager dJIUpgradeComponentManager0, ModelTypeCallback dJIUpgradeComponentManager$ModelTypeCallback0) {
    }

    public DJIUpgradeComponent dHC() {
    }

    private void dHD() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ModelTypeCallback() {
            final DJIUpgradeComponentManager llU;

            {
                DJIUpgradeComponentManager.this = dJIUpgradeComponentManager0;
                super();
            }

            @Override  // dji.midware.upgradeComponent.DJIUpgradeComponentManager$ModelTypeCallback
            public void onCompleted() {

                class dji.midware.upgradeComponent.DJIUpgradeComponentManager.2.1 implements ModelTypeCallback {
                    final dji.midware.upgradeComponent.DJIUpgradeComponentManager.2 llV;

                    dji.midware.upgradeComponent.DJIUpgradeComponentManager.2.1(dji.midware.upgradeComponent.DJIUpgradeComponentManager.2 dJIUpgradeComponentManager$20) {
                    }

                    @Override  // dji.midware.upgradeComponent.DJIUpgradeComponentManager$ModelTypeCallback
                    public void onCompleted() {
                    }
                }

            }
        });
    }

    private void dHE() {
        DJIUpgradeComponent dJIUpgradeComponent0 = new DJIUpgradeComponent(this.llO, this.llN);
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("curUpgradeComponent rcModelType:");
        stringBuilder0.append(dJIUpgradeComponent0.dHB());
        stringBuilder0.append("--curUpgradeComponent droneModelType:");
        stringBuilder0.append(dJIUpgradeComponent0.dHA());
        stringBuilder0.append("--preUpgradeComponent rcModelType:");
        DJIUpgradeComponent dJIUpgradeComponent1 = this.llP;
        String s = "null";
        String s1 = dJIUpgradeComponent1 == null ? "null" : dJIUpgradeComponent1.dHB();
        stringBuilder0.append(s1);
        stringBuilder0.append("--preUpgradeComponent droneModelType:");
        DJIUpgradeComponent dJIUpgradeComponent2 = this.llP;
        if(dJIUpgradeComponent2 != null) {
            s = dJIUpgradeComponent2.dHA();
        }
        stringBuilder0.append(s);
        DJIUpgradeComponentManager.LOGD("DJIUpgradeComponentManager", stringBuilder0.toString());
        if(!dJIUpgradeComponent0.equals(this.llP)) {
            this.llP = dJIUpgradeComponent0;
            DJIEventBusUtil.getDefault().post(this.llP);
        }
    }

    public void destroy() {
        DJIEventBusUtil.fj(this);
        BackgroundLooper.Wwwwwwwwwwwwwwwwwwww(this.llT);
    }

    private void dof() {
    }

    public static final DJIUpgradeComponentManager getInstance() {
    }

    public void init() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
        this.dof();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
        this.dof();
    }

    class dji.midware.upgradeComponent.DJIUpgradeComponentManager.1 implements Runnable {
        final DJIUpgradeComponentManager llU;

        dji.midware.upgradeComponent.DJIUpgradeComponentManager.1(DJIUpgradeComponentManager dJIUpgradeComponentManager0) {
        }

        @Override
        public void run() {
        }
    }

}

