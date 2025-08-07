package com.amazonaws.util;

import java.net.URI;
import java.util.regex.Pattern;

public class AwsHostNameUtils {
    private static final Pattern S3_ENDPOINT_PATTERN;

    static {
    }

    public static String localHostName() {
    }

    public static String parseRegionName(String s, String s1) {
    }

    @Deprecated
    public static String parseRegionName(URI uRI0) {
        return AwsHostNameUtils.parseRegionName(uRI0.getHost(), null);
    }

    private static String parseRegionNameByInternalConfig(String s) {
    }

    public static String parseServiceName(URI uRI0) {
    }

    private static String parseStandardRegionName(String s) {
    }
}

