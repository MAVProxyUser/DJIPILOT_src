package com.google.android.gms.auth.api.signin;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

final class zaa implements Comparator {
    static final Comparator zaq;

    static {
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return GoogleSignInAccount.zaa(((Scope)object0), ((Scope)object1));
    }
}

