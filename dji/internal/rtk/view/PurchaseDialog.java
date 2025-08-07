package dji.internal.rtk.view;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.lang.ref.WeakReference;

public class PurchaseDialog extends Dialog implements View.OnClickListener {
    final class CommonWebViewClient extends WebViewClient {
        final PurchaseDialog jMd;

        private CommonWebViewClient(PurchaseDialog purchaseDialog0) {
        }

        CommonWebViewClient(PurchaseDialog purchaseDialog0, dji.internal.rtk.view.PurchaseDialog.1 purchaseDialog$10) {
        }

        @Override  // android.webkit.WebViewClient
        public void onPageFinished(WebView webView0, String s) {
        }

        @Override  // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
        }
    }

    public interface PaymentCallback {
        void onCancel();

        void onSuccess(String arg1);
    }

    private static final String TAG;
    private static final String jLY;
    private static final String jLZ;
    private boolean jMa;
    private PaymentCallback jMb;
    private WebView jMc;

    public PurchaseDialog(Context context0) {
        this(context0, false);
    }

    public PurchaseDialog(Context context0, boolean z) {
        super(((Context)new WeakReference(context0).get()));
        this.jMa = false;
        this.O0000(context0);
        this.jMa = z;
    }

    private void O0000(Context context0) {

        class dji.internal.rtk.view.PurchaseDialog.1 implements Application.ActivityLifecycleCallbacks {
            final Application cgd;
            final PurchaseDialog jMd;
            final Context val$context;

            dji.internal.rtk.view.PurchaseDialog.1(PurchaseDialog purchaseDialog0, Context context0, Application application0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity0, Bundle bundle0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity0) {
            }
        }

    }

    static WebView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PurchaseDialog purchaseDialog0) {
    }

    static PaymentCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PurchaseDialog purchaseDialog0) {
        return purchaseDialog0.jMb;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PaymentCallback purchaseDialog$PaymentCallback0) {
    }

    public void ag(Throwable throwable0) {
    }

    public void dgn() {
        this.dismiss();
    }

    private void init() {

        class dji.internal.rtk.view.PurchaseDialog.2 implements DialogInterface.OnDismissListener {
            final PurchaseDialog jMd;

            dji.internal.rtk.view.PurchaseDialog.2(PurchaseDialog purchaseDialog0) {
            }

            @Override  // android.content.DialogInterface$OnDismissListener
            public void onDismiss(DialogInterface dialogInterface0) {
            }
        }

    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.init();
        ResizeUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.jMa);
    }

    public void wN(String s) {
    }
}

