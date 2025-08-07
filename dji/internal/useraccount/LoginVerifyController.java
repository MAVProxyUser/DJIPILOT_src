package dji.internal.useraccount;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeEvent;
import dji.common.useraccount.UserAccountState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.fr.model.FRObject.AppBehavior;
import dji.midware.util.DJIEventBusUtil;
import dji.pilot.flyunlimit.interfaces.DJIUnlimitCallback;
import dji.thirdparty.afinal.http.AjaxCallBack;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.util.Calendar;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

public class LoginVerifyController {
    static class SingletonHolder {
        private static final LoginVerifyController jMY;

        static {
        }

        static LoginVerifyController dgI() {
        }
    }

    public static final class UserAccountStateChangeEvent {
    }

    public interface UserAccountStateUpdatedListener {
        void onUpdate(UserAccountState arg1);
    }

    private static final String TAG;
    private String countryCode;
    private Handler elz;
    private static final String exc;
    private Handler handler;
    private boolean init;
    private volatile UserAccountState jMC;
    public static final boolean jME;
    private static final String jMF;
    private String jMG;
    private static final String jMH;
    private static final boolean jMI;
    private CompletionCallbackWith jMJ;
    private CompletionCallback jMK;
    private static final int jML;
    private static final int jMM;
    private static final int jMN;
    private static final int jMO;
    private UserAccountInfo jMP;
    private CopyOnWriteArrayList jMQ;
    private final Object jMR;
    private Runnable jMS;

    private LoginVerifyController() {
    }

    LoginVerifyController(dji.internal.useraccount.LoginVerifyController.1 loginVerifyController$10) {
    }

    public void Kkkkkkkkkkk(String s, String s1, String s2) {
        if(this.jMC == UserAccountState.NOT_AUTHORIZED || this.jMC == UserAccountState.NOT_LOGGED_IN || this.jMC == UserAccountState.UNKNOWN) {
            Object object0 = this.jMR;
            synchronized(object0) {
                if((TextUtils.isEmpty(this.jMP.account)) || (TextUtils.isEmpty(this.jMP.userID))) {
                    this.jMP.token = s;
                    this.jMP.account = s1;
                    this.jMP.userID = s2;
                    Calendar calendar0 = Calendar.getInstance();
                    calendar0.add(2, 3);
                    UserAccountInfo userAccountInfo0 = this.jMP;
                    userAccountInfo0.expiredTime = calendar0.getTimeInMillis();
                }
                this.jMP.isVerified = true;
            }
            this.dgC();
            this.dgz();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
        this.elz.post(new Runnable(context0, z) {
            final LoginVerifyController jMT;
            final Context jMU;
            final boolean jMV;

            {
                LoginVerifyController.this = loginVerifyController0;
                this.jMU = context0;
                this.jMV = z;
                super();
            }

            @Override
            public void run() {
            }
        });
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0) {
    }

    static CopyOnWriteArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0) {
        return loginVerifyController0.jMQ;
    }

    static CompletionCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0) {
    }

    static UserAccountState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0) {
        return loginVerifyController0.jMC;
    }

    static UserAccountInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0, UserAccountInfo userAccountInfo0) {
        loginVerifyController0.jMP = userAccountInfo0;
        return userAccountInfo0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountStateUpdatedListener loginVerifyController$UserAccountStateUpdatedListener0) {
    }

    static CompletionCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static CompletionCallbackWith Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0, Context context0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0, UserAccountInfo userAccountInfo0) {
        loginVerifyController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(userAccountInfo0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController loginVerifyController0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Context context0, boolean z1) {

        class dji.internal.useraccount.LoginVerifyController.5 implements DJIUnlimitCallback {
            final LoginVerifyController jMT;
            final Context jMU;
            final boolean jMV;
            final boolean jMW;

            dji.internal.useraccount.LoginVerifyController.5(LoginVerifyController loginVerifyController0, boolean z, Context context0, boolean z1) {
            }

            @Override  // dji.pilot.flyunlimit.interfaces.DJIUnlimitCallback
            public void dgG() {
            }

            @Override  // dji.pilot.flyunlimit.interfaces.DJIUnlimitCallback
            public void dgH() {
            }

            @Override  // dji.pilot.flyunlimit.interfaces.DJIUnlimitCallback
            public void onSuccess() {
                String s = this.jMT.jMP.token;
                String s1 = this.jMT.jMP.account;
                String s2 = this.jMT.jMP.userID;
                this.jMT.Kkkkkkkkkkk(s, s1, s2);
            }

            @Override  // dji.pilot.flyunlimit.interfaces.DJIUnlimitCallback
            public void wU(String s) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountStateUpdatedListener loginVerifyController$UserAccountStateUpdatedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, DJIUnlimitCallback dJIUnlimitCallback0, Context context0) {

        class dji.internal.useraccount.LoginVerifyController.7 extends AjaxCallBack {
            final LoginVerifyController jMT;
            final DJIUnlimitCallback jMX;

            dji.internal.useraccount.LoginVerifyController.7(LoginVerifyController loginVerifyController0, DJIUnlimitCallback dJIUnlimitCallback0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    public void destroy() {
        DJIEventBusUtil.fj(this);
        Object object0 = this.jMR;
        synchronized(object0) {
            this.jMP = null;
            this.jMJ = null;
        }
        this.jMQ.clear();
    }

    public UserAccountInfo dgA() {
    }

    private UserAccountInfo dgB() {
    }

    private void dgC() {
    }

    private void dgD() {
        DJIEventBusUtil.getDefault().post(AppBehavior.USER_CHANGE);
    }

    private void dgE() {
    }

    private void dgF() {

        class dji.internal.useraccount.LoginVerifyController.6 implements Callback {
            final LoginVerifyController jMT;

            dji.internal.useraccount.LoginVerifyController.6() {
                LoginVerifyController.this = loginVerifyController0;
                super();
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
                String s = response0.body().string();
                try {
                    if(!"0".equals(new JSONObject(s).getString("code"))) {
                        LoginVerifyController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController.this, true);
                        return;
                    }
                    LoginVerifyController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginVerifyController.this, false);
                }
                catch(Exception unused_ex) {
                }
            }
        }

    }

    private void dgz() {
    }

    public static LoginVerifyController getInstance() {
    }

    public UserAccountState getUserAccountState() {
    }

    public void init() {
    }

    public void loginSuccess(String s, String s1, String s2) {
    }

    public void onEvent3BackgroundThread(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
    }

    private void qj(boolean z) {
    }

    public void reset(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.useraccount.LoginVerifyController.3 implements Callback {
            final LoginVerifyController jMT;
            final CompletionCallback val$callback;

            dji.internal.useraccount.LoginVerifyController.3(CompletionCallback commonCallbacks$CompletionCallback0) {
                LoginVerifyController.this = loginVerifyController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        }

    }

    public String wS(String s) {
    }

    private String wT(String s) {
    }

    class dji.internal.useraccount.LoginVerifyController.1 implements Runnable {
        final LoginVerifyController jMT;

        dji.internal.useraccount.LoginVerifyController.1(LoginVerifyController loginVerifyController0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.internal.useraccount.LoginVerifyController.2 extends Handler {
        final LoginVerifyController jMT;

        dji.internal.useraccount.LoginVerifyController.2(LoginVerifyController loginVerifyController0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }


    class dji.internal.useraccount.LoginVerifyController.8 {
        static final int[] $SwitchMap$dji$common$useraccount$UserAccountState;

        static {
            dji.internal.useraccount.LoginVerifyController.8.$SwitchMap$dji$common$useraccount$UserAccountState = new int[UserAccountState.values().length];
            try {
                dji.internal.useraccount.LoginVerifyController.8.$SwitchMap$dji$common$useraccount$UserAccountState[UserAccountState.TOKEN_OUT_OF_DATE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.useraccount.LoginVerifyController.8.$SwitchMap$dji$common$useraccount$UserAccountState[UserAccountState.NOT_LOGGED_IN.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.useraccount.LoginVerifyController.8.$SwitchMap$dji$common$useraccount$UserAccountState[UserAccountState.NOT_AUTHORIZED.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.useraccount.LoginVerifyController.8.$SwitchMap$dji$common$useraccount$UserAccountState[UserAccountState.AUTHORIZED.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

