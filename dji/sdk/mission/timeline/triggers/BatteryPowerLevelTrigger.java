package dji.sdk.mission.timeline.triggers;

import dji.keysdk.KeyManager;
import dji.keysdk.callback.KeyListener;
import java.util.concurrent.atomic.AtomicBoolean;

public class BatteryPowerLevelTrigger extends Trigger {
    private AtomicBoolean isTriggered;
    private KeyListener keyListener;
    private float powerPercentageTriggerValue;

    static void access$000(BatteryPowerLevelTrigger batteryPowerLevelTrigger0, Object object0) {
    }

    private void checkValueAndTriggerAction(Object object0) {
    }

    public float getPowerPercentageTriggerValue() {
    }

    public void setPowerPercentageTriggerValue(float f) {
        this.powerPercentageTriggerValue = f;
    }

    @Override  // dji.sdk.mission.timeline.triggers.Trigger
    public void start() {

        class dji.sdk.mission.timeline.triggers.BatteryPowerLevelTrigger.1 implements KeyListener {
            dji.sdk.mission.timeline.triggers.BatteryPowerLevelTrigger.1(BatteryPowerLevelTrigger batteryPowerLevelTrigger0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.triggers.Trigger
    public void stop() {
        if(this.keyListener != null) {
            KeyManager.getInstance().removeListener(this.keyListener);
            this.keyListener = null;
        }
        super.stop();
    }
}

