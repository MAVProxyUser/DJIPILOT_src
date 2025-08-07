package dji.internal.flysafe;

import android.content.Context;
import dji.common.error.DJIError;
import dji.common.error.DJISDKError;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.MediaType;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Response;
import dji.thirdparty.okhttp3.ResponseBody;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

public class DJIFlySafeDBLoader {
    interface InnerProgressListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long arg1, long arg2, boolean arg3);
    }

    static class Instance {
        public static final DJIFlySafeDBLoader jxx;

        static {
            Instance.jxx = new DJIFlySafeDBLoader(null);
        }
    }

    public interface OnDownloadListener {
        void onDownloadFailed(DJIError arg1);

        void onDownloadSuccess();

        void onDownloading(long arg1, long arg2);
    }

    static class ProgressResponseBody extends ResponseBody {
        private BufferedSource jxA;
        private final ResponseBody jxy;
        private final InnerProgressListener jxz;

        public ProgressResponseBody(ResponseBody responseBody0, InnerProgressListener dJIFlySafeDBLoader$InnerProgressListener0) {
            this.jxy = responseBody0;
            this.jxz = dJIFlySafeDBLoader$InnerProgressListener0;
        }

        static InnerProgressListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressResponseBody dJIFlySafeDBLoader$ProgressResponseBody0) {
        }

        static ResponseBody Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressResponseBody dJIFlySafeDBLoader$ProgressResponseBody0) {
        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public long contentLength() {
        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public MediaType contentType() {
        }

        private Source source(Source source0) {

            class dji.internal.flysafe.DJIFlySafeDBLoader.ProgressResponseBody.1 extends ForwardingSource {
                long bqq;
                final ProgressResponseBody jxB;

                dji.internal.flysafe.DJIFlySafeDBLoader.ProgressResponseBody.1(Source source0) {
                    ProgressResponseBody.this = dJIFlySafeDBLoader$ProgressResponseBody0;
                    super(source0);
                    this.bqq = 0L;
                }

                @Override  // okio.ForwardingSource
                public long read(Buffer buffer0, long v) throws IOException {
                    long v1 = super.read(buffer0, v);
                    int v2 = Long.compare(v1, -1L);
                    this.bqq += (v2 == 0 ? 0L : v1);
                    ProgressResponseBody.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressResponseBody.this).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bqq, ProgressResponseBody.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressResponseBody.this).contentLength(), v2 == 0);
                    return v1;
                }
            }

        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public BufferedSource source() {
            if(this.jxA == null) {
                this.jxA = Okio.buffer(this.source(this.jxy.source()));
            }
            return this.jxA;
        }
    }

    private OkHttpClient client;
    private static Context context;
    private String fileAppend;
    private OnDownloadListener jxs;
    private AtomicBoolean jxt;
    private final InnerProgressListener jxu;

    private DJIFlySafeDBLoader() {

        class dji.internal.flysafe.DJIFlySafeDBLoader.2 implements Interceptor {
            final DJIFlySafeDBLoader jxv;

            dji.internal.flysafe.DJIFlySafeDBLoader.2(DJIFlySafeDBLoader dJIFlySafeDBLoader0) {
            }

            @Override  // dji.thirdparty.okhttp3.Interceptor
            public Response intercept(Chain interceptor$Chain0) throws IOException {
            }
        }

    }

    DJIFlySafeDBLoader(dji.internal.flysafe.DJIFlySafeDBLoader.1 dJIFlySafeDBLoader$10) {
    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlySafeDBLoader dJIFlySafeDBLoader0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlySafeDBLoader dJIFlySafeDBLoader0) {
    }

    static InnerProgressListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlySafeDBLoader dJIFlySafeDBLoader0) {
    }

    static OnDownloadListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlySafeDBLoader dJIFlySafeDBLoader0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDownloadListener dJIFlySafeDBLoader$OnDownloadListener0) {

        class dji.internal.flysafe.DJIFlySafeDBLoader.4 implements OnDownloadListener {
            final DJIFlySafeDBLoader jxv;
            final OnDownloadListener jxw;

            dji.internal.flysafe.DJIFlySafeDBLoader.4(DJIFlySafeDBLoader dJIFlySafeDBLoader0, OnDownloadListener dJIFlySafeDBLoader$OnDownloadListener0) {
            }

            @Override  // dji.internal.flysafe.DJIFlySafeDBLoader$OnDownloadListener
            public void onDownloadFailed(DJIError dJIError0) {
            }

            @Override  // dji.internal.flysafe.DJIFlySafeDBLoader$OnDownloadListener
            public void onDownloadSuccess() {
            }

            @Override  // dji.internal.flysafe.DJIFlySafeDBLoader$OnDownloadListener
            public void onDownloading(long v, long v1) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, OnDownloadListener dJIFlySafeDBLoader$OnDownloadListener0) {

        class dji.internal.flysafe.DJIFlySafeDBLoader.3 implements Callback {
            final String bcR;
            final DJIFlySafeDBLoader jxv;

            dji.internal.flysafe.DJIFlySafeDBLoader.3(DJIFlySafeDBLoader dJIFlySafeDBLoader0, String s) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
                DJIFlySafeDBLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jxv).onDownloadFailed(DJISDKError.HTTP_TIMEOUT);
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        }

    }

    public boolean cZJ() {
        return this.jxt.get();
    }

    public static DJIFlySafeDBLoader getInstance(Context context0) {
    }

    public String vW(String s) {
    }

    private boolean vX(String s) {
        InputStream inputStream0;
        if(DJIFlySafeDBLoader.context.getDatabasePath(s).exists()) {
            return true;
        }
        try {
            inputStream0 = DJIFlySafeDBLoader.context.getAssets().open("flysafe/" + s);
        }
        catch(Exception unused_ex) {
            return 0;
        }
        if(inputStream0 != null) {
            try {
                inputStream0.close();
            }
            catch(Exception unused_ex) {
            }
            return 1;
        }
        return 1;
    }

    class dji.internal.flysafe.DJIFlySafeDBLoader.1 implements InnerProgressListener {
        final DJIFlySafeDBLoader jxv;

        dji.internal.flysafe.DJIFlySafeDBLoader.1(DJIFlySafeDBLoader dJIFlySafeDBLoader0) {
        }

        @Override  // dji.internal.flysafe.DJIFlySafeDBLoader$InnerProgressListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, boolean z) {
            if(DJIFlySafeDBLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jxv) != null) {
                DJIFlySafeDBLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jxv).onDownloading(v, v1);
            }
        }
    }

}

