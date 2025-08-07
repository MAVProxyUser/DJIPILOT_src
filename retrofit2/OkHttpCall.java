package retrofit2;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Source;

final class OkHttpCall implements Call {
    static final class ExceptionCatchingRequestBody extends ResponseBody {
        private final ResponseBody delegate;
        IOException thrownException;

        ExceptionCatchingRequestBody(ResponseBody responseBody0) {
            this.delegate = responseBody0;
        }

        @Override  // okhttp3.ResponseBody
        public void close() {
        }

        @Override  // okhttp3.ResponseBody
        public long contentLength() {
        }

        @Override  // okhttp3.ResponseBody
        public MediaType contentType() {
        }

        @Override  // okhttp3.ResponseBody
        public BufferedSource source() {

            class retrofit2.OkHttpCall.ExceptionCatchingRequestBody.1 extends ForwardingSource {
                retrofit2.OkHttpCall.ExceptionCatchingRequestBody.1(ExceptionCatchingRequestBody okHttpCall$ExceptionCatchingRequestBody0, Source source0) {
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

        @Override  // okhttp3.ResponseBody
        public long contentLength() {
            return this.contentLength;
        }

        @Override  // okhttp3.ResponseBody
        public MediaType contentType() {
        }

        @Override  // okhttp3.ResponseBody
        public BufferedSource source() {
        }
    }

    private final Object[] args;
    private volatile boolean canceled;
    private Throwable creationFailure;
    private boolean executed;
    private okhttp3.Call rawCall;
    private final ServiceMethod serviceMethod;

    OkHttpCall(ServiceMethod serviceMethod0, Object[] arr_object) {
    }

    @Override  // retrofit2.Call
    public void cancel() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // retrofit2.Call
    public Call clone() {
    }

    public OkHttpCall clone() {
    }

    private okhttp3.Call createRawCall() throws IOException {
    }

    @Override  // retrofit2.Call
    public void enqueue(Callback callback0) {

        class retrofit2.OkHttpCall.1 implements okhttp3.Callback {
            final Callback val$callback;

            retrofit2.OkHttpCall.1(OkHttpCall okHttpCall0, Callback callback0) {
            }

            private void callFailure(Throwable throwable0) {
            }

            @Override  // okhttp3.Callback
            public void onFailure(okhttp3.Call call0, IOException iOException0) {
            }

            @Override  // okhttp3.Callback
            public void onResponse(okhttp3.Call call0, Response response0) {
            }
        }

    }

    @Override  // retrofit2.Call
    public retrofit2.Response execute() throws IOException {
    }

    @Override  // retrofit2.Call
    public boolean isCanceled() {
    }

    @Override  // retrofit2.Call
    public boolean isExecuted() {
    }

    retrofit2.Response parseResponse(Response response0) throws IOException {
    }

    @Override  // retrofit2.Call
    public Request request() {
        Request request0;
        synchronized(this) {
            okhttp3.Call call0 = this.rawCall;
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
                if(!(this.creationFailure instanceof IOException)) {
                    if((this.creationFailure instanceof RuntimeException)) {
                        throw (RuntimeException)this.creationFailure;
                    }
                    throw (Error)this.creationFailure;
                }
                throw new RuntimeException("Unable to create request.", this.creationFailure);
            }
            try {
                okhttp3.Call call1 = this.createRawCall();
                this.rawCall = call1;
                Request request1 = call1.request();
                return request1;
            }
            catch(RuntimeException runtimeException0) {
            }
            catch(Error runtimeException0) {
            }
            catch(IOException iOException0) {
                this.creationFailure = iOException0;
                throw new RuntimeException("Unable to create request.", iOException0);
            }
            Utils.throwIfFatal(runtimeException0);
            this.creationFailure = runtimeException0;
            throw runtimeException0;
        }
        catch(Throwable throwable0) {
        }
        throw throwable0;
    }
}

