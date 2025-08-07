package com.facebook.stetho.server.http;

import java.util.ArrayList;

public class HandlerRegistry {
    private final ArrayList mHttpHandlers;
    private final ArrayList mPathMatchers;

    public HttpHandler lookup(String s) {
    }

    public void register(PathMatcher pathMatcher0, HttpHandler httpHandler0) {
        synchronized(this) {
            this.mPathMatchers.add(pathMatcher0);
            this.mHttpHandlers.add(httpHandler0);
        }
    }

    public boolean unregister(PathMatcher pathMatcher0, HttpHandler httpHandler0) {
        synchronized(this) {
            int v = this.mPathMatchers.indexOf(pathMatcher0);
            if(v >= 0 && httpHandler0 == this.mHttpHandlers.get(v)) {
                this.mPathMatchers.remove(v);
                this.mHttpHandlers.remove(v);
                return true;
            }
            return false;
        }
        return true;
    }
}

