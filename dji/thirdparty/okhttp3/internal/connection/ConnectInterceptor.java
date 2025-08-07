package dji.thirdparty.okhttp3.internal.connection;

import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;

public final class ConnectInterceptor implements Interceptor {
    public final OkHttpClient client;

    public ConnectInterceptor(OkHttpClient okHttpClient0) {
        this.client = okHttpClient0;
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }
}

