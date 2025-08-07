package com.google.android.exoplayer.upstream;

import android.net.Uri;

public final class DataSpec {
    public static final int FLAG_ALLOW_GZIP;
    public final long absoluteStreamPosition;
    public final int flags;
    public final String key;
    public final long length;
    public final long position;
    public final byte[] postBody;
    public final Uri uri;

    public DataSpec(Uri uri0) {
    }

    public DataSpec(Uri uri0, int v) {
    }

    public DataSpec(Uri uri0, long v, long v1, long v2, String s, int v3) {
    }

    public DataSpec(Uri uri0, long v, long v1, String s) {
    }

    public DataSpec(Uri uri0, long v, long v1, String s, int v2) {
    }

    public DataSpec(Uri uri0, byte[] arr_b, long v, long v1, long v2, String s, int v3) {
    }

    @Override
    public String toString() {
    }
}

