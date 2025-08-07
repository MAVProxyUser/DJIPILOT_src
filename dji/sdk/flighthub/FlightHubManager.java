package dji.sdk.flighthub;

import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.common.error.DJIFlightHubError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.FirmwareVersionLoader;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.flighthub.FlightHubRealTimeDataHelper;
import dji.internal.flighthub.FlightHubService;
import dji.internal.flighthub.ServiceException;
import dji.internal.flighthub.cache.model.AuthInfo;
import dji.internal.geofeature.flyforbid.Utils;
import dji.midware.util.DJISafeUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.sdk.dataprotection.DataProtectionError;
import dji.sdk.dataprotection.DataProtectionManager;
import dji.sdk.flighthub.model.HistoricalFlight;
import dji.sdk.flighthub.model.LiveStream;
import dji.sdk.flighthub.model.UpStream;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.retrofit2.Retrofit.Builder;
import java.util.List;
import java.util.Map;

public class FlightHubManager implements DJIParamAccessListener {
    static class LazyHolder {
        private static final FlightHubManager lFP;

        static {
        }

        static FlightHubManager dNR() {
        }
    }

    public interface UpdatedUploadStateCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadState arg1, DJIError arg2);
    }

    private static final int TIME_OUT;
    private DJISDKCacheKey jwS;
    private FlightHubService lFK;
    private FlightHubService lFL;
    private FlightHubRealTimeDataHelper lFM;
    private boolean lFN;
    private static OkHttpClient sOkHttpClient;

    private FlightHubManager() {
    }

    FlightHubManager(dji.sdk.flighthub.FlightHubManager.1 flightHubManager$10) {
    }

    public DJIFlightHubError SF(int v) {
    }

    public void Wwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) throws Exception {

        class dji.sdk.flighthub.FlightHubManager.13 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallback val$callback;

            dji.sdk.flighthub.FlightHubManager.13(FlightHubManager flightHubManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class dji.sdk.flighthub.FlightHubManager.14 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallback val$callback;

            dji.sdk.flighthub.FlightHubManager.14(FlightHubManager flightHubManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    private void Wwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) throws Exception {

        class dji.sdk.flighthub.FlightHubManager.3 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallback val$callback;

            dji.sdk.flighthub.FlightHubManager.3(FlightHubManager flightHubManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AuthInfo authInfo0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AuthInfo)object0));
            }
        }


        class dji.sdk.flighthub.FlightHubManager.4 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallback val$callback;

            dji.sdk.flighthub.FlightHubManager.4(FlightHubManager flightHubManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public void Wwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) throws Exception {

        class dji.sdk.flighthub.FlightHubManager.1 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallback val$callback;

            dji.sdk.flighthub.FlightHubManager.1(FlightHubManager flightHubManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class dji.sdk.flighthub.FlightHubManager.2 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallback val$callback;

            dji.sdk.flighthub.FlightHubManager.2(CompletionCallback commonCallbacks$CompletionCallback0) {
                FlightHubManager.this = flightHubManager0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) throws Exception {
        if(!DataProtectionManager.getInstance().dNr()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DataProtectionError.lDW);
            return;
        }
        if(!Utils.isAccountInfoValid()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIFlightHubError.NOT_LOGGED_IN);
            return;
        }
        String s = Long.toString(System.currentTimeMillis());
        String s1 = DJISafeUtil.L(s, DjiSharedPreferencesManager.Wwwwwww(DJISDKManager.getInstance().getContext(), "fhkey", "default_value"));
        this.dNN().flatMap(new -..Lambda.FlightHubManager.0pYcd4-_2b7mf-vniVoWU4NwzYk(s, s1)).subscribeOn(Schedulers.io()).subscribe(new Consumer(commonCallbacks$CompletionCallbackWith0) {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            public void Mmm(List list0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }, new Consumer(commonCallbacks$CompletionCallbackWith0) {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            {
                FlightHubManager.this = flightHubManager0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) throws Exception {

        class dji.sdk.flighthub.FlightHubManager.21 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.21(FlightHubManager flightHubManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            public void Mmm(List list0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Mmm(((List)object0));
            }
        }


        class dji.sdk.flighthub.FlightHubManager.22 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.22(FlightHubManager flightHubManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) throws Exception {

        class dji.sdk.flighthub.FlightHubManager.19 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.19(FlightHubManager flightHubManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class dji.sdk.flighthub.FlightHubManager.20 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.20(FlightHubManager flightHubManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
                if((throwable0 instanceof ServiceException)) {
                    DJIError dJIError0 = ((ServiceException)throwable0).getError();
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
                    return;
                }
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, DJIError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) throws Exception {

        class dji.sdk.flighthub.FlightHubManager.17 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.17(FlightHubManager flightHubManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpStream upStream0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class dji.sdk.flighthub.FlightHubManager.18 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.18(FlightHubManager flightHubManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
                if((throwable0 instanceof ServiceException)) {
                    DJIError dJIError0 = ((ServiceException)throwable0).getError();
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
                    return;
                }
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, DJIError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) throws Exception {
        if(!DataProtectionManager.getInstance().dNr()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DataProtectionError.lDW);
            return;
        }
        if(!Utils.isAccountInfoValid()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIFlightHubError.NOT_LOGGED_IN);
            return;
        }
        String s = Long.toString(System.currentTimeMillis());
        String s1 = DJISafeUtil.L(s, DjiSharedPreferencesManager.Wwwwwww(DJISDKManager.getInstance().getContext(), "fhkey", "default_value"));
        this.dNN().flatMap(new -..Lambda.FlightHubManager.ZRwdNLiXALQfcpypfPGTS8Nxpu8(s, s1)).subscribeOn(Schedulers.io()).subscribe(new Consumer(commonCallbacks$CompletionCallbackWith0) {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            {
                FlightHubManager.this = flightHubManager0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            public void Mmm(List list0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }, new Consumer(commonCallbacks$CompletionCallbackWith0) {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        });
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, FlightHubService flightHubService0) throws Exception {
        return flightHubService0.Kkkkkkkkkkkkkkkkkkkk(s, s1, s2);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) throws Exception {

        class dji.sdk.flighthub.FlightHubManager.15 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.15(FlightHubManager flightHubManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveStream liveStream0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class dji.sdk.flighthub.FlightHubManager.16 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.16(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                FlightHubManager.this = flightHubManager0;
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

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, FlightHubService flightHubService0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) throws Exception {

        class dji.sdk.flighthub.FlightHubManager.7 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.7(FlightHubManager flightHubManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            public void Mmm(List list0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Mmm(((List)object0));
            }
        }


        class dji.sdk.flighthub.FlightHubManager.8 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.8(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                FlightHubManager.this = flightHubManager0;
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

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, FlightHubService flightHubService0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0) throws Exception {
        if(!DataProtectionManager.getInstance().dNr()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DataProtectionError.lDW);
            return;
        }
        if(!Utils.isAccountInfoValid()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIFlightHubError.NOT_LOGGED_IN);
            return;
        }
        if(TextUtils.isEmpty(s)) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIFlightHubError.PARAMETERS_INVALID);
            return;
        }
        Boolean boolean0 = (Boolean)CacheHelper.AG("Connection");
        if(boolean0 != null && (boolean0.booleanValue())) {
            String s1 = Long.toString(System.currentTimeMillis());
            String s2 = DJISDKManager.getInstance().getProduct().getModel().getDisplayName();
            String s3 = FirmwareVersionLoader.getInstance().cVc();
            if(TextUtils.isEmpty(s3)) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIFlightHubError.AIRCRAFT_SERIAL_NUMBER_IS_NOT_AVAILABLE);
                return;
            }
            Single single0 = this.dNN();
            Scheduler scheduler0 = Schedulers.io();
            dji.sdk.flighthub.FlightHubManager.11 flightHubManager$110 = new Consumer(commonCallbacks$CompletionCallback0) {
                final FlightHubManager lFO;
                final CompletionCallback val$callback;

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                }

                @Override  // dji.thirdparty.io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                }
            };
            dji.sdk.flighthub.FlightHubManager.12 flightHubManager$120 = new Consumer(commonCallbacks$CompletionCallback0) {
                final FlightHubManager lFO;
                final CompletionCallback val$callback;

                @Override  // dji.thirdparty.io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                }

                public void accept(Throwable throwable0) throws Exception {
                }
            };
            single0.flatMap(new -..Lambda.FlightHubManager.Hm4nnNBBdsJdpC0RBxcEvVgrkiA(s3, s, s2, s1, DJISafeUtil.L((s2 + s3 + s1 + s), DjiSharedPreferencesManager.Wwwwwww(DJISDKManager.getInstance().getContext(), "fhkey", "default_value")))).subscribeOn(scheduler0).subscribe(flightHubManager$110, flightHubManager$120);
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIFlightHubError.COMMON_DISCONNECTED);
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, FlightHubService flightHubService0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, FlightHubService flightHubService0) throws Exception {
        return flightHubService0.Kkkkkkkkkkkkkkkkk(s, s1, s2);
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, FlightHubService flightHubService0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, FlightHubService flightHubService0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, FlightHubService flightHubService0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdatedUploadStateCallback flightHubManager$UpdatedUploadStateCallback0) {
        this.lFM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightHubManager$UpdatedUploadStateCallback0);
    }

    static FlightHubRealTimeDataHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubManager flightHubManager0) {
        return flightHubManager0.lFM;
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, FlightHubService flightHubService0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, FlightHubService flightHubService0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4, FlightHubService flightHubService0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4, String s5, FlightHubService flightHubService0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, FlightHubService flightHubService0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubManager flightHubManager0, CompletionCallback commonCallbacks$CompletionCallback0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubManager flightHubManager0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, String s, String s1, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) throws Exception {

        class dji.sdk.flighthub.FlightHubManager.10 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.10(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                FlightHubManager.this = flightHubManager0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }


        class dji.sdk.flighthub.FlightHubManager.9 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.9(FlightHubManager flightHubManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HistoricalFlight historicalFlight0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdatedUploadStateCallback flightHubManager$UpdatedUploadStateCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) throws Exception {

        class dji.sdk.flighthub.FlightHubManager.25 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.25(FlightHubManager flightHubManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            public void Mmm(List list0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class dji.sdk.flighthub.FlightHubManager.26 implements Consumer {
            final FlightHubManager lFO;
            final CompletionCallbackWith val$callback;

            dji.sdk.flighthub.FlightHubManager.26(FlightHubManager flightHubManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    private Builder baseRetrofitBuilder() {
    }

    public Single dNM() {
    }

    public Single dNN() {
    }

    public boolean dNO() {
    }

    public UploadState dNP() {
    }

    public int dNQ() {
    }

    public void destroy() {
    }

    public static FlightHubManager getInstance() {
    }

    public static SingleSource lambda$0pYcd4-_2b7mf-vniVoWU4NwzYk(String s, String s1, FlightHubService flightHubService0) {
        return FlightHubManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, flightHubService0);
    }

    public static SingleSource lambda$887IlGVy3aUzkTyohR6XDDE81L4(String s, String s1, FlightHubService flightHubService0) {
        return FlightHubManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, flightHubService0);
    }

    public static SingleSource lambda$EQYybJz2cuXtKkcLorkLHC05hZg(String s, String s1, String s2, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$G7-LQiLB1rL93ev6hjMH96trGYc(String s, String s1, String s2, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$GpE6R6H_u_5wvl6zJmnMhH6WATk(String s, String s1, String s2, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$Hm4nnNBBdsJdpC0RBxcEvVgrkiA(String s, String s1, String s2, String s3, String s4, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$KRy4yAqs9COCQeykln8iyRLGrkw(Map map0, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$MtRlKKJolYvuaCKVBIPUv_40d9I(String s, String s1, String s2, String s3, String s4, String s5, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$XLB8rka-F_KrsMmbZgnMYkS_7hQ(String s, String s1, String s2, FlightHubService flightHubService0) {
        return FlightHubManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, s2, flightHubService0);
    }

    public static SingleSource lambda$ZRwdNLiXALQfcpypfPGTS8Nxpu8(String s, String s1, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$aMdowZ5TKo6_lPfVR_2pas5aBeo(String s, String s1, String s2, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$beDPRx-ET7lkUzIyQe2EEzeNy4Q(String s, String s1, String s2, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$w-T7xe6yp0P9Bsd5IJI845al56c(Map map0, FlightHubService flightHubService0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void vy(boolean z) throws Exception {
    }
}

