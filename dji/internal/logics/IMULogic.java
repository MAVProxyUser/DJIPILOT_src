package dji.internal.logics;

import dji.common.bus.LogicEventBus;
import dji.midware.data.model.P3.DataFlycGetPushCheckStatus;
import dji.thirdparty.rx.schedulers.Schedulers;

public class IMULogic {
    static final class HOLDER {
        private static IMULogic instance;

        static {
            HOLDER.instance = new IMULogic(null);
        }

        static IMULogic access$100() {
        }
    }

    public static final class IMUEvent {
        private Message message;

        public IMUEvent(Message message0) {
        }

        public Message getMessage() {
        }
    }

    private volatile Message previousMessage;
    private int previousValue;

    private IMULogic() {
        this.previousMessage = null;
        LogicManager.getInstance().addSubscription(LogicEventBus.getInstance().register(SensorShouldUpdateEvent.class, DataFlycGetPushCheckStatus.class).subscribeOn(Schedulers.computation()).subscribe(new -..Lambda.IMULogic.up0WyrdhlWolIcdocGKVlC56UKo(this)));
    }

    IMULogic(dji.internal.logics.IMULogic.1 iMULogic$10) {
    }

    public static IMULogic getInstance() {
    }

    public void init() {
    }

    public void lambda$new$0$IMULogic(Object object0) {
    }

    private void updateSensor() {
    }

    class dji.internal.logics.IMULogic.1 {
    }

}

