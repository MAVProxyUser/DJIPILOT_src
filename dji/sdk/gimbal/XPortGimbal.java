package dji.sdk.gimbal;

import dji.common.gimbal.XPortState.GimbalControlParametersAutoTuningState.Callback;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class XPortGimbal extends RoninMXGimbal {
    protected Callback lGZ;
    protected dji.common.gimbal.XPortState.GimbalBalanceDetectionState.Callback lHa;
    protected dji.common.gimbal.XPortState.GimbalCoaxialityDetectionState.Callback lHb;
    protected DJIParamAccessListener lHc;

    @Override  // dji.sdk.gimbal.HandheldGimbal
    public void destroy() {
        super.destroy();
        this.lGZ = null;
        this.lHa = null;
        this.lHb = null;
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lHc);
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public String getDisplayName() {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void init(int v) {
    }

    @Override  // dji.sdk.gimbal.HandheldGimbal
    public boolean isConnected() {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void resetControlParameters(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setBalanceCheckCallback(dji.common.gimbal.XPortState.GimbalBalanceDetectionState.Callback gimbalBalanceDetectionState$Callback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setConcentricityCheckCallback(dji.common.gimbal.XPortState.GimbalCoaxialityDetectionState.Callback gimbalCoaxialityDetectionState$Callback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setStiffnessSelfTuningCallback(Callback gimbalControlParametersAutoTuningState$Callback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void startBalanceDetection(CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "StartBalanceCheck", CallbackUtils.getActionCallback(commonCallbacks$CompletionCallback0), new Object[0]);
    }

    @Override  // dji.sdk.gimbal.RoninMXGimbal
    public void startCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void startConcentricityDetection(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void startControlParametersAutoTuning(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void stopBalanceDetection(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void stopConcentricityDetection(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void stopControlParametersAutoTuning(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    class dji.sdk.gimbal.XPortGimbal.1 implements DJIParamAccessListener {
        final XPortGimbal lHd;

        dji.sdk.gimbal.XPortGimbal.1(XPortGimbal xPortGimbal0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

