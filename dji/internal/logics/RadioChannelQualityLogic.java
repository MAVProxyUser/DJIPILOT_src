package dji.internal.logics;

import dji.midware.data.model.P3.DataOsdGetPushChannalStatus.CHANNEL_STATUS;
import dji.midware.data.model.P3.DataOsdGetPushChannalStatus;
import dji.midware.data.model.P3.DataWifiGetPushElecSignal.SIGNAL_STATUS;
import dji.midware.data.model.P3.DataWifiGetPushElecSignal;

public class RadioChannelQualityLogic {
    static final class HOLDER {
        private static RadioChannelQualityLogic instance;

        static {
        }
    }

    public static final class RadioChannelQualityEvent {
        private Message message;

        public RadioChannelQualityEvent(Message message0) {
            this.message = message0;
        }

        public Message getMessage() {
        }
    }

    private static final String FLY_WITH_CAUTION;
    private static final String GOOD;
    private static final String POOR;
    private Message message;
    private volatile CHANNEL_STATUS previousValue1;
    private volatile SIGNAL_STATUS previousValue2;

    private RadioChannelQualityLogic() {
    }

    RadioChannelQualityLogic(dji.internal.logics.RadioChannelQualityLogic.1 radioChannelQualityLogic$10) {
    }

    public static RadioChannelQualityLogic getInstance() {
        return HOLDER.instance;
    }

    public void init() {
        this.previousValue1 = null;
        this.previousValue2 = null;
    }

    private boolean isChannelPoor(CHANNEL_STATUS dataOsdGetPushChannalStatus$CHANNEL_STATUS0) {
        return CHANNEL_STATUS.Excellent != dataOsdGetPushChannalStatus$CHANNEL_STATUS0 && CHANNEL_STATUS.Good != dataOsdGetPushChannalStatus$CHANNEL_STATUS0 && CHANNEL_STATUS.Medium != dataOsdGetPushChannalStatus$CHANNEL_STATUS0;
    }

    private boolean isWifiSignalPoor(SIGNAL_STATUS dataWifiGetPushElecSignal$SIGNAL_STATUS0) {
    }

    public void lambda$new$0$RadioChannelQualityLogic(DataOsdGetPushChannalStatus dataOsdGetPushChannalStatus0) {
    }

    public void lambda$new$1$RadioChannelQualityLogic(DataWifiGetPushElecSignal dataWifiGetPushElecSignal0) {
        this.updateSensor2();
    }

    private void updateSensor1() {
    }

    private void updateSensor2() {
    }

    class dji.internal.logics.RadioChannelQualityLogic.1 {
    }

}

