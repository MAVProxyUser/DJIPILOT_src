package com.google.android.exoplayer.dash.mpd;

import android.net.Uri;

public final class RangedUri {
    private final String baseUri;
    private int hashCode;
    public final long length;
    private final String referenceUri;
    public final long start;

    public RangedUri(String s, String s1, long v, long v1) {
    }

    public RangedUri attemptMerge(RangedUri rangedUri0) {
        if(rangedUri0 != null && (this.getUriString().equals(rangedUri0.getUriString()))) {
            long v = this.length;
            long v1 = -1L;
            if(v != -1L) {
                long v2 = this.start;
                if(v2 + v == rangedUri0.start) {
                    String s = this.baseUri;
                    String s1 = this.referenceUri;
                    long v3 = rangedUri0.length;
                    if(v3 != -1L) {
                        v1 = v + v3;
                    }
                    return new RangedUri(s, s1, v2, v1);
                }
            }
            long v4 = rangedUri0.length;
            if(v4 != -1L) {
                long v5 = rangedUri0.start;
                if(v5 + v4 == this.start) {
                    String s2 = this.baseUri;
                    String s3 = this.referenceUri;
                    long v6 = this.length;
                    if(v6 != -1L) {
                        v1 = v4 + v6;
                    }
                    return new RangedUri(s2, s3, v5, v1);
                }
            }
        }
        return null;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Uri getUri() {
    }

    public String getUriString() {
    }

    @Override
    public int hashCode() {
        if(this.hashCode == 0) {
            int v = this.getUriString().hashCode();
            this.hashCode = ((0x20F + ((int)this.start)) * 0x1F + ((int)this.length)) * 0x1F + v;
        }
        return this.hashCode;
    }
}

