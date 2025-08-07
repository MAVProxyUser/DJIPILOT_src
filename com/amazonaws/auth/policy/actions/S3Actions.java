package com.amazonaws.auth.policy.actions;

import com.amazonaws.auth.policy.Action;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class S3Actions extends Enum implements Action {
    private static final S3Actions[] $VALUES;
    public static final enum S3Actions AbortMultipartUpload;
    public static final enum S3Actions AllS3Actions;
    public static final enum S3Actions CreateBucket;
    public static final enum S3Actions DeleteBucket;
    public static final enum S3Actions DeleteBucketPolicy;
    public static final enum S3Actions DeleteBucketWebsiteConfiguration;
    public static final enum S3Actions DeleteObject;
    public static final enum S3Actions DeleteObjectVersion;
    public static final enum S3Actions GetBucketAcl;
    public static final enum S3Actions GetBucketCrossOriginConfiguration;
    public static final enum S3Actions GetBucketLifecycleConfiguration;
    public static final enum S3Actions GetBucketLocation;
    public static final enum S3Actions GetBucketLogging;
    public static final enum S3Actions GetBucketNotificationConfiguration;
    public static final enum S3Actions GetBucketPolicy;
    public static final enum S3Actions GetBucketRequesterPays;
    public static final enum S3Actions GetBucketTagging;
    public static final enum S3Actions GetBucketVersioningConfiguration;
    public static final enum S3Actions GetBucketWebsiteConfiguration;
    public static final enum S3Actions GetObject;
    public static final enum S3Actions GetObjectAcl;
    public static final enum S3Actions GetObjectVersion;
    public static final enum S3Actions GetObjectVersionAcl;
    public static final enum S3Actions ListBucketMultipartUploads;
    public static final enum S3Actions ListBuckets;
    public static final enum S3Actions ListMultipartUploadParts;
    public static final enum S3Actions ListObjectVersions;
    public static final enum S3Actions ListObjects;
    public static final enum S3Actions PutObject;
    public static final enum S3Actions RestoreObject;
    public static final enum S3Actions SetBucketAcl;
    public static final enum S3Actions SetBucketCrossOriginConfiguration;
    public static final enum S3Actions SetBucketLifecycleConfiguration;
    public static final enum S3Actions SetBucketLogging;
    public static final enum S3Actions SetBucketNotificationConfiguration;
    public static final enum S3Actions SetBucketPolicy;
    public static final enum S3Actions SetBucketRequesterPays;
    public static final enum S3Actions SetBucketTagging;
    public static final enum S3Actions SetBucketVersioningConfiguration;
    public static final enum S3Actions SetBucketWebsiteConfiguration;
    public static final enum S3Actions SetObjectAcl;
    public static final enum S3Actions SetObjectVersionAcl;
    private final String action;

    static {
    }

    private S3Actions(String s, int v, String s1) {
    }

    @Override  // com.amazonaws.auth.policy.Action
    public String getActionName() {
    }

    public static S3Actions valueOf(String s) {
    }

    public static S3Actions[] values() {
    }
}

