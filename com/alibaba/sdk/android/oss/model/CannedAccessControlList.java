package com.alibaba.sdk.android.oss.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CannedAccessControlList extends Enum {
    private String ACLString;
    public static final enum CannedAccessControlList Default;
    public static final enum CannedAccessControlList Private;
    public static final enum CannedAccessControlList PublicRead;
    public static final enum CannedAccessControlList PublicReadWrite;
    private static final CannedAccessControlList[] boR;

    static {
        CannedAccessControlList.Private = new CannedAccessControlList("Private", 0, "private");
        CannedAccessControlList.PublicRead = new CannedAccessControlList("PublicRead", 1, "public-read");
        CannedAccessControlList.PublicReadWrite = new CannedAccessControlList("PublicReadWrite", 2, "public-read-write");
        CannedAccessControlList.Default = new CannedAccessControlList("Default", 3, "default");
        CannedAccessControlList.boR = new CannedAccessControlList[]{CannedAccessControlList.Private, CannedAccessControlList.PublicRead, CannedAccessControlList.PublicReadWrite, CannedAccessControlList.Default};
    }

    private CannedAccessControlList(String s, int v, String s1) {
    }

    public static CannedAccessControlList parseACL(String s) {
    }

    @Override
    public String toString() {
    }

    public static CannedAccessControlList valueOf(String s) {
    }

    public static CannedAccessControlList[] values() {
    }
}

