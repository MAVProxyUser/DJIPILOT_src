package com.google.android.gms.auth.api.signin;

import android.os.Bundle;
import java.util.List;

public interface GoogleSignInOptionsExtension {
    public static final int FITNESS;
    public static final int GAMES;

    int getExtensionType();

    List getImpliedScopes();

    Bundle toBundle();
}

