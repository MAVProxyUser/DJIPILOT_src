package dji.thirdparty.retrofit2;

import dji.thirdparty.okhttp3.MediaType;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.ResponseBody;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Source;

final class OkHttpCall implements Call {
    static final class ExceptionCatchingRequestBody extends ResponseBody {
        private final ResponseBody delegate;
        IOException thrownException;

        ExceptionCatchingRequestBody(ResponseBody responseBody0) {
        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public void close() {
        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public long contentLength() {
        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public MediaType contentType() {
            return this.delegate.contentType();
        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public BufferedSource source() {

            class dji.thirdparty.retrofit2.OkHttpCall.ExceptionCatchingRequestBody.1 extends ForwardingSource {
                dji.thirdparty.retrofit2.OkHttpCall.ExceptionCatchingRequestBody.1(ExceptionCatchingRequestBody okHttpCall$ExceptionCatchingRequestBody0, Source source0) {
                }

                @Override  // okio.ForwardingSource
                public long read(Buffer buffer0, long v) throws IOException {
                }
            }

        }

        void throwIfCaught() throws IOException {
        }
    }

    static final class NoContentResponseBody extends ResponseBody {
        private final long contentLength;
        private final MediaType contentType;

        NoContentResponseBody(MediaType mediaType0, long v) {
        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public long contentLength() {
        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public MediaType contentType() {
            return this.contentType;
        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public BufferedSource source() {
        }
    }

    private final Object[] args;
    private volatile boolean canceled;
    private Throwable creationFailure;
    private boolean executed;
    private dji.thirdparty.okhttp3.Call rawCall;
    private final ServiceMethod serviceMethod;

    OkHttpCall(ServiceMethod serviceMethod0, Object[] arr_object) {
    }

    @Override  // dji.thirdparty.retrofit2.Call
    public void cancel() {
    }

    @Override  // dji.thirdparty.retrofit2.Call
    public Call clone() {
        return this.clone();
    }

    public OkHttpCall clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    private dji.thirdparty.okhttp3.Call createRawCall() throws IOException {
    }

    @Override  // dji.thirdparty.retrofit2.Call
    public void enqueue(Callback callback0) {

        class dji.thirdparty.retrofit2.OkHttpCall.1 implements dji.thirdparty.okhttp3.Callback {
            final Callback val$callback;

            dji.thirdparty.retrofit2.OkHttpCall.1(Callback callback0) {
                OkHttpCall.this = okHttpCall0;
                this.val$callback = callback0;
                super();
            }

            private void callFailure(Throwable throwable0) {
            }

            private void callSuccess(Response response0) {
                try {
                    this.val$callback.onResponse(OkHttpCall.this, response0);
                }
                catch(Throwable throwable0) {
                    throwable0.printStackTrace();
                }
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(dji.thirdparty.okhttp3.Call call0, IOException iOException0) {
                try {
                    this.val$callback.onFailure(OkHttpCall.this, iOException0);
                }
                catch(Throwable throwable0) {
                    throwable0.printStackTrace();
                }
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(dji.thirdparty.okhttp3.Call call0, dji.thirdparty.okhttp3.Response response0) throws IOException {
                Response response1;
                try {
                    response1 = OkHttpCall.this.parseResponse(response0);
                }
                catch(Throwable throwable0) {
                    this.callFailure(throwable0);
                    return;
                }
                this.callSuccess(response1);
            }
        }

    }

    @Override  // dji.thirdparty.retrofit2.Call
    public Response execute() throws IOException {
    }

    @Override  // dji.thirdparty.retrofit2.Call
    public boolean isCanceled() {
        boolean z = true;
        if(this.canceled) {
            return true;
        }
        synchronized(this) {
            if(this.rawCall == null || !this.rawCall.isCanceled()) {
                z = false;
            }
            return z;
        }
    }

    @Override  // dji.thirdparty.retrofit2.Call
    public boolean isExecuted() {
    }

    Response parseResponse(dji.thirdparty.okhttp3.Response response0) throws IOException {
        Response response2;
        ResponseBody responseBody0 = response0.body();
        dji.thirdparty.okhttp3.Response response1 = response0.newBuilder().body(new NoContentResponseBody(responseBody0.contentType(), responseBody0.contentLength())).build();
        int v = response1.code();
        if(v >= 200 && v < 300) {
            switch(v) {
                case 204: 
                case 205: {
                    break;
                }
                default: {
                    ExceptionCatchingRequestBody okHttpCall$ExceptionCatchingRequestBody0 = new ExceptionCatchingRequestBody(responseBody0);
                    try {
                        return Response.success(this.serviceMethod.toResponse(okHttpCall$ExceptionCatchingRequestBody0), response1);
                    }
                    catch(RuntimeException runtimeException0) {
                        okHttpCall$ExceptionCatchingRequestBody0.throwIfCaught();
                        throw runtimeException0;
                    }
                }
            }
            responseBody0.close();
            return Response.success(null, response1);
        }
        try {
            response2 = Response.error(Utils.buffer(responseBody0), response1);
        }
        catch(Throwable throwable0) {
            responseBody0.close();
            throw throwable0;
        }
        responseBody0.close();
        return response2;
    }

    @Override  // dji.thirdparty.retrofit2.Call
    public Request request() {
        Request request0;
        synchronized(this) {
            dji.thirdparty.okhttp3.Call call0 = this.rawCall;
            if(call0 != null) {
                request0 = call0.request();
                return request0;
            }
            goto label_6;
        }
        return request0;
        try {
        label_6:
            if(this.creationFailure != null) {
                throw (this.creationFailure instanceof IOException) ? new RuntimeException("Unable to create request.", this.creationFailure) : ((RuntimeException)this.creationFailure);
            }
            try {
                dji.thirdparty.okhttp3.Call call1 = this.createRawCall();
                this.rawCall = call1;
                Request request1 = call1.request();
                return request1;
            }
            catch(RuntimeException runtimeException0) {
            }
            catch(IOException iOException0) {
                this.creationFailure = iOException0;
                throw new RuntimeException("Unable to create request.", iOException0);
            }
            this.creationFailure = runtimeException0;
            throw runtimeException0;
        }
        catch(Throwable throwable0) {
        }
        throw throwable0;
    }
}

