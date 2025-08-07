package com.amazonaws.services.s3;

import java.net.URI;
import java.util.regex.Pattern;

public class AmazonS3URI {
    private static final Pattern ENDPOINT_PATTERN;
    private static final Pattern VERSION_ID_PATTERN;
    private final String bucket;
    private final boolean isPathStyle;
    private final String key;
    private final String region;
    private final URI uri;
    private final String versionId;

    static {
    }

    public AmazonS3URI(String s) {
    }

    public AmazonS3URI(String s, boolean z) {
    }

    public AmazonS3URI(URI uRI0) {
    }

    private AmazonS3URI(URI uRI0, boolean z) {
    }

    private static void appendDecoded(StringBuilder stringBuilder0, String s, int v) {
    }

    private static String decode(String s) {
        if(s == null) {
            return null;
        }
        for(int v = 0; v < s.length(); ++v) {
            if(s.charAt(v) == 37) {
                return AmazonS3URI.decode(s, v);
            }
        }
        return s;
    }

    private static String decode(String s, int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    private static int fromHex(char c) {
    }

    public String getBucket() {
    }

    public String getKey() {
    }

    public String getRegion() {
    }

    public URI getURI() {
    }

    public String getVersionId() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isPathStyle() {
    }

    private static String parseVersionId(String s) {
    }

    private static String preprocessUrlStr(String s, boolean z) {
    }

    @Override
    public String toString() {
    }
}

