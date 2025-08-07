package dji.upgrade.internal.csdk.commonadapter.network;

import android.content.Context;
import android.text.TextUtils;
import dji.midware.util.NetworkUtils;
import dji.publics.DJIExecutor.Purpose;
import dji.publics.DJIExecutor;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response;
import dji.upgrade.internal.csdk.CSDKManager;
import dji.upgrade.internal.csdk.commonadapter.BaseAdapter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class NetworkAdapter extends BaseAdapter {
    static class BufferRandomAccessFileWriter {
        private byte[] buffer;
        private int index;
        private RandomAccessFile kUp;
        private static final int neI;

        public BufferRandomAccessFileWriter(RandomAccessFile randomAccessFile0) {
            this.buffer = new byte[0x100000];
            this.index = 0;
            this.kUp = randomAccessFile0;
        }

        public void close() throws IOException {
            this.flush();
            this.kUp = null;
        }

        public void flush() throws IOException {
            int v = this.index;
            if(v > 0) {
                this.kUp.write(this.buffer, 0, v);
                this.index = 0;
            }
        }

        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    public static class CommonDownloadRunnable implements Runnable {
        private boolean canceled;
        private final String filePath;
        private final int neJ;
        private final boolean neK;
        final DownloadProgressCallback neL;
        final DownloadResultCallback neM;
        private Call neN;
        private final String url;

        public CommonDownloadRunnable(int v, String s, String s1, boolean z, DownloadProgressCallback downloadProgressCallback0, DownloadResultCallback downloadResultCallback0) {
        }

        private long Cj(String s) {
        }

        private long Ck(String s) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonDownloadRunnable networkAdapter$CommonDownloadRunnable0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonDownloadRunnable networkAdapter$CommonDownloadRunnable0) {
            return networkAdapter$CommonDownloadRunnable0.neJ;
        }

        public void cancel() {
            if(this.neN != null && !this.neN.isCanceled()) {
                this.neN.cancel();
            }
            this.canceled = true;
        }

        public boolean isCanceled() {
        }

        @Override
        public void run() {

            class dji.upgrade.internal.csdk.commonadapter.network.NetworkAdapter.CommonDownloadRunnable.1 implements Callback {
                final long jpG;
                final long neO;
                final CommonDownloadRunnable neP;

                dji.upgrade.internal.csdk.commonadapter.network.NetworkAdapter.CommonDownloadRunnable.1(CommonDownloadRunnable networkAdapter$CommonDownloadRunnable0, long v, long v1) {
                }

                @Override  // dji.thirdparty.okhttp3.Callback
                public void onFailure(Call call0, IOException iOException0) {
                }

                @Override  // dji.thirdparty.okhttp3.Callback
                public void onResponse(Call call0, Response response0) throws IOException {
                }
            }

        }
    }

    private static final String TAG;
    private static Map downCalls;
    private static int networkOperationCounter;

    static {
    }

    public NetworkAdapter(Context context0) {
        super(context0);
    }

    static Map access$100() {
    }

    static void access$300(int v, Call call0, String s, long v1, Response response0, long v2, DownloadProgressCallback downloadProgressCallback0, DownloadResultCallback downloadResultCallback0) {
        NetworkAdapter.writeFileToStorage(v, call0, s, v1, response0, v2, downloadProgressCallback0, downloadResultCallback0);
    }

    private static boolean isReleaseServer() {
        return true;
    }

    static void lambda$sendCommonNetworkRequest$0(String s, String s1, String s2, String s3, String s4, HashMap hashMap0, HttpResponseCallback httpResponseCallback0) {
        String s5 = CSDKManager.new ? s1 : s;
        CSDKManager.LOGD("NetworkAdapter", "Request url:" + s5 + "--releaseUrl:" + s + "--debugUrl:" + s1 + "--requestMethodName:" + s2 + "--requestApi:" + s3 + "--requestBody:" + s4);
        Request request0 = HttpUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s5, s3, s2, hashMap0, s4);
        HttpUtil.PH().newCall(request0).enqueue(new Callback(httpResponseCallback0) {
            final HttpResponseCallback neH;

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
                byte[] arr_b;
                String s = "";
                if(!response0.isSuccessful()) {
                    this.neH.onResult("", new byte[0], false);
                    CSDKManager.LOGE("NetworkAdapter", "sendCommonNetworkRequest onResponse false! Code is:" + response0.code() + "--response body:" + (response0.body() == null ? "null" : response0.body().string()));
                    return;
                }
                JSONObject jSONObject0 = HttpUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(response0);
                if(jSONObject0.length() > 0) {
                    try {
                        s = jSONObject0.getString("content-type");
                    }
                    catch(JSONException jSONException0) {
                        jSONException0.printStackTrace();
                    }
                }
                if(s.contains("json")) {
                    String s1 = response0.body().string();
                    arr_b = s1.getBytes();
                    CSDKManager.LOGD("NetworkAdapter", "response success: body string in JsonbodyString:" + s1 + "string length:" + s1.length() + "byte size:" + arr_b.length);
                }
                else {
                    arr_b = response0.body().bytes();
                    CSDKManager.LOGD("NetworkAdapter", "response success:get XML:" + new String(arr_b, Charset.forName("UTF-8")));
                }
                this.neH.onResult(jSONObject0.toString(), arr_b, true);
            }
        });
    }

    @Override  // dji.upgrade.internal.csdk.commonadapter.BaseAdapter
    public void register() {
    }

    public static int sendCommonDownloadRequest(String s, String s1, DownloadProgressCallback downloadProgressCallback0, DownloadResultCallback downloadResultCallback0) {
        int v;
        Class class0 = NetworkAdapter.class;
        synchronized(class0) {
            if(TextUtils.isEmpty(s)) {
                downloadResultCallback0.onResult(false);
                return -1;
            }
            goto label_6;
        }
        return -1;
        try {
        label_6:
            if(!NetworkUtils.isOnline()) {
                downloadResultCallback0.onResult(false);
                CSDKManager.LOGE("NetworkAdapter", "sendCommonDownloadFileRequest call failed! the reason is the network disconnected!");
                return -1;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return -1;
        try {
        label_11:
            if(NetworkAdapter.networkOperationCounter == 0x7FFFFFFF) {
                NetworkAdapter.networkOperationCounter = 0;
            }
            v = NetworkAdapter.networkOperationCounter;
            NetworkAdapter.networkOperationCounter = v + 1;
            CommonDownloadRunnable networkAdapter$CommonDownloadRunnable0 = new CommonDownloadRunnable(v, s, s1, true, downloadProgressCallback0, downloadResultCallback0);
            NetworkAdapter.downCalls.put(Integer.valueOf(v), networkAdapter$CommonDownloadRunnable0);
            CSDKManager.LOGD("NetworkAdapter", "sendCommonDownloadRequest " + v);
            DJIExecutor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Purpose.IO).execute(networkAdapter$CommonDownloadRunnable0);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return v;
    }

    public static void sendCommonNetworkRequest(String s, String s1, String s2, String s3, HashMap hashMap0, String s4, HttpResponseCallback httpResponseCallback0) {
    }

    public static void stopCommonDownloadFile(int v) {
    }

    @Override  // dji.upgrade.internal.csdk.commonadapter.BaseAdapter
    public void unRegister() {
    }

    private static void writeFileToStorage(int v, Call call0, String s, long v1, Response response0, long v2, DownloadProgressCallback downloadProgressCallback0, DownloadResultCallback downloadResultCallback0) {
    }
}

