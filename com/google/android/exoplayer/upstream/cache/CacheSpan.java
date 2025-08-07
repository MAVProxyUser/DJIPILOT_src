package com.google.android.exoplayer.upstream.cache;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class CacheSpan implements Comparable {
    private static final Pattern CACHE_FILE_PATTERN_V1;
    private static final Pattern CACHE_FILE_PATTERN_V2;
    private static final String SUFFIX;
    public final File file;
    public final boolean isCached;
    public final String key;
    public final long lastAccessTimestamp;
    public final long length;
    public final long position;

    static {
    }

    CacheSpan(String s, long v, long v1, boolean z, long v2, File file0) {
    }

    public int compareTo(CacheSpan cacheSpan0) {
    }

    @Override
    public int compareTo(Object object0) {
    }

    public static CacheSpan createCacheEntry(File file0) {
    }

    private static CacheSpan createCacheEntry(String s, long v, long v1, File file0) {
    }

    public static CacheSpan createClosedHole(String s, long v, long v1) {
    }

    public static CacheSpan createLookup(String s, long v) {
    }

    public static CacheSpan createOpenHole(String s, long v) {
    }

    public static File getCacheFileName(File file0, String s, long v, long v1) {
    }

    public boolean isOpenEnded() {
    }

    public CacheSpan touch() {
    }

    static File upgradeIfNeeded(File file0) {
        String s = file0.getName();
        Matcher matcher0 = CacheSpan.CACHE_FILE_PATTERN_V1.matcher(s);
        if(!matcher0.matches()) {
            return file0;
        }
        String s1 = matcher0.group(1);
        File file1 = CacheSpan.getCacheFileName(file0.getParentFile(), s1, Long.parseLong(matcher0.group(2)), Long.parseLong(matcher0.group(3)));
        file0.renameTo(file1);
        return file1;
    }
}

