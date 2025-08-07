package dji.thirdparty.okhttp3.internal.http;

import dji.thirdparty.okhttp3.CookieJar;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.util.List;

public final class BridgeInterceptor implements Interceptor {
    private final CookieJar cookieJar;

    public BridgeInterceptor(CookieJar cookieJar0) {
    }

    private String cookieHeader(List list0) {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }
}

