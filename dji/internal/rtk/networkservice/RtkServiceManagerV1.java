package dji.internal.rtk.networkservice;

import android.content.Context;
import dji.common.flightcontroller.rtk.NetworkServicePlanType;
import dji.common.flightcontroller.rtk.NetworkServicePlansState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.rtk.networkservice.cache.model.RtkOrderModelV1;
import dji.internal.rtk.view.PurchaseDialog.PaymentCallback;
import dji.internal.rtk.view.PurchaseDialog;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;

public class RtkServiceManagerV1 {
    static class Holder {
        private static final RtkServiceManagerV1 INSTANCE;

        static {
        }

        static RtkServiceManagerV1 access$000() {
            return Holder.INSTANCE;
        }
    }

    private SimpleDateFormat dateFormat;
    private RtkServiceV1 rtkService;

    private RtkServiceManagerV1() {
    }

    RtkServiceManagerV1(dji.internal.rtk.networkservice.RtkServiceManagerV1.1 rtkServiceManagerV1$10) {
    }

    static void access$200(RtkServiceManagerV1 rtkServiceManagerV10, String s) {
    }

    public void activateDJIPlan(String s, NetworkServicePlanType networkServicePlanType0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.rtk.networkservice.RtkServiceManagerV1.4 implements Consumer {
            final CompletionCallback val$callback;

            dji.internal.rtk.networkservice.RtkServiceManagerV1.4(RtkServiceManagerV1 rtkServiceManagerV10, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.accept(((Throwable)object0));
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public void checkOrder(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.rtk.networkservice.RtkServiceManagerV1.3 implements Consumer {
            final CompletionCallbackWith val$callback;

            dji.internal.rtk.networkservice.RtkServiceManagerV1.3(RtkServiceManagerV1 rtkServiceManagerV10, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public static RtkServiceManagerV1 getInstance() {
    }

    public RtkServiceV1 getService() {
    }

    static void lambda$activateDJIPlan$2(CompletionCallback commonCallbacks$CompletionCallback0, MGResponse mGResponse0) throws Exception {
    }

    public void lambda$checkOrder$1$RtkServiceManagerV1(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, MGResponse mGResponse0) throws Exception {
    }

    static void lambda$newOrder$0(PurchaseDialog purchaseDialog0, CompletionCallback commonCallbacks$CompletionCallback0, MGResponse mGResponse0) throws Exception {
    }

    private NetworkServicePlansState loadPlanRecordSuccess(RtkOrderModelV1 rtkOrderModelV10) {
    }

    public void newOrder(Context context0, String s, String s1, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {

        class dji.internal.rtk.networkservice.RtkServiceManagerV1.2 implements Consumer {
            final CompletionCallback val$callback;
            final PurchaseDialog val$dialog;

            dji.internal.rtk.networkservice.RtkServiceManagerV1.2(RtkServiceManagerV1 rtkServiceManagerV10, PurchaseDialog purchaseDialog0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }


        class dji.internal.rtk.networkservice.RtkServiceManagerV1.1 implements PaymentCallback {
            final CompletionCallback val$callback;

            dji.internal.rtk.networkservice.RtkServiceManagerV1.1(CompletionCallback commonCallbacks$CompletionCallback0) {
                RtkServiceManagerV1.this = rtkServiceManagerV10;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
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
        this.getService().paymentNotification("api/public/rtk/payments" + s.substring(s.indexOf("?"))).subscribeOn(Schedulers.io()).subscribe(new Consumer() {
            {
                RtkServiceManagerV1.this = rtkServiceManagerV10;
                super();
            }

            public void accept(MGResponse mGResponse0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }, new Consumer() {
            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        });
    }

    public void reset() {
    }
}

