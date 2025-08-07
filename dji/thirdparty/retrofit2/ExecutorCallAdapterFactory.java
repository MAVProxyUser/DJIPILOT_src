package dji.thirdparty.retrofit2;

import dji.thirdparty.okhttp3.Request;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

final class ExecutorCallAdapterFactory extends Factory {
    static final class ExecutorCallbackCall implements Call {
        final Executor callbackExecutor;
        final Call delegate;

        ExecutorCallbackCall(Executor executor0, Call call0) {
            this.callbackExecutor = executor0;
            this.delegate = call0;
        }

        @Override  // dji.thirdparty.retrofit2.Call
        public void cancel() {
        }

        @Override  // dji.thirdparty.retrofit2.Call
        public Call clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // dji.thirdparty.retrofit2.Call
        public void enqueue(Callback callback0) {

            class dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1 implements Callback {
                final Callback val$callback;

                dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1(ExecutorCallbackCall executorCallAdapterFactory$ExecutorCallbackCall0, Callback callback0) {
                }

                @Override  // dji.thirdparty.retrofit2.Callback
                public void onFailure(Call call0, Throwable throwable0) {

                    class dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.2 implements Runnable {
                        final Throwable val$t;

                        dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.2(dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1 executorCallAdapterFactory$ExecutorCallbackCall$10, Throwable throwable0) {
                        }

                        @Override
                        public void run() {
                        }
                    }

                }

                @Override  // dji.thirdparty.retrofit2.Callback
                public void onResponse(Call call0, Response response0) {

                    class dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.1 implements Runnable {
                        final Response val$response;

                        dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.1(dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1 executorCallAdapterFactory$ExecutorCallbackCall$10, Response response0) {
                        }

                        @Override
                        public void run() {
                            if(ExecutorCallbackCall.this.delegate.isCanceled()) {
                                IOException iOException0 = new IOException("Canceled");
                                dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.this.val$callback.onFailure(ExecutorCallbackCall.this, iOException0);
                                return;
                            }
                            dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.this.val$callback.onResponse(ExecutorCallbackCall.this, this.val$response);
                        }
                    }

                }
            }

        }

        @Override  // dji.thirdparty.retrofit2.Call
        public Response execute() throws IOException {
        }

        @Override  // dji.thirdparty.retrofit2.Call
        public boolean isCanceled() {
        }

        @Override  // dji.thirdparty.retrofit2.Call
        public boolean isExecuted() {
        }

        @Override  // dji.thirdparty.retrofit2.Call
        public Request request() {
        }
    }

    final Executor callbackExecutor;

    ExecutorCallAdapterFactory(Executor executor0) {
    }

    @Override  // dji.thirdparty.retrofit2.CallAdapter$Factory
    public CallAdapter get(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {

        class dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.1 implements CallAdapter {
            final Type val$responseType;

            dji.thirdparty.retrofit2.ExecutorCallAdapterFactory.1(Type type0) {
                ExecutorCallAdapterFactory.this = executorCallAdapterFactory0;
                this.val$responseType = type0;
                super();
            }

            public Call adapt(Call call0) {
            }

            @Override  // dji.thirdparty.retrofit2.CallAdapter
            public Object adapt(Call call0) {
            }

            @Override  // dji.thirdparty.retrofit2.CallAdapter
            public Type responseType() {
                return this.val$responseType;
            }
        }

    }
}

