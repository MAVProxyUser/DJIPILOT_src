package dji.sdk.flightcontroller;

import dji.common.flightcontroller.CompassCalibrationState.Callback;
import dji.common.flightcontroller.CompassCalibrationState;
import dji.common.flightcontroller.CompassState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class Compass {
    private CompassCalibrationState calibrationState;
    private Callback calibrationStateCallback;
    protected dji.common.flightcontroller.CompassState.Callback compassStateCallback;
    private DJISDKCacheKey compassStateKey;
    private DJIParamAccessListener djiParamAccessListener;
    private boolean hasError;
    private float heading;
    private boolean isCalibrating;
    private int numberOfCompasses;

    Compass(int v) {
    }

    static DJISDKCacheKey access$000(Compass compass0) {
    }

    static void access$100(Compass compass0, CompassState compassState0) {
    }

    public CompassCalibrationState getCalibrationState() {
    }

    public float getHeading() {
    }

    public boolean hasError() {
    }

    public boolean isCalibrating() {
    }

    public void lambda$updateCompassState$0$Compass(CompassState compassState0) {
    }

    void setCalibration(boolean z) {
    }

    void setCalibrationState(CompassCalibrationState compassCalibrationState0) {
    }

    public void setCalibrationStateCallback(Callback compassCalibrationState$Callback0) {
    }

    public void setCompassStateCallback(dji.common.flightcontroller.CompassState.Callback compassState$Callback0) {
    }

    void setHasError(boolean z) {
    }

    void setHeading(float f) {
    }

    public void startCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void updateCompassState(CompassState compassState0) {
        if(this.compassStateCallback != null) {
            CallbackThreadMgr.post(new -..Lambda.Compass.E0UmAoHJRy0lEkvnT4L3fGTduY4(this, compassState0));
        }
    }

    class dji.sdk.flightcontroller.Compass.1 implements DJIParamAccessListener {
        dji.sdk.flightcontroller.Compass.1(Compass compass0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

