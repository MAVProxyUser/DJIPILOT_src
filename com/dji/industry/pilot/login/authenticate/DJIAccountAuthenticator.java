package com.dji.industry.pilot.login.authenticate;

import android.accounts.AbstractAccountAuthenticator;
import android.accounts.Account;
import android.accounts.AccountAuthenticatorResponse;
import android.accounts.AccountManager;
import android.accounts.NetworkErrorException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.dji.industry.pilot.login.LoginActivity;

public class DJIAccountAuthenticator extends AbstractAccountAuthenticator {
    private final String TAG;
    private final Context mContext;

    public DJIAccountAuthenticator(Context context0) {
        super(context0);
        this.TAG = this.getClass().getSimpleName();
        this.mContext = context0;
    }

    @Override  // android.accounts.AbstractAccountAuthenticator
    public Bundle addAccount(AccountAuthenticatorResponse accountAuthenticatorResponse0, String s, String s1, String[] arr_s, Bundle bundle0) throws NetworkErrorException {
    }

    @Override  // android.accounts.AbstractAccountAuthenticator
    public Bundle confirmCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse0, Account account0, Bundle bundle0) throws NetworkErrorException {
        return null;
    }

    @Override  // android.accounts.AbstractAccountAuthenticator
    public Bundle editProperties(AccountAuthenticatorResponse accountAuthenticatorResponse0, String s) {
    }

    @Override  // android.accounts.AbstractAccountAuthenticator
    public Bundle getAuthToken(AccountAuthenticatorResponse accountAuthenticatorResponse0, Account account0, String s, Bundle bundle0) throws NetworkErrorException {
        if(!s.equals("Read only") && !s.equals("Full access")) {
            Bundle bundle1 = new Bundle();
            bundle1.putString("errorMessage", "invalid authTokenType");
            return bundle1;
        }
        String s1 = AccountManager.get(this.mContext).peekAuthToken(account0, s);
        if(!TextUtils.isEmpty(s1)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("authAccount", account0.name);
            bundle2.putString("accountType", account0.type);
            bundle2.putString("authtoken", s1);
            return bundle2;
        }
        Intent intent0 = new Intent(this.mContext, LoginActivity.class);
        intent0.putExtra("accountAuthenticatorResponse", accountAuthenticatorResponse0);
        Bundle bundle3 = new Bundle();
        bundle3.putParcelable("intent", intent0);
        return bundle3;
    }

    @Override  // android.accounts.AbstractAccountAuthenticator
    public String getAuthTokenLabel(String s) {
    }

    @Override  // android.accounts.AbstractAccountAuthenticator
    public Bundle hasFeatures(AccountAuthenticatorResponse accountAuthenticatorResponse0, Account account0, String[] arr_s) throws NetworkErrorException {
    }

    @Override  // android.accounts.AbstractAccountAuthenticator
    public Bundle updateCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse0, Account account0, String s, Bundle bundle0) throws NetworkErrorException {
        return null;
    }
}

