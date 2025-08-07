package dji.thirdparty.okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import okio.BufferedSource;

public interface PushObserver {
    public static final PushObserver CANCEL;

    static {
        PushObserver.CANCEL = new PushObserver() {
            @Override  // dji.thirdparty.okhttp3.internal.http2.PushObserver
            public boolean onData(int v, BufferedSource bufferedSource0, int v1, boolean z) throws IOException {
            }

            @Override  // dji.thirdparty.okhttp3.internal.http2.PushObserver
            public boolean onHeaders(int v, List list0, boolean z) {
            }

            @Override  // dji.thirdparty.okhttp3.internal.http2.PushObserver
            public boolean onRequest(int v, List list0) {
                return true;
            }

            @Override  // dji.thirdparty.okhttp3.internal.http2.PushObserver
            public void onReset(int v, ErrorCode errorCode0) {
            }
        };
    }

    boolean onData(int arg1, BufferedSource arg2, int arg3, boolean arg4) throws IOException;

    boolean onHeaders(int arg1, List arg2, boolean arg3);

    boolean onRequest(int arg1, List arg2);

    void onReset(int arg1, ErrorCode arg2);
}

