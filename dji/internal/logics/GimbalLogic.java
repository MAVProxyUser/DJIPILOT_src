package dji.internal.logics;

import dji.common.bus.LogicEventBus;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class GimbalLogic implements DJIParamAccessListener {
    public static final class GimbalEvent {
        private Message message;

        public GimbalEvent(Message message0) {
        }

        public Message getMessage() {
        }
    }

    static final class HOLDER {
        private static GimbalLogic instance;

        static {
        }

        static GimbalLogic access$100() {
        }
    }

    private static final String ABNORMAL;
    private static final String GIMBAL_STUCK;
    private static final String GIMBAL_STUCK_TIP;
    private static final String NORMAL;
    private static final String OFFLINE;
    private Boolean isGimbalConnected;

    private GimbalLogic() {
    }

    GimbalLogic(dji.internal.logics.GimbalLogic.1 gimbalLogic$10) {
    }

    public static GimbalLogic getInstance() {
    }

    public void init() {
    }

    private void initKeyValues() {
    }

    public void lambda$new$0$GimbalLogic(DataGimbalGetPushParams dataGimbalGetPushParams0) {
        this.updateSensor();
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void updateSensor() {
        if(this.isGimbalConnected != null && (this.isGimbalConnected.booleanValue())) {
            LogicEventBus.getInstance().post(new GimbalEvent((DataGimbalGetPushParams.getInstance().isStuck() ? new Message(Type.ERROR, "Abnormal", "Gimbal Motor Overloaded") : new Message(Type.GOOD, "Normal", null))));
            return;
        }
        LogicEventBus.getInstance().post(new GimbalEvent(new Message(Type.OFFLINE, "N/A", null)));
    }

    class dji.internal.logics.GimbalLogic.1 {
    }

}

