package dji.sdk.utmiss;

import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;

public class RetryInterceptor implements Interceptor {
    private int bZl;
    public int lLD;

    public RetryInterceptor(int v) {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }
}

