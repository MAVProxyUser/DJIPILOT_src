package dji.sdk.useraccount;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import dji.common.error.DJIError;
import dji.common.error.DJIFlySafeError;
import dji.common.useraccount.UserAccountState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.useraccount.LoginVerifyController;
import dji.midware.util.NetworkUtils;
import dji.sdk.flightcontroller.FlyZoneManager;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.List;

public class UserAccountManager {
    public interface UserAccountStateChangeListener {
        void onUserAccountStateChanged(UserAccountState arg1, UserAccountInformation arg2);
    }

    private SharedPreferences.Editor editor;
    private FlyZoneManager flyZoneManager;
    private static UserAccountManager instance;
    private SharedPreferences sharedPref;
    private CompositeSubscription subscription;
    private List userAccountStateChangeListenerList;

    static {
    }

    static void access$000(UserAccountManager userAccountManager0) {
    }

    static void access$100(UserAccountManager userAccountManager0) {
        userAccountManager0.updateInternalUserAccountState();
    }

    public void addUserAccountStateChangeListener(UserAccountStateChangeListener userAccountManager$UserAccountStateChangeListener0) {
    }

    public void destroy() {
    }

    public static UserAccountManager getInstance() {
    }

    public void getLoggedInDJIUserAccountName(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public UserAccountState getUserAccountState() {
    }

    public void logIntoDJIUserAccount(Context context0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void logIntoDJIUserAccount(Context context0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, boolean z) {
        UserAccountState userAccountState0 = LoginVerifyController.getInstance().getUserAccountState();
        if(userAccountState0 == UserAccountState.AUTHORIZED) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, userAccountState0);
            return;
        }
        if(!NetworkUtils.isOnline()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.NO_NETWORK);
            return;
        }
        LoginVerifyController.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, commonCallbacks$CompletionCallbackWith0, z);
    }

    public void loginOut(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void loginSuccess(String s, String s1, String s2) {
        LoginVerifyController.getInstance().loginSuccess(s, s1, s2);
    }

    public void logoutOfDJIUserAccount(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(LoginVerifyController.getInstance().getUserAccountState() == UserAccountState.NOT_LOGGED_IN) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIFlySafeError.NOT_LOGGED_IN);
            return;
        }
        if(!NetworkUtils.isOnline()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.NO_NETWORK);
            return;
        }
        LoginVerifyController.getInstance().reset(commonCallbacks$CompletionCallback0);
    }

    public void removeUserAccountStateChangeListener(UserAccountStateChangeListener userAccountManager$UserAccountStateChangeListener0) {
    }

    private void updateInternalUserAccountState() {
    }

    private void userAccountStateChangeEvent() {
    }
}

