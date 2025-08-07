package dji.internal.sdkagent;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import dji.thirdparty.okhttp3.OkHttpClient;
import java.util.concurrent.TimeUnit;

public class SDKAgentEventUploader {
    static class Instance {
        public static final SDKAgentEventUploader jMo;

        static {
        }
    }

    public static final String APP_ID;
    public static final String APP_KEY;
    private OkHttpClient client;
    private SharedPreferences jMk;
    private static final String jMl;
    private static final String jMm;
    private static Context mContext;

    private SDKAgentEventUploader() {
        this.jMk = SDKAgentEventUploader.mContext.getSharedPreferences("SDKAgentEventUploader", 0);
        this.client = new OkHttpClient().newBuilder().readTimeout(30L, TimeUnit.SECONDS).build();
    }

    SDKAgentEventUploader(dji.internal.sdkagent.SDKAgentEventUploader.1 sDKAgentEventUploader$10) {
    }

    public void dgo() {

        class dji.internal.sdkagent.SDKAgentEventUploader.1 implements Runnable {
            final SDKAgentEventUploader jMn;

            dji.internal.sdkagent.SDKAgentEventUploader.1(SDKAgentEventUploader sDKAgentEventUploader0) {
            }

            @Override
            public void run() {
                this.jMn.dgq();
            }
        }

    }

    private boolean dgp() {
    }

    public void dgq() {
    }

    public static SDKAgentEventUploader getInstance(Context context0) {
    }

    public void wO(String s) {
        if(TextUtils.isEmpty(s)) {
            return;
        }
        this.jMk.edit().putString(Long.toString(System.currentTimeMillis()), s).apply();
    }
}

