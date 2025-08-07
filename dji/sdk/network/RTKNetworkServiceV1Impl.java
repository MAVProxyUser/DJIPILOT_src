package dji.sdk.network;

import android.content.Context;
import android.util.Pair;
import dji.common.error.DJIError;
import dji.common.flightcontroller.rtk.NetworkServicePlanType;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.rtk.networkservice.RtkServiceManagerV1;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleEmitter;
import dji.thirdparty.io.reactivex.SingleOnSubscribe;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;

class RTKNetworkServiceV1Impl implements RTKNetworkService {
    public static class DJIErrorException extends Exception {
        private DJIError error;

        public DJIErrorException(DJIError dJIError0) {
        }

        public DJIError getError() {
        }
    }

    private static String TAG;

    static {
    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.network.RTKNetworkServiceV1Impl.4 implements Consumer {
            final RTKNetworkServiceV1Impl lJk;
            final CompletionCallbackWith val$callback;

            dji.sdk.network.RTKNetworkServiceV1Impl.4(RTKNetworkServiceV1Impl rTKNetworkServiceV1Impl0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void eY(String s) throws Exception {
            }
        }


        class dji.sdk.network.RTKNetworkServiceV1Impl.5 implements Consumer {
            final RTKNetworkServiceV1Impl lJk;
            final CompletionCallbackWith val$callback;

            dji.sdk.network.RTKNetworkServiceV1Impl.5(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                RTKNetworkServiceV1Impl.this = rTKNetworkServiceV1Impl0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKNetworkServiceV1Impl rTKNetworkServiceV1Impl0) {
    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.network.RTKNetworkServiceV1Impl.1 implements Consumer {
            final RTKNetworkServiceV1Impl lJk;
            final CompletionCallback val$callback;
            final Context val$context;

            dji.sdk.network.RTKNetworkServiceV1Impl.1(RTKNetworkServiceV1Impl rTKNetworkServiceV1Impl0, Context context0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pair pair0) throws Exception {
                RtkServiceManagerV1.getInstance().newOrder(this.val$context, ((String)pair0.first), ((String)pair0.second), this.val$callback, true);
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class dji.sdk.network.RTKNetworkServiceV1Impl.2 implements Consumer {
            final RTKNetworkServiceV1Impl lJk;
            final CompletionCallback val$callback;

            dji.sdk.network.RTKNetworkServiceV1Impl.2(RTKNetworkServiceV1Impl rTKNetworkServiceV1Impl0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }


        class dji.sdk.network.RTKNetworkServiceV1Impl.3 implements BiFunction {
            final RTKNetworkServiceV1Impl lJk;

            dji.sdk.network.RTKNetworkServiceV1Impl.3(RTKNetworkServiceV1Impl rTKNetworkServiceV1Impl0) {
            }

            public Pair Y(String s, String s1) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.BiFunction
            public Object apply(Object object0, Object object1) throws Exception {
            }
        }

    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlanType networkServicePlanType0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.network.RTKNetworkServiceV1Impl.10 implements SingleOnSubscribe {
            final RTKNetworkServiceV1Impl lJk;

            dji.sdk.network.RTKNetworkServiceV1Impl.10(RTKNetworkServiceV1Impl rTKNetworkServiceV1Impl0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {

                class dji.sdk.network.RTKNetworkServiceV1Impl.10.1 implements DJIActionCallback {
                    final SingleEmitter lJl;
                    final dji.sdk.network.RTKNetworkServiceV1Impl.10 lJm;

                    dji.sdk.network.RTKNetworkServiceV1Impl.10.1(dji.sdk.network.RTKNetworkServiceV1Impl.10 rTKNetworkServiceV1Impl$100, SingleEmitter singleEmitter0) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJIActionCallback
                    public void onFails(DJIError dJIError0) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJIActionCallback
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }


        class dji.sdk.network.RTKNetworkServiceV1Impl.6 implements Consumer {
            final RTKNetworkServiceV1Impl lJk;
            final NetworkServicePlanType lJq;
            final CompletionCallback val$callback;

            dji.sdk.network.RTKNetworkServiceV1Impl.6(RTKNetworkServiceV1Impl rTKNetworkServiceV1Impl0, NetworkServicePlanType networkServicePlanType0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.eY(((String)object0));
            }

            public void eY(String s) throws Exception {
                RtkServiceManagerV1.getInstance().activateDJIPlan(s, this.lJq, this.val$callback);
            }
        }


        class dji.sdk.network.RTKNetworkServiceV1Impl.7 implements Consumer {
            final RTKNetworkServiceV1Impl lJk;
            final CompletionCallback val$callback;

            dji.sdk.network.RTKNetworkServiceV1Impl.7(RTKNetworkServiceV1Impl rTKNetworkServiceV1Impl0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }


        class dji.sdk.network.RTKNetworkServiceV1Impl.8 implements Function {
            final RTKNetworkServiceV1Impl lJk;

            dji.sdk.network.RTKNetworkServiceV1Impl.8(RTKNetworkServiceV1Impl rTKNetworkServiceV1Impl0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public SingleSource em(Boolean boolean0) throws Exception {
            }
        }


        class dji.sdk.network.RTKNetworkServiceV1Impl.9 implements Function {
            final RTKNetworkServiceV1Impl lJk;

            dji.sdk.network.RTKNetworkServiceV1Impl.9(RTKNetworkServiceV1Impl rTKNetworkServiceV1Impl0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public SingleSource em(Boolean boolean0) throws Exception {
                return Single.create(new SingleOnSubscribe() {
                    final dji.sdk.network.RTKNetworkServiceV1Impl.9 lJr;

                    {
                        dji.sdk.network.RTKNetworkServiceV1Impl.9.this = rTKNetworkServiceV1Impl$90;
                        super();
                    }

                    @Override  // dji.thirdparty.io.reactivex.SingleOnSubscribe
                    public void subscribe(SingleEmitter singleEmitter0) throws Exception {
                    }
                });
            }
        }

    }

    private Single dPD() {
        return Single.create(new SingleOnSubscribe() {
            final RTKNetworkServiceV1Impl lJk;

            @Override  // dji.thirdparty.io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {

                class dji.sdk.network.RTKNetworkServiceV1Impl.11.1 implements CompletionCallbackWith {
                    final SingleEmitter bXD;
                    final dji.sdk.network.RTKNetworkServiceV1Impl.11 lJn;

                    dji.sdk.network.RTKNetworkServiceV1Impl.11.1(dji.sdk.network.RTKNetworkServiceV1Impl.11 rTKNetworkServiceV1Impl$110, SingleEmitter singleEmitter0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onFailure(DJIError dJIError0) {
                        DJIErrorException rTKNetworkServiceV1Impl$DJIErrorException0 = new DJIErrorException(dJIError0);
                        this.bXD.onError(rTKNetworkServiceV1Impl$DJIErrorException0);
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onSuccess(Object object0) {
                    }

                    public void onSuccess(String s) {
                        this.bXD.onSuccess(s);
                    }
                }

            }
        }).subscribeOn(Schedulers.io());
    }

    private Single dPE() {

        class dji.sdk.network.RTKNetworkServiceV1Impl.12 implements SingleOnSubscribe {
            final RTKNetworkServiceV1Impl lJk;

            dji.sdk.network.RTKNetworkServiceV1Impl.12(RTKNetworkServiceV1Impl rTKNetworkServiceV1Impl0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {

                class dji.sdk.network.RTKNetworkServiceV1Impl.12.1 implements DJIGetCallback {
                    final SingleEmitter lJo;
                    final dji.sdk.network.RTKNetworkServiceV1Impl.12 lJp;

                    dji.sdk.network.RTKNetworkServiceV1Impl.12.1(dji.sdk.network.RTKNetworkServiceV1Impl.12 rTKNetworkServiceV1Impl$120, SingleEmitter singleEmitter0) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJIGetCallback
                    public void onFails(DJIError dJIError0) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJIGetCallback
                    public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                    }
                }

            }
        }

    }

    class dji.sdk.network.RTKNetworkServiceV1Impl.13 {
        static final int[] cSb;

        static {
        }
    }

}

