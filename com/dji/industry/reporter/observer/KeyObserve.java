package com.dji.industry.reporter.observer;

import dji.common.error.DJIError;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import org.reactivestreams.Publisher;

public class KeyObserve {
    private static Publisher Llllllll(Integer integer0) throws Exception {
    }

    private static Publisher Lllllllllll(Integer integer0) throws Exception {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
    }

    private static Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) throws Exception {
    }

    private static Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) throws Exception {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {

        final class com.dji.industry.reporter.observer.KeyObserve.2 implements FlowableOnSubscribe {
            final DJISDKCacheKey gRL;

            com.dji.industry.reporter.observer.KeyObserve.2(DJISDKCacheKey dJISDKCacheKey0) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0) throws Exception {
            }

            public static void lambda$l6nRRZrLHNdQltUXThbpV_uKXh0(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0) {
            }

            @Override  // io.reactivex.FlowableOnSubscribe
            public void subscribe(FlowableEmitter flowableEmitter0) throws Exception {

                class com.dji.industry.reporter.observer.KeyObserve.2.1 implements DJIGetCallback {
                    final FlowableEmitter cPJ;
                    final com.dji.industry.reporter.observer.KeyObserve.2 gRM;

                    com.dji.industry.reporter.observer.KeyObserve.2.1(com.dji.industry.reporter.observer.KeyObserve.2 keyObserve$20, FlowableEmitter flowableEmitter0) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJIGetCallback
                    public void onFails(DJIError dJIError0) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJIGetCallback
                    public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                        if(!this.cPJ.isCancelled() && dJISDKCacheParamValue0 != null && dJISDKCacheParamValue0.getData() != null) {
                            this.cPJ.onNext(dJISDKCacheParamValue0.getData());
                        }
                    }
                }


                class com.dji.industry.reporter.observer.KeyObserve.2.2 implements DJIParamAccessListener {
                    final FlowableEmitter cPJ;
                    final com.dji.industry.reporter.observer.KeyObserve.2 gRM;

                    com.dji.industry.reporter.observer.KeyObserve.2.2(com.dji.industry.reporter.observer.KeyObserve.2 keyObserve$20, FlowableEmitter flowableEmitter0) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
                    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                        if(this.cPJ.isCancelled()) {
                            DJISDKCache.getInstance().stopListeningOnKey(dJISDKCacheKey0, this);
                        }
                        else if(dJISDKCacheParamValue1 != null && dJISDKCacheParamValue1.getData() != null) {
                            this.cPJ.onNext(dJISDKCacheParamValue1.getData());
                            return;
                        }
                    }
                }

            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, SingleEmitter singleEmitter0) throws Exception {

        final class com.dji.industry.reporter.observer.KeyObserve.1 implements DJIGetCallback {
            final SingleEmitter ewS;
            final DJISDKCacheKey gRL;

            com.dji.industry.reporter.observer.KeyObserve.1(SingleEmitter singleEmitter0, DJISDKCacheKey dJISDKCacheKey0) {
                this.ewS = singleEmitter0;
                this.gRL = dJISDKCacheKey0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public static Publisher lambda$0qssvFeVNUjqJJl-Uwc3J97HIOg(Flowable flowable0) {
    }

    public static Publisher lambda$7q1riv1dzLULeyPHMucxP9EB3H8(Integer integer0) {
    }

    public static Publisher lambda$COC3SbyaSeDf5AkG8xXJlDAV1zw(Integer integer0) {
    }

    public static Integer lambda$NoLxw9sxjICUaMI8W1VtqAhdVUU(Throwable throwable0, Integer integer0) {
    }

    public static void lambda$XF0KMVSW8rsUF8chMYXK3Btn_Qc(DJISDKCacheKey dJISDKCacheKey0, SingleEmitter singleEmitter0) {
    }

    public static Integer lambda$aKDk4JwkWLRhMQxxEZFYTF2a3qQ(Throwable throwable0, Integer integer0) {
    }

    public static Publisher lambda$e4LSrX6Sk5rxK9vNuhQKk8Vwg-o(Flowable flowable0) {
    }
}

