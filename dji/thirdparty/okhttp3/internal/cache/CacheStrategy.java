package dji.thirdparty.okhttp3.internal.cache;

import dji.thirdparty.okhttp3.CacheControl;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response.Builder;
import dji.thirdparty.okhttp3.Response;
import dji.thirdparty.okhttp3.internal.Internal;
import java.util.Date;
import java.util.concurrent.TimeUnit;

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
        }

        public CacheStrategy get() {
            CacheStrategy cacheStrategy0 = this.getCandidate();
            return cacheStrategy0.networkRequest == null || !this.request.cacheControl().onlyIfCached() ? cacheStrategy0 : new CacheStrategy(null, null);
        }

        private CacheStrategy getCandidate() {
            if(this.cacheResponse == null) {
                return new CacheStrategy(this.request, null);
            }
            if((this.request.isHttps()) && this.cacheResponse.handshake() == null) {
                return new CacheStrategy(this.request, null);
            }
            if(!CacheStrategy.isCacheable(this.cacheResponse, this.request)) {
                return new CacheStrategy(this.request, null);
            }
            CacheControl cacheControl0 = this.request.cacheControl();
            if(!cacheControl0.noCache() && !Factory.hasConditions(this.request)) {
                CacheControl cacheControl1 = this.cacheResponse.cacheControl();
                if(cacheControl1.immutable()) {
                    return new CacheStrategy(null, this.cacheResponse);
                }
                long v = this.cacheResponseAge();
                long v1 = this.computeFreshnessLifetime();
                if(cacheControl0.maxAgeSeconds() != -1) {
                    v1 = Math.min(v1, TimeUnit.SECONDS.toMillis(((long)cacheControl0.maxAgeSeconds())));
                }
                long v2 = 0L;
                long v3 = cacheControl0.minFreshSeconds() == -1 ? 0L : TimeUnit.SECONDS.toMillis(((long)cacheControl0.minFreshSeconds()));
                if(!cacheControl1.mustRevalidate() && cacheControl0.maxStaleSeconds() != -1) {
                    v2 = TimeUnit.SECONDS.toMillis(((long)cacheControl0.maxStaleSeconds()));
                }
                if(!cacheControl1.noCache()) {
                    long v4 = v3 + v;
                    if(v4 >= v2 + v1) {
                        goto label_28;
                    }
                    Builder response$Builder0 = this.cacheResponse.newBuilder();
                    if(v4 >= v1) {
                        response$Builder0.addHeader("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if(v > 86400000L && (this.isFreshnessLifetimeHeuristic())) {
                        response$Builder0.addHeader("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new CacheStrategy(null, response$Builder0.build());
                }
            label_28:
                String s = this.etag;
                String s1 = "If-Modified-Since";
                if(s != null) {
                    s1 = "If-None-Match";
                    goto label_38;
                }
                if(this.lastModified != null) {
                    s = this.lastModifiedString;
                    goto label_38;
                }
                if(this.servedDate != null) {
                    s = this.servedDateString;
                label_38:
                    dji.thirdparty.okhttp3.Headers.Builder headers$Builder0 = this.request.headers().newBuilder();
                    Internal.instance.addLenient(headers$Builder0, s1, s);
                    return new CacheStrategy(this.request.newBuilder().headers(headers$Builder0.build()).build(), this.cacheResponse);
                }
                return new CacheStrategy(this.request, null);
            }
            return new CacheStrategy(this.request, null);
        }

        private static boolean hasConditions(Request request0) {
        }

        private boolean isFreshnessLifetimeHeuristic() {
            return this.cacheResponse.cacheControl().maxAgeSeconds() == -1 && this.expires == null;
        }
    }

    public final Response cacheResponse;
    public final Request networkRequest;

    CacheStrategy(Request request0, Response response0) {
    }

    public static boolean isCacheable(Response response0, Request request0) {
    }
}

