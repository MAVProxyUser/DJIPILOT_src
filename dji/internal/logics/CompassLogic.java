package dji.internal.logics;

import dji.common.bus.LogicEventBus;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.sdk.SDKUtils;
import dji.sdkcache.R.string;

public class CompassLogic {
    public static final class CompassButtonEvent {
        private Message message;

        public CompassButtonEvent(Message message0) {
            this.message = message0;
        }

        public Message getMessage() {
        }
    }

    public static final class CompassEvent {
        private Message message;

        public CompassEvent(Message message0) {
            this.message = message0;
        }

        public Message getMessage() {
            return this.message;
        }
    }

    static final class HOLDER {
        private static CompassLogic instance;

        static {
        }

        static CompassLogic access$100() {
        }
    }

    private boolean compassError;
    private boolean needRefresh;
    private volatile Message previousButtonMessage;
    private volatile Message previousMessage;
    private int previousValue;

    private CompassLogic() {
    }

    CompassLogic(dji.internal.logics.CompassLogic.1 compassLogic$10) {
    }

    public static CompassLogic getInstance() {
    }

    public void init() {
    }

    public void lambda$new$0$CompassLogic(ProductType productType0) {
        Message message0;
        if(CommonUtil.supportRedundancySenor()) {
            String s = SDKUtils.RR(string.dji_logic_detail);
            message0 = new Message(Type.GOOD, s, null);
        }
        else {
            String s1 = SDKUtils.RR(string.dji_logic_calibrate);
            message0 = new Message(Type.GOOD, s1, null);
        }
        if(this.previousButtonMessage == null || !message0.getTitle().equals(this.previousButtonMessage.getTitle())) {
            this.previousButtonMessage = message0;
            LogicEventBus.getInstance().post(new CompassButtonEvent(message0));
        }
    }

    public void lambda$new$1$CompassLogic(SensorShouldUpdateEvent logicManager$SensorShouldUpdateEvent0) {
        this.updateCompass();
    }

    public void lambda$new$2$CompassLogic(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    private void updateCompass() {
    }

    class dji.internal.logics.CompassLogic.1 {
    }

}

