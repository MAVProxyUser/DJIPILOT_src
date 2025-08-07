package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.api.Api.ApiOptions.Optional;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public class GoogleSignInOptions extends AbstractSafeParcelable implements Optional, ReflectedParcelable {
    public static final class Builder {
        private Set mScopes;
        private boolean zaaa;
        private String zaab;
        private String zaac;
        private Map zaag;
        private Account zax;
        private boolean zay;
        private boolean zaz;

        public Builder() {
        }

        public Builder(GoogleSignInOptions googleSignInOptions0) {
        }

        public final Builder addExtension(GoogleSignInOptionsExtension googleSignInOptionsExtension0) {
        }

        public final GoogleSignInOptions build() {
        }

        public final Builder requestEmail() {
        }

        public final Builder requestId() {
        }

        public final Builder requestIdToken(String s) {
        }

        public final Builder requestProfile() {
            this.mScopes.add(GoogleSignInOptions.zar);
            return this;
        }

        public final Builder requestScopes(Scope scope0, Scope[] arr_scope) {
            this.mScopes.add(scope0);
            this.mScopes.addAll(Arrays.asList(arr_scope));
            return this;
        }

        public final Builder requestServerAuthCode(String s) {
        }

        public final Builder requestServerAuthCode(String s, boolean z) {
        }

        public final Builder setAccountName(String s) {
        }

        public final Builder setHostedDomain(String s) {
        }

        private final String zac(String s) {
        }
    }

    public static final Parcelable.Creator CREATOR;
    public static final GoogleSignInOptions DEFAULT_GAMES_SIGN_IN;
    public static final GoogleSignInOptions DEFAULT_SIGN_IN;
    private final int versionCode;
    private final boolean zaaa;
    private String zaab;
    private String zaac;
    private ArrayList zaad;
    private Map zaae;
    private static Comparator zaaf;
    public static final Scope zar;
    public static final Scope zas;
    public static final Scope zat;
    public static final Scope zau;
    public static final Scope zav;
    private final ArrayList zaw;
    private Account zax;
    private boolean zay;
    private final boolean zaz;

    static {
    }

    GoogleSignInOptions(int v, ArrayList arrayList0, Account account0, boolean z, boolean z1, boolean z2, String s, String s1, ArrayList arrayList1) {
    }

    private GoogleSignInOptions(int v, ArrayList arrayList0, Account account0, boolean z, boolean z1, boolean z2, String s, String s1, Map map0) {
    }

    GoogleSignInOptions(int v, ArrayList arrayList0, Account account0, boolean z, boolean z1, boolean z2, String s, String s1, Map map0, zac zac0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Account getAccount() {
    }

    public ArrayList getExtensions() {
    }

    public Scope[] getScopeArray() {
    }

    public ArrayList getScopes() {
    }

    public String getServerClientId() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isForceCodeForRefreshToken() {
        return this.zaaa;
    }

    public boolean isIdTokenRequested() {
    }

    public boolean isServerAuthCodeRequested() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    static ArrayList zaa(GoogleSignInOptions googleSignInOptions0) {
    }

    private static Map zaa(List list0) {
    }

    public static GoogleSignInOptions zab(String s) throws JSONException {
    }

    static Map zab(List list0) {
    }

    static boolean zab(GoogleSignInOptions googleSignInOptions0) {
    }

    static boolean zac(GoogleSignInOptions googleSignInOptions0) {
    }

    private final JSONObject zad() {
    }

    static boolean zad(GoogleSignInOptions googleSignInOptions0) {
    }

    static String zae(GoogleSignInOptions googleSignInOptions0) {
    }

    public final String zae() {
    }

    static Account zaf(GoogleSignInOptions googleSignInOptions0) {
    }

    static String zag(GoogleSignInOptions googleSignInOptions0) {
        return googleSignInOptions0.zaac;
    }

    static ArrayList zah(GoogleSignInOptions googleSignInOptions0) {
        return googleSignInOptions0.zaad;
    }
}

