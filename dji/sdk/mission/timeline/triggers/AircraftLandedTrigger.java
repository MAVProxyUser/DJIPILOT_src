package dji.sdk.mission.timeline.triggers;

import android.os.SystemClock;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.KeyListener;

public class AircraftLandedTrigger extends Trigger {
    private KeyListener keyListener;

    static void access$001(AircraftLandedTrigger aircraftLandedTrigger0) {
    }

    @Override  // dji.sdk.mission.timeline.triggers.Trigger
    public void start() {
        super.start();
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("IsFlying");
        this.keyListener = new KeyListener() {
            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        };
        KeyManager.getInstance().addListener(flightControllerKey0, this.keyListener);
    }

    @Override  // dji.sdk.mission.timeline.triggers.Trigger
    public void stop() {
        SystemClock.sleep(100L);
        if(this.keyListener != null) {
            KeyManager.getInstance().removeListener(this.keyListener);
            this.keyListener = null;
        }
        AircraftLandedTrigger.access$001(this);
    }
}

