package dji.sdk.flightcontroller;

import dji.common.flightcontroller.simulator.InitializationData;
import dji.common.flightcontroller.simulator.SimulatorState.Builder;
import dji.common.flightcontroller.simulator.SimulatorState.Callback;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.FirmwareVersionLoader;
import dji.midware.data.model.P3.DataSimulatorGetPushFlightStatusParams;
import dji.midware.util.BytesUtil;

public class Simulator {
    private static final String INTERNAL_FIRMWARE_VERSION;
    private Callback callback;
    private static Simulator instance;

    static Callback access$000(Simulator simulator0) {
    }

    static float access$100(Simulator simulator0, DataSimulatorGetPushFlightStatusParams dataSimulatorGetPushFlightStatusParams0, int v) {
    }

    public void destroy() {
    }

    private float get(DataSimulatorGetPushFlightStatusParams dataSimulatorGetPushFlightStatusParams0, int v) {
        return BytesUtil.Llllllllll(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwww(dataSimulatorGetPushFlightStatusParams0.getResult(), v * 4 + 2, 4));
    }

    public void getFlyZoneLimitationEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    static Simulator getInstance() {
        Simulator simulator0;
        Class class0 = Simulator.class;
        synchronized(class0) {
            if(Simulator.instance == null) {
                Simulator.instance = new Simulator();
            }
            simulator0 = Simulator.instance;
        }
        return simulator0;
    }

    public boolean isSimulatorActive() {
    }

    public void onEvent3BackgroundThread(DataSimulatorGetPushFlightStatusParams dataSimulatorGetPushFlightStatusParams0) {

        class dji.sdk.flightcontroller.Simulator.1 implements Runnable {
            final DataSimulatorGetPushFlightStatusParams val$params;

            dji.sdk.flightcontroller.Simulator.1(Simulator simulator0, DataSimulatorGetPushFlightStatusParams dataSimulatorGetPushFlightStatusParams0) {
            }

            @Override
            public void run() {
                if(Simulator.access$000(Simulator.this) != null) {
                    if(FirmwareVersionLoader.getInstance().cVf() != null && FirmwareVersionLoader.getInstance().cVf().compareTo("03.01") >= 0) {
                        Simulator.access$000(Simulator.this).onUpdate(new Builder().areMotorsOn(this.val$params.hasMotorTurnedOn()).isFlying(this.val$params.isInTheAir()).pitch(-((float)(((double)(Simulator.access$100(Simulator.this, this.val$params, 1) * 180.0f)) / 3.141593))).roll(((float)(((double)(Simulator.access$100(Simulator.this, this.val$params, 0) * 180.0f)) / 3.141593))).yaw(((float)(((double)(Simulator.access$100(Simulator.this, this.val$params, 2) * 180.0f)) / 3.141593))).positionX(Simulator.access$100(Simulator.this, this.val$params, 3)).positionY(Simulator.access$100(Simulator.this, this.val$params, 4)).positionZ(Simulator.access$100(Simulator.this, this.val$params, 5)).location(new LocationCoordinate2D(((double)Simulator.access$100(Simulator.this, this.val$params, 6)), ((double)Simulator.access$100(Simulator.this, this.val$params, 7)))).build());
                        return;
                    }
                    Simulator.access$000(Simulator.this).onUpdate(new Builder().areMotorsOn(this.val$params.hasMotorTurnedOn()).isFlying(this.val$params.isInTheAir()).pitch(-((float)(((double)(Simulator.access$100(Simulator.this, this.val$params, 1) * 180.0f)) / 3.141593))).roll(((float)(((double)(Simulator.access$100(Simulator.this, this.val$params, 0) * 180.0f)) / 3.141593))).yaw(((float)(((double)(Simulator.access$100(Simulator.this, this.val$params, 2) * 180.0f)) / 3.141593))).positionX(Simulator.access$100(Simulator.this, this.val$params, 3)).positionY(Simulator.access$100(Simulator.this, this.val$params, 4)).positionZ(Simulator.access$100(Simulator.this, this.val$params, 5)).location(new LocationCoordinate2D(((double)Simulator.access$100(Simulator.this, this.val$params, 6)) * 180.0 / 3.14, ((double)Simulator.access$100(Simulator.this, this.val$params, 7)) * 180.0 / 3.14)).build());
                }
            }
        }

    }

    public void setFlyZoneLimitationEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setStateCallback(Callback simulatorState$Callback0) {
        this.callback = simulatorState$Callback0;
    }

    public void start(InitializationData initializationData0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stop(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

