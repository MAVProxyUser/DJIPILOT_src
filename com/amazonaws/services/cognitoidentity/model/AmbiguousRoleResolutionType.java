package com.amazonaws.services.cognitoidentity.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AmbiguousRoleResolutionType extends Enum {
    private static final AmbiguousRoleResolutionType[] $VALUES;
    public static final enum AmbiguousRoleResolutionType AuthenticatedRole;
    public static final enum AmbiguousRoleResolutionType Deny;
    private static final Map enumMap;
    private String value;

    static {
    }

    private AmbiguousRoleResolutionType(String s, int v, String s1) {
    }

    public static AmbiguousRoleResolutionType fromValue(String s) {
    }

    @Override
    public String toString() {
    }

    public static AmbiguousRoleResolutionType valueOf(String s) {
    }

    public static AmbiguousRoleResolutionType[] values() {
        return (AmbiguousRoleResolutionType[])AmbiguousRoleResolutionType.$VALUES.clone();
    }
}

