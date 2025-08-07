package dji.sdk.remotecontroller;

import dji.common.error.DJIError;
import dji.common.remotecontroller.AuthorizationInfo;
import dji.common.remotecontroller.MasterSlaveState.Builder;
import dji.common.remotecontroller.MasterSlaveState.Callback;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.util.Util;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.midware.data.model.P3.DataWifiGetPushMasterSlaveStatus;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class Inspire2RemoteController extends BaseRemoteController {
    private Builder lLj;

    static Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Inspire2RemoteController inspire2RemoteController0) {
    }

    @Override  // dji.sdk.remotecontroller.BaseRemoteController
    public void connectToMaster(AuthorizationInfo authorizationInfo0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void dQH() {

        class dji.sdk.remotecontroller.Inspire2RemoteController.3 implements Runnable {
            final Inspire2RemoteController lLk;

            dji.sdk.remotecontroller.Inspire2RemoteController.3(Inspire2RemoteController inspire2RemoteController0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getControllingGimbalIndex(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.Inspire2RemoteController.1 implements DJIGetCallback {
            final Inspire2RemoteController lLk;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.Inspire2RemoteController.1(Inspire2RemoteController inspire2RemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Integer)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.BaseRemoteController
    public void getMasters(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.Inspire2RemoteController.2 implements DJIGetCallback {
            final Inspire2RemoteController lLk;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.Inspire2RemoteController.2(Inspire2RemoteController inspire2RemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.BaseRemoteController
    public boolean isMasterSlaveModeSupported() {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("RemoteController").Bv("IsMasterSlaveModeV2Supported").dXB());
        return dJISDKCacheParamValue0 == null ? false : ((Boolean)dJISDKCacheParamValue0.getData()).booleanValue();
    }

    @Override  // dji.sdk.remotecontroller.BaseRemoteController
    public boolean isSecondaryVideoOutputSupported() {
    }

    @Override  // dji.sdk.remotecontroller.BaseRemoteController
    public void onEvent3BackgroundThread(DataRcGetPushParams dataRcGetPushParams0) {
    }

    public void onEvent3BackgroundThread(DataWifiGetPushMasterSlaveStatus dataWifiGetPushMasterSlaveStatus0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setControllingGimbalIndex(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.BaseRemoteController
    public void setMasterAuthorizationCode(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("RemoteController").Bv("SetMasterAuthCode").dXB(), s, Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setMasterSlaveStateCallback(Callback masterSlaveState$Callback0) {
        super.setMasterSlaveStateCallback(masterSlaveState$Callback0);
        this.onEvent3BackgroundThread(DataWifiGetPushMasterSlaveStatus.getInstance());
    }
}

