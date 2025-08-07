package dji.sdk.gimbal;

import dji.common.error.DJIError;
import dji.common.gimbal.Axis;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.util.Util;
import dji.midware.data.model.P3.DataGimbalGetPushAutoCalibrationStatus;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class Inspire2Gimbal extends Inspire1Gimbal {
    @Override  // dji.sdk.gimbal.Gimbal
    public void getAttitudeSynchronizationEnabled(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.gimbal.Inspire2Gimbal.1 implements DJIGetCallback {
            final Inspire2Gimbal lGI;
            final CompletionCallbackWith val$callback;

            dji.sdk.gimbal.Inspire2Gimbal.1(Inspire2Gimbal inspire2Gimbal0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Boolean)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    public void onEvent3BackgroundThread(DataGimbalGetPushAutoCalibrationStatus dataGimbalGetPushAutoCalibrationStatus0) {
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void onEvent3BackgroundThread(DataGimbalGetPushParams dataGimbalGetPushParams0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setAttitudeSynchronizationEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "AttitudeSynchronizationEnabled", Boolean.valueOf(z), Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }
}

