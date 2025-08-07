package com.amazonaws.auth.policy.actions;

import com.amazonaws.auth.policy.Action;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SecurityTokenServiceActions extends Enum implements Action {
    private static final SecurityTokenServiceActions[] $VALUES;
    public static final enum SecurityTokenServiceActions AllSecurityTokenServiceActions;
    public static final enum SecurityTokenServiceActions AssumeRole;
    public static final enum SecurityTokenServiceActions AssumeRoleWithSAML;
    public static final enum SecurityTokenServiceActions AssumeRoleWithWebIdentity;
    public static final enum SecurityTokenServiceActions DecodeAuthorizationMessage;
    public static final enum SecurityTokenServiceActions GetAccessKeyInfo;
    public static final enum SecurityTokenServiceActions GetCallerIdentity;
    public static final enum SecurityTokenServiceActions GetFederationToken;
    public static final enum SecurityTokenServiceActions GetSessionToken;
    private final String action;

    static {
    }

    private SecurityTokenServiceActions(String s, int v, String s1) {
    }

    @Override  // com.amazonaws.auth.policy.Action
    public String getActionName() {
        return this.action;
    }

    public static SecurityTokenServiceActions valueOf(String s) {
    }

    public static SecurityTokenServiceActions[] values() {
    }
}

