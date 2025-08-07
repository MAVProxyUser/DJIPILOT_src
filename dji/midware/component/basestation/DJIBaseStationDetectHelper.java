package dji.midware.component.basestation;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.midware.component.DJIComponentManager.BaseStationType;
import dji.midware.data.model.P3.DataRTKGetPushBaseStationConnectInfo;
import dji.midware.data.model.P3.DataSmartBatteryGetPushDynamicData;
import dji.midware.link.DJILinkType;
import dji.midware.util.DJIEventBusUtil;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIBaseStationDetectHelper {
    static class SingletonHolder {
        private static final DJIBaseStationDetectHelper kch;

        static {
        }

        static DJIBaseStationDetectHelper doj() {
        }
    }

    private static final String TAG;
    private Handler handler;
    private boolean isBaseStationConnected;
    private static final long kcc;
    private static final int kcd;
    private static final int kce;
    private long kcf;

    static {
        DJIBaseStationDetectHelper.TAG = DJIBaseStationDetectHelper.class.getSimpleName();
    }

    private DJIBaseStationDetectHelper() {
        this.kcf = 0L;
        this.isBaseStationConnected = false;
    }

    DJIBaseStationDetectHelper(dji.midware.component.basestation.DJIBaseStationDetectHelper.1 dJIBaseStationDetectHelper$10) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBaseStationDetectHelper dJIBaseStationDetectHelper0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBaseStationDetectHelper dJIBaseStationDetectHelper0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBaseStationDetectHelper dJIBaseStationDetectHelper0, boolean z) {
        dJIBaseStationDetectHelper0.isBaseStationConnected = z;
        return z;
    }

    public void destroy() {
    }

    public BaseStationType dmQ() {
    }

    private void doh() {
    }

    private boolean doi() {
    }

    public static final DJIBaseStationDetectHelper getInstance() {
        return SingletonHolder.doj();
    }

    public void init() {

        class dji.midware.component.basestation.DJIBaseStationDetectHelper.1 extends Handler {
            final DJIBaseStationDetectHelper kcg;

            dji.midware.component.basestation.DJIBaseStationDetectHelper.1(DJIBaseStationDetectHelper dJIBaseStationDetectHelper0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    public void onEvent3BackgroundThread(DataRTKGetPushBaseStationConnectInfo dataRTKGetPushBaseStationConnectInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
        if((dataSmartBatteryGetPushDynamicData0.isGetted()) && (dataSmartBatteryGetPushDynamicData0.isSentByBaseStation()) && (this.doi())) {
            this.kcf = System.currentTimeMillis();
            if(!this.handler.hasMessages(1)) {
                this.doh();
            }
            if(!this.isBaseStationConnected) {
                this.isBaseStationConnected = true;
                DJIEventBusUtil.getDefault().post(this);
            }
        }
    }

    public void onEvent3BackgroundThread(DJILinkType dJILinkType0) {
    }
}

