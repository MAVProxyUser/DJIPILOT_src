package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import okhttp3.Request;

final class ExecutorCallAdapterFactory extends Factory {
    static final class ExecutorCallbackCall implements Call {
        final Executor callbackExecutor;
        final Call delegate;

        ExecutorCallbackCall(Executor executor0, Call call0) {
        }

        @Override  // retrofit2.Call
        public void cancel() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
            return this.clone();
        }

        @Override  // retrofit2.Call
        public Call clone() {
        }

        @Override  // retrofit2.Call
        public void enqueue(Callback callback0) {

            class retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1 implements Callback {
                final Callback val$callback;

                retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1(ExecutorCallbackCall executorCallAdapterFactory$ExecutorCallbackCall0, Callback callback0) {
                }

                @Override  // retrofit2.Callback
                public void onFailure(Call call0, Throwable throwable0) {

                    class retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.2 implements Runnable {
                        final Throwable val$t;

                        retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.2(retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1 executorCallAdapterFactory$ExecutorCallbackCall$10, Throwable throwable0) {
                        }

                        @Override
                        public void run() {
                        }
                    }

                }

                @Override  // retrofit2.Callback
                public void onResponse(Call call0, Response response0) {
                    retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.1 executorCallAdapterFactory$ExecutorCallbackCall$1$10 = new Runnable(response0) {
                        final Response val$response;

                        @Override
                        public void run() {
                            if(ExecutorCallbackCall.this.delegate.isCanceled()) {
                                IOException iOException0 = new IOException("Canceled");
                                retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.this.val$callback.onFailure(ExecutorCallbackCall.this, iOException0);
                                return;
                            }
                            retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.this.val$callback.onResponse(ExecutorCallbackCall.this, this.val$response);
                        }
                    };
                    ExecutorCallbackCall.this.callbackExecutor.execute(executorCallAdapterFactory$ExecutorCallbackCall$1$10);
                }
            }

        }

        @Override  // retrofit2.Call
        public Response execute() throws IOException {
        }

        @Override  // retrofit2.Call
        public boolean isCanceled() {
            return this.delegate.isCanceled();
        }

        @Override  // retrofit2.Call
        public boolean isExecuted() {
            return this.delegate.isExecuted();
        }

        @Override  // retrofit2.Call
        public Request request() {
            return this.delegate.request();
        }
    }

    final Executor callbackExecutor;

    ExecutorCallAdapterFactory(Executor executor0) {
    }

    @Override  // retrofit2.CallAdapter$Factory
    public CallAdapter get(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {
        return ExecutorCallAdapterFactory.getRawType(type0) != Call.class ? null : new CallAdapter(Utils.getCallResponseType(type0)) {
            final Type val$responseType;

            @Override  // retrofit2.CallAdapter
            public Object adapt(Call call0) {
            }

            public Call adapt(Call call0) {
            }

            @Override  // retrofit2.CallAdapter
            public Type responseType() {
                return this.val$responseType;
            }
        };
    }
}

