package com.dji.industry.pilot.data.service.interceptor;

import com.dji.industry.pilot.data.service.config.ServiceConfig;
import java.io.IOException;
import okhttp3.Interceptor.Chain;
import okhttp3.Interceptor;
import okhttp3.Response;

public class SilentModeInterceptor implements Interceptor {
    private static String BODY;

    @Override  // okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
        if(!ServiceConfig.isLDMEnabled()) {
            return interceptor$Chain0.proceed(interceptor$Chain0.request());
        }
        throw new IOException(SilentModeInterceptor.BODY);
    }
}

