package com.amazonaws.services.s3.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class GroupGrantee extends Enum implements Grantee {
    private static final GroupGrantee[] $VALUES;
    public static final enum GroupGrantee AllUsers;
    public static final enum GroupGrantee AuthenticatedUsers;
    public static final enum GroupGrantee LogDelivery;
    private String groupUri;

    static {
    }

    private GroupGrantee(String s, int v, String s1) {
    }

    @Override  // com.amazonaws.services.s3.model.Grantee
    public String getIdentifier() {
    }

    @Override  // com.amazonaws.services.s3.model.Grantee
    public String getTypeIdentifier() {
    }

    public static GroupGrantee parseGroupGrantee(String s) {
    }

    @Override  // com.amazonaws.services.s3.model.Grantee
    public void setIdentifier(String s) {
    }

    @Override
    public String toString() {
    }

    public static GroupGrantee valueOf(String s) {
    }

    public static GroupGrantee[] values() {
    }
}

