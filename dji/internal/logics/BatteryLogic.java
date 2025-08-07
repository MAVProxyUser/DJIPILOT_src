package dji.internal.logics;

import dji.common.battery.ConnectionState;
import dji.common.bus.LogicEventBus;
import dji.common.flightcontroller.BatteryThresholdBehavior;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class BatteryLogic implements DJIParamAccessListener {
    public static final class BatteryEvent {
        private Message message;

        public BatteryEvent(Message message0) {
        }

        public Message getMessage() {
            return this.message;
        }
    }

    static final class HOLDER {
        private static BatteryLogic instance;

        static {
        }

        static BatteryLogic access$100() {
        }
    }

    private static final String BATTERY_CONNECTION_ERROR;
    private static final String BATTERY_LOW_CRITICAL;
    private static final String BATTERY_LOW_WARINIG;
    private ConnectionState batteryConnectionState;
    private int batteryPercentage;
    private BatteryThresholdBehavior batteryWarningLevel;
    private int goHomeBattery;
    private volatile Message previousMessage;

    private BatteryLogic() {
    }

    BatteryLogic(dji.internal.logics.BatteryLogic.1 batteryLogic$10) {
    }

    public static BatteryLogic getInstance() {
    }

    private void getValueOfAllListenedKeys() {
    }

    public void init() {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void updateBatteryStatus() {
        String s1;
        Type message$Type0;
        String s = String.format("%1d%%", ((int)this.batteryPercentage));
        if(this.batteryWarningLevel == BatteryThresholdBehavior.LAND_IMMEDIATELY) {
            message$Type0 = Type.ERROR;
            s1 = "Remaining battery life sufficient to land immediately.";
        }
        else if(this.batteryPercentage > this.goHomeBattery && this.batteryWarningLevel != BatteryThresholdBehavior.GO_HOME) {
            message$Type0 = Type.GOOD;
            s1 = null;
        }
        else {
            message$Type0 = Type.ERROR;
            s1 = "Remaining battery life sufficient to go home.";
        }
        if(this.batteryConnectionState != null && this.batteryConnectionState != ConnectionState.NORMAL) {
            message$Type0 = Type.OFFLINE;
            s1 = "Battery connection status is not normal.";
        }
        if(this.previousMessage == null || !this.previousMessage.equals(message$Type0, s, s1)) {
            Message message0 = new Message(message$Type0, s, s1);
            LogicEventBus.getInstance().post(new BatteryEvent(message0));
            this.previousMessage = message0;
        }
    }

    class dji.internal.logics.BatteryLogic.1 {
    }

}

