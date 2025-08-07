package dji.internal.logics;

import dji.common.bus.LogicEventBus;
import dji.midware.data.model.P3.DataOsdGetPushHome.MotorEscmState;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.thirdparty.rx.schedulers.Schedulers;

public class ESCLogic {
    public static final class ESCEvent {
        private Message message;

        public ESCEvent(Message message0) {
        }

        public Message getMessage() {
        }
    }

    static final class HOLDER {
        private static ESCLogic instance;

        static {
        }

        static ESCLogic access$100() {
        }
    }

    private static final String BLOCK;
    private static final String ESCM_ERROR;
    private static final String ESC_DISCONNECT;
    private static final String NON_BALANCE;
    private static final String OTHER;
    private static final String PROPELLER_OFF;
    private static final String RESISTANCE_ERROR;
    private static final String SIGNAL_ERROR;
    private volatile Message previousMessage;

    private ESCLogic() {
        -..Lambda.ESCLogic.xCx7Pnb18qGn4BXnencAm8mC1lM -$$Lambda$ESCLogic$xCx7Pnb18qGn4BXnencAm8mC1lM0 = new -..Lambda.ESCLogic.xCx7Pnb18qGn4BXnencAm8mC1lM(this);
        LogicManager.getInstance().addSubscription(LogicEventBus.getInstance().register(SensorShouldUpdateEvent.class, DataOsdGetPushHome.class).subscribeOn(Schedulers.computation()).subscribe(-$$Lambda$ESCLogic$xCx7Pnb18qGn4BXnencAm8mC1lM0));
    }

    ESCLogic(dji.internal.logics.ESCLogic.1 eSCLogic$10) {
    }

    public static ESCLogic getInstance() {
    }

    private String hasMotorEscmError(DataOsdGetPushHome dataOsdGetPushHome0) {
    }

    public void init() {
    }

    public void lambda$new$0$ESCLogic(Object object0) {
    }

    private String motorStateHasProblem(MotorEscmState dataOsdGetPushHome$MotorEscmState0) {
        if(dataOsdGetPushHome$MotorEscmState0 == null) {
            return null;
        }
        if(dataOsdGetPushHome$MotorEscmState0 != MotorEscmState.NON_CONNECT && dataOsdGetPushHome$MotorEscmState0 != MotorEscmState.MOTOR_OFF && dataOsdGetPushHome$MotorEscmState0 != MotorEscmState.MOTOR_UP && dataOsdGetPushHome$MotorEscmState0 != MotorEscmState.NON_SMART && dataOsdGetPushHome$MotorEscmState0 != MotorEscmState.MOTOR_IDLE) {
            if(dataOsdGetPushHome$MotorEscmState0 == MotorEscmState.DISCONNECT) {
                return "ESC disconnect";
            }
            if(dataOsdGetPushHome$MotorEscmState0 == MotorEscmState.SIGNAL_ERROR) {
                return "ESC signal error";
            }
            if(dataOsdGetPushHome$MotorEscmState0 == MotorEscmState.RESISTANCE_ERROR) {
                return "ESC resistance error";
            }
            if(dataOsdGetPushHome$MotorEscmState0 == MotorEscmState.BLOCK) {
                return "ESC block";
            }
            if(dataOsdGetPushHome$MotorEscmState0 == MotorEscmState.NON_BALANCE) {
                return "ESC is not balance";
            }
            if(dataOsdGetPushHome$MotorEscmState0 == MotorEscmState.ESCM_ERROR) {
                return "ESC module error";
            }
            if(dataOsdGetPushHome$MotorEscmState0 == MotorEscmState.PROPELLER_OFF) {
                return "Propeller ejection";
            }
            return dataOsdGetPushHome$MotorEscmState0 == MotorEscmState.OTHER ? "ESC unknown error" : dataOsdGetPushHome$MotorEscmState0.name();
        }
        return null;
    }

    private void updateESCStatusLowFrequency() {
    }

    private void updateEventMessage(Type message$Type0, String s, String s1) {
        if(this.previousMessage == null || !this.previousMessage.equals(message$Type0, s, s1)) {
            Message message0 = new Message(message$Type0, s, s1);
            this.previousMessage = message0;
            LogicEventBus.getInstance().post(new ESCEvent(message0));
            this.previousMessage = message0;
        }
    }

    class dji.internal.logics.ESCLogic.1 {
    }

}

