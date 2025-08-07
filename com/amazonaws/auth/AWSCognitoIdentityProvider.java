package com.amazonaws.auth;

import java.util.Map;

public interface AWSCognitoIdentityProvider extends AWSIdentityProvider {
    void clearListeners();

    String getIdentityId();

    String getIdentityPoolId();

    Map getLogins();

    void identityChanged(String arg1);

    boolean isAuthenticated();

    void registerIdentityChangedListener(IdentityChangedListener arg1);

    void setLogins(Map arg1);

    void unregisterIdentityChangedListener(IdentityChangedListener arg1);
}

