package dji.sdk.flightcontroller;

import dji.common.error.DJIError;
import dji.common.flightcontroller.accesslocker.AccessLockerState.Callback;
import dji.common.flightcontroller.accesslocker.AccessLockerState;
import dji.common.flightcontroller.accesslocker.UserAccountInfo;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.util.Util;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class AccessLocker {
    private boolean hasListenerStarted;
    private Callback lEi;
    private DJISDKCacheKey lEj;
    private DJISDKCacheKey lEk;
    private dji.common.flightcontroller.accesslocker.FormattingState.Callback lEl;
    private AccessLockerState lEm;
    private DJIParamAccessListener lEn;

    public void Wwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback accessLockerState$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.flightcontroller.accesslocker.FormattingState.Callback formattingState$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, UserAccountInfo userAccountInfo1, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(userAccountInfo0 != null && userAccountInfo1 != null) {
            CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("modifyUserAccount", Util.getDefaultActionCallback(commonCallbacks$CompletionCallback0), new Object[]{userAccountInfo0, userAccountInfo1});
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_PARAM_ILLEGAL);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void addListener() {
    }

    private void dNA() {
    }

    private void dNB() {
    }

    private void dNC() {
    }

    public AccessLockerState dNy() {
    }

    private void dNz() {
    }

    public void destroy() {
    }

    public void lambda$new$0$AccessLocker(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public static void lambda$q9faMFWRyc3-uPm0-FfF1TWI4D0(AccessLocker accessLocker0) {
        accessLocker0.dNC();
    }

    public static void lambda$zwkdpU1i88wp3w5OgdmdH0ndgrw(AccessLocker accessLocker0) {
        accessLocker0.dNB();
    }

    private void removeListener() {
    }
}

