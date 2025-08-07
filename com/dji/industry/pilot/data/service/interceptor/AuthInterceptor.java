package com.dji.industry.pilot.data.service.interceptor;

import java.io.IOException;
import okhttp3.HttpUrl;
import okhttp3.Interceptor.Chain;
import okhttp3.Interceptor;
import okhttp3.Request.Builder;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor {
    private final String cTZ;
    private final String cUa;
    private volatile String cUb;
    private volatile String cUc;

    public AuthInterceptor(String s, String s1) {
        this.cTZ = s;
        this.cUa = s1;
    }

    public void OO00000000(String s, String s1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder request$Builder0, HttpUrl httpUrl0, long v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder request$Builder0, HttpUrl httpUrl0, long v) {
    }

    @Override  // okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }
}

