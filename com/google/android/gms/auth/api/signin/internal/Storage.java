package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.Lock;
import javax.annotation.Nullable;
import org.json.JSONException;

public class Storage {
    private static final Lock zaaj;
    private static Storage zaak;
    private final Lock zaal;
    private final SharedPreferences zaam;

    static {
    }

    private Storage(Context context0) {
    }

    public void clear() {
    }

    public static Storage getInstance(Context context0) {
    }

    public GoogleSignInAccount getSavedDefaultGoogleSignInAccount() {
    }

    @Nullable
    public GoogleSignInOptions getSavedDefaultGoogleSignInOptions() {
        return this.zae(this.zaf("defaultGoogleSignInAccount"));
    }

    public String getSavedRefreshToken() {
    }

    public void saveDefaultGoogleSignInAccount(GoogleSignInAccount googleSignInAccount0, GoogleSignInOptions googleSignInOptions0) {
    }

    private final void zaa(String s, String s1) {
    }

    private static String zab(String s, String s1) {
    }

    @Nullable
    private final GoogleSignInAccount zad(String s) {
        if(TextUtils.isEmpty(s)) {
            return null;
        }
        String s1 = this.zaf(Storage.zab("googleSignInAccount", s));
        if(s1 != null) {
            try {
                return GoogleSignInAccount.zaa(s1);
            }
            catch(JSONException unused_ex) {
                return null;
            }
        }
        return null;
    }

    private final GoogleSignInOptions zae(String s) {
    }

    @Nullable
    private final String zaf(String s) {
        String s1;
        this.zaal.lock();
        try {
            s1 = this.zaam.getString(s, null);
        }
        catch(Throwable throwable0) {
            this.zaal.unlock();
            throw throwable0;
        }
        this.zaal.unlock();
        return s1;
    }

    public final void zaf() {
    }

    private final void zag(String s) {
    }
}

