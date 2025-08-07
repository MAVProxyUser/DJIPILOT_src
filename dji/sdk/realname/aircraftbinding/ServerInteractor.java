package dji.sdk.realname.aircraftbinding;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.network.BaseRemoteService.SDKRemoteServiceCallback;
import dji.internal.network.RemoteServerController;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class ServerInteractor {
    private static double lFc;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
        synchronized(this) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, new InnerCallback(commonCallbacks$CompletionCallback0) {
                final ServerInteractor lKA;
                final CompletionCallback val$callback;

                @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                public void onFails(DJIError dJIError0) {
                }

                @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                public void onSuccess(Object object0) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
                }
            });
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        RemoteServerController.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, new SDKRemoteServiceCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final ServerInteractor lKA;
            final InnerCallback val$callback;

            {
                ServerInteractor.this = serverInteractor0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.internal.network.BaseRemoteService$SDKRemoteServiceCallback
            public void onFailure() {
            }

            @Override  // dji.internal.network.BaseRemoteService$SDKRemoteServiceCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdk.realname.aircraftbinding.ServerInteractor.4 implements SDKRemoteServiceCallback {
            final ServerInteractor lKA;
            final InnerCallback val$callback;

            dji.sdk.realname.aircraftbinding.ServerInteractor.4(ServerInteractor serverInteractor0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.internal.network.BaseRemoteService$SDKRemoteServiceCallback
            public void onFailure() {
            }

            @Override  // dji.internal.network.BaseRemoteService$SDKRemoteServiceCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.realname.aircraftbinding.ServerInteractor.2 implements InnerCallback {
            final ServerInteractor lKA;
            final CompletionCallbackWith val$callback;

            dji.sdk.realname.aircraftbinding.ServerInteractor.2(ServerInteractor serverInteractor0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }
}

