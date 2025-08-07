package okhttp3.internal.cache;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import okhttp3.CacheControl;
import okhttp3.Request;
import okhttp3.Response;

public final class CacheStrategy {
    public static class Factory {
        private int ageSeconds;
        final Response cacheResponse;
        private String etag;
        private Date expires;
        private Date lastModified;
        private String lastModifiedString;
        final long nowMillis;
        private long receivedResponseMillis;
        final Request request;
        private long sentRequestMillis;
        private Date servedDate;
        private String servedDateString;

        public Factory(long v, Request request0, Response response0) {
        }

        private long cacheResponseAge() {
        }

        private long computeFreshnessLifetime() {
            CacheControl cacheControl0 = this.cacheResponse.cacheControl();
            if(cacheControl0.maxAgeSeconds() != -1) {
                return TimeUnit.SECONDS.toMillis(((long)cacheControl0.maxAgeSeconds()));
            }
            if(this.expires != null) {
                long v = this.servedDate == null ? this.receivedResponseMillis : this.servedDate.getTime();
                long v1 = this.expires.getTime() - v;
                return v1 <= 0L ? 0L : v1;
            }
            if(this.lastModified != null && this.cacheResponse.request().url().query() == null) {
                long v2 = (this.servedDate == null ? this.sentRequestMillis : this.servedDate.getTime()) - this.lastModified.getTime();
                return v2 <= 0L ? 0L : v2 / 10L;
            }
            return 0L;
        }

        public CacheStrategy get() {
        }

        private CacheStrategy getCandidate() {
        }

        private static boolean hasConditions(Request request0) {
            return request0.header("If-Modified-Since") != null || request0.header("If-None-Match") != null;
        }

        private boolean isFreshnessLifetimeHeuristic() {
            return this.cacheResponse.cacheControl().maxAgeSeconds() == -1 && this.expires == null;
        }
    }

    public final Response cacheResponse;
    public final Request networkRequest;

    CacheStrategy(Request request0, Response response0) {
        this.networkRequest = request0;
        this.cacheResponse = response0;
    }

    public static boolean isCacheable(Response response0, Request request0) {
        switch(response0.code()) {
            case 302: 
            case 307: {
                return response0.header("Expires") == null && response0.cacheControl().maxAgeSeconds() == -1 && !response0.cacheControl().isPublic() && !response0.cacheControl().isPrivate() ? false : !response0.cacheControl().noStore() && !request0.cacheControl().noStore();
            }
            case 200: 
            case 203: 
            case 204: 
            case 300: 
            case 301: 
            case 308: 
            case 404: 
            case 405: 
            case 410: 
            case 414: 
            case 501: {
                return !response0.cacheControl().noStore() && !request0.cacheControl().noStore();
            }
            default: {
                return false;
            }
        }
    }
}

