package com.bumptech.glide.load.model;

import android.net.Uri;
import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

public class GlideUrl {
    private static final String bxs;
    private final Headers bxt;
    private final String bxu;
    private String bxv;
    private URL bxw;
    private final URL url;

    public GlideUrl(String s) {
    }

    public GlideUrl(String s, Headers headers0) {
    }

    public GlideUrl(URL uRL0) {
        this(uRL0, Headers.bxy);
    }

    public GlideUrl(URL uRL0, Headers headers0) {
    }

    private URL Cl() throws MalformedURLException {
        if(this.bxw == null) {
            this.bxw = new URL(this.Cn());
        }
        return this.bxw;
    }

    public String Cm() {
    }

    private String Cn() {
        if(TextUtils.isEmpty(this.bxv)) {
            this.bxv = Uri.encode((TextUtils.isEmpty(this.bxu) ? this.url.toString() : this.bxu), "@#&=*+-_.,:!?()/~\'%");
        }
        return this.bxv;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getCacheKey() {
    }

    public Map getHeaders() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    public URL toURL() throws MalformedURLException {
    }
}

