package com.bumptech.glide.load.model;

import java.util.Map;

public interface Headers {
    public static final Headers bxx;
    public static final Headers bxy;

    static {
        Headers.bxx = new Headers() {
            @Override  // com.bumptech.glide.load.model.Headers
            public Map getHeaders() {
            }
        };
        Headers.bxy = new Builder().Cs();
    }

    Map getHeaders();
}

