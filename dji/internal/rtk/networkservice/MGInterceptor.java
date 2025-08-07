package dji.internal.rtk.networkservice;

import dji.internal.util.Base64;
import dji.internal.util.MD5;
import dji.log.DJILog;
import dji.midware.sdk.AES;
import dji.thirdparty.okhttp3.Headers;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Date;
import okio.Buffer;

public class MGInterceptor implements Interceptor {
    private static final String RELEASE_SEC;
    private static final String TAG;
    private static final String TEST_SEC;
    private static final Charset UTF8;
    private String appVersion;
    private boolean isDebuggable;
    private String token;

    static {
    }

    public MGInterceptor(String s, String s1) {
    }

    private boolean bodyHasUnknownEncoding(Headers headers0) {
    }

    public String getAppVersion() {
    }

    private String getBodyHash(Request request0) {
        if(!this.shouldEncodeParamsInURL(request0) && request0.body() != null) {
            Request request1 = request0.newBuilder().build();
            Buffer buffer0 = new Buffer();
            if(request1 != null && request1.body() != null) {
                try {
                    request1.body().writeTo(buffer0);
                }
                catch(IOException iOException0) {
                    DJILog.d("MGInterceptor", "getBodyHash error:" + iOException0, new Object[0]);
                }
                byte[] arr_b = buffer0.readByteArray();
                return arr_b.length >= 1 ? Base64.encodeBytes(MD5.encryptoToBytes(arr_b)) : null;
            }
            return "";
        }
        return null;
    }

    private String getSignature(String s, String s1, String s2, String s3, String s4) {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(s1 == null) {
            s1 = "";
        }
        stringBuilder0.append(s1);
        if(s2 == null) {
            s2 = "";
        }
        stringBuilder0.append(s2);
        if(s3 == null) {
            s3 = "";
        }
        stringBuilder0.append(s3);
        if(s4 == null) {
            s4 = "";
        }
        stringBuilder0.append(s4);
        String s5 = stringBuilder0.toString();
        return this.isDebugHost(s) ? Base64.encodeBytes(AES.J(s5, "123456")) : Base64.encodeBytes(AES.J(s5, "f193cd4530b36bcd736dcc1688764390d1b58d732d369280af8f44d4766b393f"));
    }

    public String getToken() {
    }

    private String getURLEncodedPath(Request request0) {
    }

    private String getUserAgent() {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }

    private boolean isDebugHost(String s) {
    }

    static boolean isPlaintext(Buffer buffer0) {
    }

    public void setAppVersion(String s) {
    }

    public void setToken(String s) {
    }

    private boolean shouldEncodeParamsInURL(Request request0) {
    }

    private String toISO8601UTC(Date date0) {
    }
}

