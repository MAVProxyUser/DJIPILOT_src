package dji.internal.network;

import dji.log.DJILog;
import dji.midware.natives.SDKRelativeJNI;
import dji.thirdparty.afinal.utils.HttpsHelper;
import dji.thirdparty.okhttp3.OkHttpClient.Builder;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.retrofit2.Call;
import dji.thirdparty.retrofit2.Callback;
import dji.thirdparty.retrofit2.Response;
import dji.thirdparty.retrofit2.converter.gson.GsonConverterFactory;
import java.util.List;

public class RemoteService extends BaseRemoteService {
    private static final String PASSWORD;
    private static final String TAG;
    private static String baseUrl;
    private static final String jGI;
    private static final String jGJ;
    private static String jGK;
    private static String jGL;
    private static final Level jGM;
    private static final String jGN;
    private static RemoteService jGO;
    private static RemoteClient jGP;
    private static RemoteClient jGQ;
    private static RemoteClient jGR;
    private static String userName;

    static {
        RemoteService.jGM = Level.NONE;
        RemoteService.baseUrl = SDKRelativeJNI.native_getRemoteServerProdUrl();
        RemoteService.userName = SDKRelativeJNI.native_getRemoteServerProdUserName();
        RemoteService.jGK = "https://active.dji.com/";
        RemoteService.jGL = "https://active.dji.com//";
        RemoteService.jGN = "Basic bnVsbDo=";
    }

    private RemoteService() {
        HttpInterceptor httpInterceptor0 = new HttpInterceptor();
        httpInterceptor0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteService.jGM);
        httpInterceptor0.addHeader("Authorization", RemoteService.jGN);
        OkHttpClient okHttpClient0 = new Builder().addInterceptor(httpInterceptor0).sslSocketFactory(HttpsHelper.getDJISSLSocketFactoryForJavax(), HttpsHelper.getTrustManager()).build();
        RemoteService.jGP = (RemoteClient)new dji.thirdparty.retrofit2.Retrofit.Builder().client(okHttpClient0).baseUrl(RemoteService.baseUrl).addConverterFactory(GsonConverterFactory.create()).build().create(RemoteClient.class);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {

        class dji.internal.network.RemoteService.2 implements Callback {
            final SDKRemoteServiceCallback jGS;
            final RemoteService jGT;

            dji.internal.network.RemoteService.2(RemoteService remoteService0, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {
            }

            @Override  // dji.thirdparty.retrofit2.Callback
            public void onFailure(Call call0, Throwable throwable0) {
            }

            @Override  // dji.thirdparty.retrofit2.Callback
            public void onResponse(Call call0, Response response0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {

        class dji.internal.network.RemoteService.1 implements Callback {
            final SDKRemoteServiceCallback jGS;
            final RemoteService jGT;

            dji.internal.network.RemoteService.1(SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {
                RemoteService.this = remoteService0;
                this.jGS = baseRemoteService$SDKRemoteServiceCallback0;
                super();
            }

            @Override  // dji.thirdparty.retrofit2.Callback
            public void onFailure(Call call0, Throwable throwable0) {
                DJILog.d("RemoteService", "Failed to postAnalyticsEvents! " + throwable0, new Object[0]);
                SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0 = this.jGS;
                if(baseRemoteService$SDKRemoteServiceCallback0 != null) {
                    baseRemoteService$SDKRemoteServiceCallback0.onFailure();
                }
            }

            @Override  // dji.thirdparty.retrofit2.Callback
            public void onResponse(Call call0, Response response0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {

        class dji.internal.network.RemoteService.4 implements Callback {
            final SDKRemoteServiceCallback jGS;
            final RemoteService jGT;

            dji.internal.network.RemoteService.4(SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {
                RemoteService.this = remoteService0;
                this.jGS = baseRemoteService$SDKRemoteServiceCallback0;
                super();
            }

            @Override  // dji.thirdparty.retrofit2.Callback
            public void onFailure(Call call0, Throwable throwable0) {
            }

            @Override  // dji.thirdparty.retrofit2.Callback
            public void onResponse(Call call0, Response response0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {

        class dji.internal.network.RemoteService.5 implements Callback {
            final SDKRemoteServiceCallback jGS;
            final RemoteService jGT;

            dji.internal.network.RemoteService.5(RemoteService remoteService0, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {
            }

            @Override  // dji.thirdparty.retrofit2.Callback
            public void onFailure(Call call0, Throwable throwable0) {
            }

            @Override  // dji.thirdparty.retrofit2.Callback
            public void onResponse(Call call0, Response response0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {

        class dji.internal.network.RemoteService.3 implements Callback {
            final SDKRemoteServiceCallback jGS;
            final RemoteService jGT;

            dji.internal.network.RemoteService.3(SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {
                RemoteService.this = remoteService0;
                this.jGS = baseRemoteService$SDKRemoteServiceCallback0;
                super();
            }

            @Override  // dji.thirdparty.retrofit2.Callback
            public void onFailure(Call call0, Throwable throwable0) {
                DJILog.d("retrofit", "Failed to  upload SDKLOG! " + throwable0, new Object[0]);
                SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0 = this.jGS;
                if(baseRemoteService$SDKRemoteServiceCallback0 != null) {
                    baseRemoteService$SDKRemoteServiceCallback0.onFailure();
                }
            }

            @Override  // dji.thirdparty.retrofit2.Callback
            public void onResponse(Call call0, Response response0) {
                if(this.jGS != null) {
                    if(response0 != null && (response0.isSuccessful())) {
                        this.jGS.onSuccess(response0.body());
                        return;
                    }
                    this.jGS.onFailure();
                }
            }
        }

    }

    public static String aiZ() {
    }

    public void destroy() {
    }

    public static RemoteService getInstance() {
    }
}

