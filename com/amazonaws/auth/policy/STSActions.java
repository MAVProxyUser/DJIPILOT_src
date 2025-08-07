package com.amazonaws.auth.policy;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class STSActions extends Enum implements Action {
    private static final STSActions[] $VALUES;
    public static final enum STSActions AssumeRole;
    public static final enum STSActions AssumeRoleWithWebIdentity;
    private final String action;

    static {
    }

    private STSActions(String s, int v, String s1) {
    }

    @Override  // com.amazonaws.auth.policy.Action
    public String getActionName() {
        return this.action;
    }

    public static STSActions valueOf(String s) {
    }

    public static STSActions[] values() {
    }
}

