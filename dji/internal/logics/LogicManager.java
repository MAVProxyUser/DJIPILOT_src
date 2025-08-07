package dji.internal.logics;

import dji.common.bus.LogicEventBus;
import dji.common.error.DJIError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.Data2100GetPushCheckStatus;
import dji.midware.data.model.P3.DataFlycGetPushCheckStatus;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.midware.data.model.P3.DataOsdGetPushChannalStatus;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.data.model.P3.DataWifiGetPushElecSignal;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class LogicManager {
    static class HOLDER {
        private static final LogicManager logicManager;

        static {
        }

        static LogicManager access$100() {
        }
    }

    public static final class SDKRegistrationEvent {
        private DJIError error;

        public SDKRegistrationEvent(DJIError dJIError0) {
        }

        public DJIError getError() {
        }
    }

    public static final class SensorShouldUpdateEvent {
    }

    final String[] SENSOR_CONFIG;
    private CompositeSubscription subscriptions;

    private LogicManager() {
        this.SENSOR_CONFIG = new String[]{"g_status.topology_verify.user_interface.imu_status_0", "g_status.topology_verify.user_interface.mag_status_0"};
        this.subscriptions = new CompositeSubscription();
        DJIEventBusUtil.register(this);
    }

    LogicManager(dji.internal.logics.LogicManager.1 logicManager$10) {
    }

    static Observable access$200(LogicManager logicManager0) {
    }

    public void addSubscription(Subscription subscription0) {
    }

    public void destroy() {
    }

    public static LogicManager getInstance() {
    }

    private Observable getSensorStatus() {
        return Observable.create(new OnSubscribe() {
            public void call(Subscriber subscriber0) {

                class dji.internal.logics.LogicManager.3.1 implements DJIDataCallBack {
                    final Subscriber val$subscriber;

                    dji.internal.logics.LogicManager.3.1(dji.internal.logics.LogicManager.3 logicManager$30, Subscriber subscriber0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                        if(!this.val$subscriber.isUnsubscribed()) {
                            this.val$subscriber.onNext(Boolean.valueOf(false));
                            this.val$subscriber.onCompleted();
                        }
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Subscriber)object0));
            }
        });
    }

    public void init() {

        class dji.internal.logics.LogicManager.1 implements Action1 {
            dji.internal.logics.LogicManager.1(LogicManager logicManager0) {
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.internal.logics.LogicManager.2 implements Func1 {
            dji.internal.logics.LogicManager.2(LogicManager logicManager0) {
            }

            public Observable call(ProductType productType0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    public void onEvent3BackgroundThread(ProductType productType0) {
    }

    public void onEvent3BackgroundThread(Data2100GetPushCheckStatus data2100GetPushCheckStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushCheckStatus dataFlycGetPushCheckStatus0) {
        LogicEventBus.getInstance().post(dataFlycGetPushCheckStatus0);
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushParams dataGimbalGetPushParams0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushChannalStatus dataOsdGetPushChannalStatus0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
    }

    public void onEvent3BackgroundThread(DataWifiGetPushElecSignal dataWifiGetPushElecSignal0) {
    }

    public void startBatteryLogic() {
    }

    public void startCompassLogic() {
    }

    public void startESCLogic() {
        ESCLogic.getInstance().init();
    }

    public void startFPVTipLogic() {
    }

    public void startGimbalLogic() {
        GimbalLogic.getInstance().init();
    }

    public void startIMULogic() {
        IMULogic.getInstance().init();
    }

    public void startRadioChannelQualityLogic() {
    }

    public void startVisionLogic() {
    }

    public void stopFPVTipLogic() {
    }
}

