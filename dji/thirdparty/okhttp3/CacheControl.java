package dji.thirdparty.okhttp3;

import java.util.concurrent.TimeUnit;

public final class CacheControl {
    public static final class Builder {
        boolean immutable;
        int maxAgeSeconds;
        int maxStaleSeconds;
        int minFreshSeconds;
        boolean noCache;
        boolean noStore;
        boolean noTransform;
        boolean onlyIfCached;

        public CacheControl build() {
        }

        public Builder immutable() {
        }

        public Builder maxAge(int v, TimeUnit timeUnit0) {
        }

        public Builder maxStale(int v, TimeUnit timeUnit0) {
            if(v >= 0) {
                long v1 = timeUnit0.toSeconds(((long)v));
                this.maxStaleSeconds = v1 <= 0x7FFFFFFFL ? ((int)v1) : 0x7FFFFFFF;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + v);
        }

        public Builder minFresh(int v, TimeUnit timeUnit0) {
        }

        public Builder noCache() {
        }

        public Builder noStore() {
        }

        public Builder noTransform() {
        }

        public Builder onlyIfCached() {
        }
    }

    public static final CacheControl FORCE_CACHE;
    public static final CacheControl FORCE_NETWORK;
    String headerValue;
    private final boolean immutable;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean noTransform;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;

    static {
    }

    CacheControl(Builder cacheControl$Builder0) {
    }

    private CacheControl(boolean z, boolean z1, int v, int v1, boolean z2, boolean z3, boolean z4, int v2, int v3, boolean z5, boolean z6, boolean z7, String s) {
    }

    private String headerValue() {
    }

    public boolean immutable() {
        return this.immutable;
    }

    public boolean isPrivate() {
        return this.isPrivate;
    }

    public boolean isPublic() {
    }

    public int maxAgeSeconds() {
    }

    public int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    public int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    public boolean mustRevalidate() {
    }

    public boolean noCache() {
    }

    public boolean noStore() {
    }

    public boolean noTransform() {
    }

    public boolean onlyIfCached() {
    }

    public static CacheControl parse(Headers headers0) {
    }

    public int sMaxAgeSeconds() {
    }

    @Override
    public String toString() {
    }
}

