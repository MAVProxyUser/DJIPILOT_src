package com.amazonaws.services.s3.internal;

import java.util.regex.Pattern;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BucketNameUtils extends Enum {
    private static final BucketNameUtils[] $VALUES;
    private static final Pattern IP_ADDRESS_PATTERN;
    private static final int MAX_BUCKET_NAME_LENGTH;
    private static final int MIN_BUCKET_NAME_LENGTH;

    static {
        BucketNameUtils.$VALUES = new BucketNameUtils[0];
        BucketNameUtils.IP_ADDRESS_PATTERN = Pattern.compile("(\\d+\\.){3}\\d+");
    }

    private BucketNameUtils(String s, int v) {
    }

    private static boolean exception(boolean z, String s) {
    }

    public static boolean isDNSBucketName(String s) {
    }

    public static boolean isValidV2BucketName(String s) {
    }

    private static boolean isValidV2BucketName(String s, boolean z) {
    }

    public static void validateBucketName(String s) {
    }

    public static BucketNameUtils valueOf(String s) {
    }

    public static BucketNameUtils[] values() {
    }
}

