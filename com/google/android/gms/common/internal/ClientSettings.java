package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.view.View;
import androidx.collection.ArraySet;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.signin.SignInOptions;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

public final class ClientSettings {
    public static final class Builder {
        private int zabt;
        private View zabu;
        private String zabv;
        private String zabw;
        private boolean zaby;
        private Map zaoc;
        private SignInOptions zaod;
        private ArraySet zaof;
        private Account zax;

        public final Builder addAllRequiredScopes(Collection collection0) {
        }

        public final Builder addRequiredScope(Scope scope0) {
        }

        public final ClientSettings build() {
            return new ClientSettings(this.zax, this.zaof, this.zaoc, this.zabt, this.zabu, this.zabv, this.zabw, this.zaod, this.zaby);
        }

        public final Builder enableSignInClientDisconnectFix() {
            this.zaby = true;
            return this;
        }

        public final Builder setAccount(Account account0) {
        }

        public final Builder setGravityForPopups(int v) {
        }

        public final Builder setOptionalApiSettingsMap(Map map0) {
        }

        public final Builder setRealClientClassName(String s) {
        }

        public final Builder setRealClientPackageName(String s) {
        }

        public final Builder setSignInOptions(SignInOptions signInOptions0) {
        }

        public final Builder setViewForPopups(View view0) {
        }
    }

    public static final class OptionalApiSettings {
        public final Set mScopes;

        public OptionalApiSettings(Set set0) {
        }
    }

    public static final String KEY_CLIENT_SESSION_ID;
    private final Set zabr;
    private final int zabt;
    private final View zabu;
    private final String zabv;
    private final String zabw;
    private final boolean zaby;
    private final Set zaob;
    private final Map zaoc;
    private final SignInOptions zaod;
    private Integer zaoe;
    private final Account zax;

    public ClientSettings(Account account0, Set set0, Map map0, int v, View view0, String s, String s1, SignInOptions signInOptions0) {
    }

    public ClientSettings(Account account0, Set set0, Map map0, int v, View view0, String s, String s1, SignInOptions signInOptions0, boolean z) {
    }

    public static ClientSettings createDefault(Context context0) {
        return new com.google.android.gms.common.api.GoogleApiClient.Builder(context0).buildClientSettings();
    }

    @Nullable
    public final Account getAccount() {
        return this.zax;
    }

    @Deprecated
    @Nullable
    public final String getAccountName() {
        return this.zax == null ? null : this.zax.name;
    }

    public final Account getAccountOrDefault() {
    }

    public final Set getAllRequestedScopes() {
    }

    public final Set getApplicableScopes(Api api0) {
    }

    @Nullable
    public final Integer getClientSessionId() {
        return this.zaoe;
    }

    public final int getGravityForPopups() {
        return this.zabt;
    }

    public final Map getOptionalApiSettings() {
    }

    public final String getRealClientClassName() {
    }

    public final String getRealClientPackageName() {
    }

    public final Set getRequiredScopes() {
    }

    public final SignInOptions getSignInOptions() {
    }

    public final View getViewForPopups() {
    }

    public final boolean isSignInClientDisconnectFixEnabled() {
    }

    public final void setClientSessionId(Integer integer0) {
    }
}

