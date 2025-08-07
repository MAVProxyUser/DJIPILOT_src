package dji.internal.geo;

import dji.common.bus.LogicEventBus;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.thirdparty.rx.functions.Action1;
import java.util.concurrent.atomic.AtomicBoolean;

public class GeoDatabaseUpdateLogic {
    public static class BasicDatabaseSignatureVerificationEvent {
        private final boolean isSuccessful;

        public BasicDatabaseSignatureVerificationEvent(boolean z) {
        }

        static boolean access$200(BasicDatabaseSignatureVerificationEvent geoDatabaseUpdateLogic$BasicDatabaseSignatureVerificationEvent0) {
        }

        public boolean isSuccessful() {
        }
    }

    public static class DatabaseUpdateLogicEvent {
        private final boolean shouldUpdateBasicDB;
        private final boolean shouldUpdatePreciseDB;

        DatabaseUpdateLogicEvent(boolean z, boolean z1) {
        }

        public boolean shouldUpdateBasicDB() {
            return this.shouldUpdateBasicDB;
        }

        public boolean shouldUpdatePreciseDB() {
        }
    }

    static class LazyHolder {
        private static final GeoDatabaseUpdateLogic INSTANCE;

        static {
        }

        static GeoDatabaseUpdateLogic access$100() {
        }
    }

    private AtomicBoolean isOnline;

    private GeoDatabaseUpdateLogic() {
    }

    GeoDatabaseUpdateLogic(dji.internal.geo.GeoDatabaseUpdateLogic.1 geoDatabaseUpdateLogic$10) {
    }

    static void access$300(GeoDatabaseUpdateLogic geoDatabaseUpdateLogic0, boolean z, boolean z1) {
    }

    public void destroy() {
    }

    public static GeoDatabaseUpdateLogic getInstance() {
    }

    public void init() {

        class dji.internal.geo.GeoDatabaseUpdateLogic.1 implements Action1 {
            dji.internal.geo.GeoDatabaseUpdateLogic.1(GeoDatabaseUpdateLogic geoDatabaseUpdateLogic0) {
            }

            public void call(BasicDatabaseSignatureVerificationEvent geoDatabaseUpdateLogic$BasicDatabaseSignatureVerificationEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    private void sendShouldUpdateEvent(boolean z, boolean z1) {
        LogicEventBus.getInstance().post(new DatabaseUpdateLogicEvent(z, z1));
    }
}

