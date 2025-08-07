package okhttp3;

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

        public Builder() {
            this.maxAgeSeconds = -1;
            this.maxStaleSeconds = -1;
            this.minFreshSeconds = -1;
        }

        public CacheControl build() {
            return new CacheControl(this);
        }

        public Builder immutable() {
        }

        public Builder maxAge(int v, TimeUnit timeUnit0) {
        }

        public Builder maxStale(int v, TimeUnit timeUnit0) {
        }

        public Builder minFresh(int v, TimeUnit timeUnit0) {
        }

        public Builder noCache() {
            this.noCache = true;
            return this;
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
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.noCache) {
            stringBuilder0.append("no-cache, ");
        }
        if(this.noStore) {
            stringBuilder0.append("no-store, ");
        }
        if(this.maxAgeSeconds != -1) {
            stringBuilder0.append("max-age=");
            stringBuilder0.append(this.maxAgeSeconds);
            stringBuilder0.append(", ");
        }
        if(this.sMaxAgeSeconds != -1) {
            stringBuilder0.append("s-maxage=");
            stringBuilder0.append(this.sMaxAgeSeconds);
            stringBuilder0.append(", ");
        }
        if(this.isPrivate) {
            stringBuilder0.append("private, ");
        }
        if(this.isPublic) {
            stringBuilder0.append("public, ");
        }
        if(this.mustRevalidate) {
            stringBuilder0.append("must-revalidate, ");
        }
        if(this.maxStaleSeconds != -1) {
            stringBuilder0.append("max-stale=");
            stringBuilder0.append(this.maxStaleSeconds);
            stringBuilder0.append(", ");
        }
        if(this.minFreshSeconds != -1) {
            stringBuilder0.append("min-fresh=");
            stringBuilder0.append(this.minFreshSeconds);
            stringBuilder0.append(", ");
        }
        if(this.onlyIfCached) {
            stringBuilder0.append("only-if-cached, ");
        }
        if(this.noTransform) {
            stringBuilder0.append("no-transform, ");
        }
        if(this.immutable) {
            stringBuilder0.append("immutable, ");
        }
        if(stringBuilder0.length() == 0) {
            return "";
        }
        stringBuilder0.delete(stringBuilder0.length() - 2, stringBuilder0.length());
        return stringBuilder0.toString();
    }

    public boolean immutable() {
        return this.immutable;
    }

    public boolean isPrivate() {
    }

    public boolean isPublic() {
    }

    public int maxAgeSeconds() {
    }

    public int maxStaleSeconds() {
    }

    public int minFreshSeconds() {
    }

    public boolean mustRevalidate() {
    }

    public boolean noCache() {
        return this.noCache;
    }

    public boolean noStore() {
    }

    public boolean noTransform() {
    }

    public boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    public static CacheControl parse(Headers headers0) {
    }

    public int sMaxAgeSeconds() {
    }

    @Override
    public String toString() {
    }
}

