package dji.internal.useraccount.view;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View.OnClickListener;
import android.view.View;
import android.webkit.HttpAuthHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import dji.common.useraccount.UserAccountState;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.useraccount.LoginVerifyController;
import dji.pilot.flyunlimit.interfaces.DJIUnlimitCallback;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Objects;
import org.json.JSONObject;

public class LoginVerifyDialog extends Dialog implements View.OnClickListener {
    final class CommonWebViewClient extends WebViewClient {
        final LoginVerifyDialog jNw;

        private CommonWebViewClient(LoginVerifyDialog loginVerifyDialog0) {
        }

        CommonWebViewClient(LoginVerifyDialog loginVerifyDialog0, dji.internal.useraccount.view.LoginVerifyDialog.1 loginVerifyDialog$10) {
        }

        @Override  // android.webkit.WebViewClient
        public void onPageFinished(WebView webView0, String s) {
        }

        @Override  // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView0, HttpAuthHandler httpAuthHandler0, String s, String s1) {
        }

        @Override  // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
        }

        @Override  // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
        }
    }

    private static final String TAG;
    private static final String eGE;
    public static final String eGF;
    public static final String eGH;
    private static final String eGJ;
    private CompletionCallbackWith jMJ;
    private boolean jMa;
    private WebView jMc;
    private static int jMe;
    private static int jMf;
    public static final String jNq;
    public static final String jNr;
    public static final String jNs;
    public static final String jNt;
    public static final String jNu;
    private String jNv;
    private Context mContext;

    static {
    }

    public LoginVerifyDialog(Context context0) {
    }

    public LoginVerifyDialog(Context context0, boolean z, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        super(((Context)new WeakReference(context0).get()));
        this.jNv = "";
        this.jMa = false;
        this.O0000(context0);
        this.jMa = z;
        this.jMJ = commonCallbacks$CompletionCallbackWith0;
        this.mContext = context0;
    }

    private void Kkkkkkkkkk(String s, String s1, String s2) {

        class dji.internal.useraccount.view.LoginVerifyDialog.4 implements DJIUnlimitCallback {
            final String cRq;
            final LoginVerifyDialog jNw;
            final String jNx;
            final String jNy;

            dji.internal.useraccount.view.LoginVerifyDialog.4(LoginVerifyDialog loginVerifyDialog0, String s, String s1, String s2) {
            }

            @Override  // dji.pilot.flyunlimit.interfaces.DJIUnlimitCallback
            public void dgG() {
                LoginVerifyController.getInstance().Kkkkkkkkkkk(this.cRq, this.jNx, this.jNy);
                LoginVerifyDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jNw);
            }

            @Override  // dji.pilot.flyunlimit.interfaces.DJIUnlimitCallback
            public void dgH() {
            }

            @Override  // dji.pilot.flyunlimit.interfaces.DJIUnlimitCallback
            public void onSuccess() {
                LoginVerifyController.getInstance().Kkkkkkkkkkk(this.cRq, this.jNx, this.jNy);
                LoginVerifyDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jNw);
            }

            @Override  // dji.pilot.flyunlimit.interfaces.DJIUnlimitCallback
            public void wU(String s) {
            }
        }

    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(Uri uri0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Uri uri0) {
    }

    private void O0000(Context context0) {

        class dji.internal.useraccount.view.LoginVerifyDialog.1 implements Application.ActivityLifecycleCallbacks {
            final Application cgd;
            final LoginVerifyDialog jNw;
            final Context val$context;

            dji.internal.useraccount.view.LoginVerifyDialog.1(LoginVerifyDialog loginVerifyDialog0, Context context0, Application application0) {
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

    private boolean QF() {
    }

    private void Wwwwww(Uri uri0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyDialog loginVerifyDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyDialog loginVerifyDialog0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountState userAccountState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyDialog loginVerifyDialog0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyDialog loginVerifyDialog0) {
    }

    static WebView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyDialog loginVerifyDialog0) {
        return loginVerifyDialog0.jMc;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyDialog loginVerifyDialog0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, String s) {
        if(uri0.getQueryParameterNames().contains("cb")) {
            String s1 = uri0.getQueryParameter("cb");
            this.jMc.evaluateJavascript("javascript:jsbridge." + s1 + "(\'" + s + "\')", -..Lambda.LoginVerifyDialog.jvbidYw3xs6ADaH9sn99AlBTiNE.INSTANCE);
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyDialog loginVerifyDialog0, String s, String s1, String s2) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebResourceRequest webResourceRequest0) {
        if(Build.VERSION.SDK_INT < 21) {
            return true;
        }
        Uri uri0 = webResourceRequest0.getUrl();
        if(Objects.equals(uri0.getScheme(), "jsbridge")) {
            String s = uri0.getAuthority();
            if("initPage".equals(s)) {
                this.Wwwwww(uri0);
                return true;
            }
            if("verifySuccess".equals(s)) {
                this.Kkkkkkkkkkkkkkkkkkkkkkkkk(uri0);
                return true;
            }
            if("closePage".equals(s)) {
                this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(uri0);
            }
            return true;
        }
        return false;
    }

    private void dgL() {
    }

    private void dgM() {

        class dji.internal.useraccount.view.LoginVerifyDialog.3 implements Callback {
            final LoginVerifyDialog jNw;

            dji.internal.useraccount.view.LoginVerifyDialog.3(LoginVerifyDialog loginVerifyDialog0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
                String s = response0.body().string();
                try {
                    String s1 = new JSONObject(s).getString("items");
                    JSONObject jSONObject0 = new JSONObject(s1.substring(1, s1.length() - 1));
                    String s2 = jSONObject0.getString("token");
                    String s3 = jSONObject0.getString("user_id");
                    String s4 = jSONObject0.getString("register_phone");
                    String s5 = jSONObject0.getString("email");
                    String s6 = (TextUtils.isEmpty(s4)) || (s4.equals("null")) ? s5 : s4;
                    LoginVerifyController.getInstance().loginSuccess(s2, s6, s3);
                    LoginVerifyDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jNw, s2, s6, s3);
                }
                catch(Exception exception0) {
                    exception0.printStackTrace();
                    LoginVerifyDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jNw);
                }
            }
        }

    }

    private void dgN() {
    }

    private void dgO() {
    }

    private static boolean dgP() {
        return Locale.getDefault().getLanguage().equals("zh");
    }

    private boolean dgQ() {
        return Build.VERSION.SDK_INT >= 21;
    }

    private void dgn() {
    }

    @Override  // android.app.Dialog
    public void dismiss() {
    }

    private void init() {

        class dji.internal.useraccount.view.LoginVerifyDialog.2 implements DialogInterface.OnDismissListener {
            final LoginVerifyDialog jNw;

            dji.internal.useraccount.view.LoginVerifyDialog.2(LoginVerifyDialog loginVerifyDialog0) {
            }

            @Override  // android.content.DialogInterface$OnDismissListener
            public void onDismiss(DialogInterface dialogInterface0) {
            }
        }

    }

    public static void lambda$jvbidYw3xs6ADaH9sn99AlBTiNE(String s) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.init();
        this.dgL();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController.getInstance().getUserAccountState());
    }

    private static void wX(String s) {
    }

    class dji.internal.useraccount.view.LoginVerifyDialog.5 {
        static final int[] $SwitchMap$dji$common$useraccount$UserAccountState;

        static {
            dji.internal.useraccount.view.LoginVerifyDialog.5.$SwitchMap$dji$common$useraccount$UserAccountState = new int[UserAccountState.values().length];
            try {
                dji.internal.useraccount.view.LoginVerifyDialog.5.$SwitchMap$dji$common$useraccount$UserAccountState[UserAccountState.NOT_LOGGED_IN.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.useraccount.view.LoginVerifyDialog.5.$SwitchMap$dji$common$useraccount$UserAccountState[UserAccountState.TOKEN_OUT_OF_DATE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.useraccount.view.LoginVerifyDialog.5.$SwitchMap$dji$common$useraccount$UserAccountState[UserAccountState.NOT_AUTHORIZED.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

