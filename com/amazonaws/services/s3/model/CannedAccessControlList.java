package com.amazonaws.services.s3.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CannedAccessControlList extends Enum {
    private static final CannedAccessControlList[] $VALUES;
    public static final enum CannedAccessControlList AuthenticatedRead;
    public static final enum CannedAccessControlList AwsExecRead;
    public static final enum CannedAccessControlList BucketOwnerFullControl;
    public static final enum CannedAccessControlList BucketOwnerRead;
    public static final enum CannedAccessControlList LogDeliveryWrite;
    public static final enum CannedAccessControlList Private;
    public static final enum CannedAccessControlList PublicRead;
    public static final enum CannedAccessControlList PublicReadWrite;
    private final String cannedAclHeader;

    static {
        CannedAccessControlList.Private = new CannedAccessControlList("Private", 0, "private");
        CannedAccessControlList.PublicRead = new CannedAccessControlList("PublicRead", 1, "public-read");
        CannedAccessControlList.PublicReadWrite = new CannedAccessControlList("PublicReadWrite", 2, "public-read-write");
        CannedAccessControlList.AuthenticatedRead = new CannedAccessControlList("AuthenticatedRead", 3, "authenticated-read");
        CannedAccessControlList.LogDeliveryWrite = new CannedAccessControlList("LogDeliveryWrite", 4, "log-delivery-write");
        CannedAccessControlList.BucketOwnerRead = new CannedAccessControlList("BucketOwnerRead", 5, "bucket-owner-read");
        CannedAccessControlList.BucketOwnerFullControl = new CannedAccessControlList("BucketOwnerFullControl", 6, "bucket-owner-full-control");
        CannedAccessControlList.AwsExecRead = new CannedAccessControlList("AwsExecRead", 7, "aws-exec-read");
        CannedAccessControlList.$VALUES = new CannedAccessControlList[]{CannedAccessControlList.Private, CannedAccessControlList.PublicRead, CannedAccessControlList.PublicReadWrite, CannedAccessControlList.AuthenticatedRead, CannedAccessControlList.LogDeliveryWrite, CannedAccessControlList.BucketOwnerRead, CannedAccessControlList.BucketOwnerFullControl, CannedAccessControlList.AwsExecRead};
    }

    private CannedAccessControlList(String s, int v, String s1) {
    }

    @Override
    public String toString() {
    }

    public static CannedAccessControlList valueOf(String s) {
    }

    public static CannedAccessControlList[] values() {
    }
}

