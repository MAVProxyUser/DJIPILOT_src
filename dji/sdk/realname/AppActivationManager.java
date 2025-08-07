package dji.sdk.realname;

import dji.common.error.DJIError;
import dji.common.realname.AircraftBindingState.AircraftBindingStateListener;
import dji.common.realname.AircraftBindingState;
import dji.common.realname.AppActivationState.AppActivationStateListener;
import dji.common.realname.AppActivationState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.sdk.realname.aircraftbinding.FlycHandler;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class AppActivationManager {
    static class SingletonHolder {
        private static AppActivationManager lJU;

        static {
        }

        static AppActivationManager dPR() {
        }
    }

    private AppActivationManager() {
    }

    AppActivationManager(dji.sdk.realname.AppActivationManager.1 appActivationManager$10) {
    }

    public void addAircraftBindingStateListener(AircraftBindingStateListener aircraftBindingState$AircraftBindingStateListener0) {
        FlycHandler.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(aircraftBindingState$AircraftBindingStateListener0);
    }

    public void addAppActivationStateListener(AppActivationStateListener appActivationState$AppActivationStateListener0) {
    }

    public void bindDevice(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void destroy() {
    }

    public void enableRealNameSystem(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.realname.AppActivationManager.1 implements DJIActionCallback {
            final AppActivationManager lJT;
            final CompletionCallback val$callback;

            dji.sdk.realname.AppActivationManager.1(CompletionCallback commonCallbacks$CompletionCallback0) {
                AppActivationManager.this = appActivationManager0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public AircraftBindingState getAircraftBindingState() {
    }

    public AppActivationState getAppActivationState() {
    }

    public String getCountryCode() {
    }

    public static AppActivationManager getInstance() {
    }

    public void getRealNameSystemEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.realname.AppActivationManager.2 implements DJIGetCallback {
            final AppActivationManager lJT;
            final CompletionCallbackWith val$callback;

            dji.sdk.realname.AppActivationManager.2(AppActivationManager appActivationManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void init() {
    }

    public void removeAircraftBindingStateListener(AircraftBindingStateListener aircraftBindingState$AircraftBindingStateListener0) {
    }

    public void removeAppActivationStateListener(AppActivationStateListener appActivationState$AppActivationStateListener0) {
    }

    public void resetBindingState(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

