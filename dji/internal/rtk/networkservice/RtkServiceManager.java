package dji.internal.rtk.networkservice;

import android.content.Context;
import dji.common.error.DJIRTKNetworkServiceError;
import dji.common.flightcontroller.rtk.NetworkServiceAccountState;
import dji.common.flightcontroller.rtk.NetworkServicePlanState;
import dji.common.flightcontroller.rtk.NetworkServicePlanType;
import dji.common.flightcontroller.rtk.NetworkServicePlansState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.rtk.networkservice.cache.model.Plan;
import dji.internal.rtk.networkservice.cache.model.RtkOrderModel;
import dji.internal.rtk.networkservice.cache.model.RtkRenewOrderModel;
import dji.internal.rtk.view.PurchaseDialog.PaymentCallback;
import dji.internal.rtk.view.PurchaseDialog;
import dji.log.DJILog;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.retrofit2.Retrofit.Builder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class RtkServiceManager {
    public static String DEVICE_TYPE;
    public static final int STATUS_OK;
    private static final String TAG;
    private String appVersion;
    private static SimpleDateFormat dateFormat;
    private static volatile RtkServiceManager instance;
    private MGInterceptor mInterceptor;
    private Builder retrofitBuilder;
    private static OkHttpClient sOkHttpClient;
    private RtkService service;
    private CompletionCallback startToRequestUpdateCallback;
    private String token;

    static {
    }

    static void access$000(RtkServiceManager rtkServiceManager0, String s) {
        rtkServiceManager0.onPaySuccess(s);
    }

    static String access$100() {
    }

    public void activateDJIPlanA(String s, int v, String s1, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.rtk.networkservice.RtkServiceManager.6 implements Consumer {
            final CompletionCallback val$callback;

            dji.internal.rtk.networkservice.RtkServiceManager.6(RtkServiceManager rtkServiceManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public void activateDJIPlanB(String s, int v, String s1, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.rtk.networkservice.RtkServiceManager.7 implements Consumer {
            final CompletionCallback val$callback;

            dji.internal.rtk.networkservice.RtkServiceManager.7(RtkServiceManager rtkServiceManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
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

    public void checkOrder(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.rtk.networkservice.RtkServiceManager.5 implements Consumer {
            final CompletionCallbackWith val$callback;

            dji.internal.rtk.networkservice.RtkServiceManager.5(RtkServiceManager rtkServiceManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public static RtkServiceManager getInstance() {
    }

    public Builder getRetrofitBuilder() {
        return this.retrofitBuilder == null ? this.resetHelper() : this.retrofitBuilder;
    }

    public RtkService getService() {
    }

    static void lambda$activateDJIPlanA$3(CompletionCallback commonCallbacks$CompletionCallback0, MGResponse mGResponse0) throws Exception {
    }

    static void lambda$activateDJIPlanB$4(CompletionCallback commonCallbacks$CompletionCallback0, MGResponse mGResponse0) throws Exception {
    }

    public void lambda$checkOrder$2$RtkServiceManager(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, MGResponse mGResponse0) throws Exception {
    }

    static void lambda$newOrder$0(PurchaseDialog purchaseDialog0, CompletionCallback commonCallbacks$CompletionCallback0, MGResponse mGResponse0) throws Exception {
    }

    static void lambda$renewOrder$1(PurchaseDialog purchaseDialog0, CompletionCallback commonCallbacks$CompletionCallback0, MGResponse mGResponse0) throws Exception {
        if(((RtkRenewOrderModel)mGResponse0.getData()) != null) {
            purchaseDialog0.wN(((RtkRenewOrderModel)mGResponse0.getData()).getUrl());
            purchaseDialog0.show();
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIRTKNetworkServiceError.COMMON_EXECUTION_FAILED);
    }

    public NetworkServicePlansState loadPlanRecordSuccess(RtkOrderModel rtkOrderModel0) {
        int v = rtkOrderModel0.getSupportedRenewalTimes();
        ArrayList arrayList0 = new ArrayList();
        NetworkServiceAccountState networkServiceAccountState0 = NetworkServiceAccountState.find(rtkOrderModel0.getStatus());
        List list0 = rtkOrderModel0.getPlans();
        if(list0.size() > 0) {
            for(Object object0: list0) {
                Plan plan0 = (Plan)object0;
                dji.common.flightcontroller.rtk.NetworkServicePlan.Builder networkServicePlan$Builder0 = new dji.common.flightcontroller.rtk.NetworkServicePlan.Builder();
                if(plan0.getPlanType().equals("A")) {
                    networkServicePlan$Builder0.planName(NetworkServicePlanType.A);
                }
                else {
                    networkServicePlan$Builder0.planName(NetworkServicePlanType.B);
                }
                networkServicePlan$Builder0.planState(NetworkServicePlanState.find(plan0.getStatus()));
                if(NetworkServicePlanState.find(plan0.getStatus()) == NetworkServicePlanState.UNACTIVATED && plan0.getActivatedAt() <= 0L) {
                    networkServicePlan$Builder0.activatedDate("Not Available").expiredDate("Not Available");
                }
                else {
                    String s = RtkServiceManager.dateFormat.format(new Date(plan0.getActivatedAt() * 1000L));
                    String s1 = RtkServiceManager.dateFormat.format(new Date(plan0.getExpiredAt() * 1000L));
                    networkServicePlan$Builder0.activatedDate(s).expiredDate(s1);
                }
                arrayList0.add(networkServicePlan$Builder0.build());
            }
        }
        return new dji.common.flightcontroller.rtk.NetworkServicePlansState.Builder().state(networkServiceAccountState0).supportedRenewalTimes(v).plans(arrayList0).build();
    }

    public void newOrder(Context context0, String s, int v, String s1, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {

        class dji.internal.rtk.networkservice.RtkServiceManager.2 implements Consumer {
            final CompletionCallback val$callback;
            final PurchaseDialog val$dialog;

            dji.internal.rtk.networkservice.RtkServiceManager.2(RtkServiceManager rtkServiceManager0, PurchaseDialog purchaseDialog0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }


        class dji.internal.rtk.networkservice.RtkServiceManager.1 implements PaymentCallback {
            final CompletionCallback val$callback;

            dji.internal.rtk.networkservice.RtkServiceManager.1(RtkServiceManager rtkServiceManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.internal.rtk.view.PurchaseDialog$PaymentCallback
            public void onCancel() {
            }

            @Override  // dji.internal.rtk.view.PurchaseDialog$PaymentCallback
            public void onSuccess(String s) {
            }
        }

    }

    private void onPaySuccess(String s) {

        class dji.internal.rtk.networkservice.RtkServiceManager.8 implements Consumer {
            dji.internal.rtk.networkservice.RtkServiceManager.8() {
                RtkServiceManager.this = rtkServiceManager0;
                super();
            }

            public void accept(MGResponse mGResponse0) throws Exception {
                DJILog.d(RtkServiceManager.access$100(), "paymentNotification successfully: " + mGResponse0.getStatus(), new Object[0]);
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class dji.internal.rtk.networkservice.RtkServiceManager.9 implements Consumer {
            dji.internal.rtk.networkservice.RtkServiceManager.9(RtkServiceManager rtkServiceManager0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public void renewOrder(Context context0, String s, int v, String s1, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {

        class dji.internal.rtk.networkservice.RtkServiceManager.4 implements Consumer {
            final CompletionCallback val$callback;
            final PurchaseDialog val$dialog;

            dji.internal.rtk.networkservice.RtkServiceManager.4(RtkServiceManager rtkServiceManager0, PurchaseDialog purchaseDialog0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }


        class dji.internal.rtk.networkservice.RtkServiceManager.3 implements PaymentCallback {
            final CompletionCallback val$callback;

            dji.internal.rtk.networkservice.RtkServiceManager.3(RtkServiceManager rtkServiceManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.internal.rtk.view.PurchaseDialog$PaymentCallback
            public void onCancel() {
            }

            @Override  // dji.internal.rtk.view.PurchaseDialog$PaymentCallback
            public void onSuccess(String s) {
            }
        }

    }

    public Builder resetHelper() {
        this.service = null;
        dji.thirdparty.okhttp3.OkHttpClient.Builder okHttpClient$Builder0 = new dji.thirdparty.okhttp3.OkHttpClient.Builder();
        MGInterceptor mGInterceptor0 = this.mInterceptor;
        if(mGInterceptor0 == null) {
            this.mInterceptor = new MGInterceptor(this.token, this.appVersion);
        }
        else {
            mGInterceptor0.setToken(this.token);
            this.mInterceptor.setAppVersion(this.appVersion);
        }
        okHttpClient$Builder0.addInterceptor(this.mInterceptor);
        okHttpClient$Builder0.connectTimeout(16L, TimeUnit.SECONDS);
        okHttpClient$Builder0.writeTimeout(16L, TimeUnit.SECONDS);
        okHttpClient$Builder0.readTimeout(16L, TimeUnit.SECONDS);
        RtkServiceManager.sOkHttpClient = okHttpClient$Builder0.build();
        this.baseRetrofitBuilder().client(RtkServiceManager.sOkHttpClient);
        return this.retrofitBuilder;
    }

    public void setToken(String s) {
    }
}

