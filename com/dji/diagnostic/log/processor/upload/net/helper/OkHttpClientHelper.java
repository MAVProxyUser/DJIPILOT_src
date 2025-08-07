package com.dji.diagnostic.log.processor.upload.net.helper;

import com.dji.http.interceptor.LDMInterceptor;
import dji.thirdparty.okhttp3.OkHttpClient.Builder;
import dji.thirdparty.okhttp3.OkHttpClient;
import java.util.concurrent.TimeUnit;

public class OkHttpClientHelper {
    static class SingleInstanceHolder {
        private static final OkHttpClientHelper bZP;

        static {
        }

        static OkHttpClientHelper Pf() {
        }
    }

    private static final int DEFAULT_TIMEOUT;
    private static final int bZM;
    private static final int bZN;
    private static volatile OkHttpClient bZO;

    private OkHttpClientHelper() {
    }

    OkHttpClientHelper(com.dji.diagnostic.log.processor.upload.net.helper.OkHttpClientHelper.1 okHttpClientHelper$10) {
    }

    public OkHttpClient Pe() {
        if(OkHttpClientHelper.bZO == null) {
            Builder okHttpClient$Builder0 = new Builder();
            okHttpClient$Builder0.connectTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).addInterceptor(new LDMInterceptor()).retryOnConnectionFailure(true);
            OkHttpClientHelper.bZO = okHttpClient$Builder0.build();
        }
        return OkHttpClientHelper.bZO;
    }

    public static OkHttpClientHelper getInstance() {
    }

    class com.dji.diagnostic.log.processor.upload.net.helper.OkHttpClientHelper.1 {
    }

}

