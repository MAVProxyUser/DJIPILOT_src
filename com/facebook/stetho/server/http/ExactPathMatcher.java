package com.facebook.stetho.server.http;

public class ExactPathMatcher implements PathMatcher {
    private final String mPath;

    public ExactPathMatcher(String s) {
    }

    @Override  // com.facebook.stetho.server.http.PathMatcher
    public boolean match(String s) {
        return this.mPath.equals(s);
    }
}

