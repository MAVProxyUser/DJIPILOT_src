package dji.sdk.mission.timeline.utils;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;

public class RetryExecutor {
    public static abstract class BaseRetryCommand {
        private int maxRetries;
        private int retryCount;
        private int retryDelayInSecond;

        public BaseRetryCommand() {
            this.retryCount = 0;
            this.maxRetries = 10;
            this.retryDelayInSecond = 2;
        }

        static int access$100(BaseRetryCommand retryExecutor$BaseRetryCommand0) {
        }

        static int access$108(BaseRetryCommand retryExecutor$BaseRetryCommand0) {
        }

        static int access$200(BaseRetryCommand retryExecutor$BaseRetryCommand0) {
        }

        static int access$300(BaseRetryCommand retryExecutor$BaseRetryCommand0) {
            return retryExecutor$BaseRetryCommand0.retryDelayInSecond;
        }

        public int getMaxRetries() {
        }

        public int getRetryCount() {
        }

        public int getRetryDelayInSecond() {
        }

        public abstract void onExecute(CompletionCallback arg1);

        public void setMaxRetries(int v) {
        }

        public void setRetryCount(int v) {
        }

        public void setRetryDelayInSecond(int v) {
            this.retryDelayInSecond = v;
        }

        @Override
        public String toString() {
        }
    }

    static class LazyHolder {
        private static final RetryExecutor INSTANCE;

        static {
        }

        static RetryExecutor access$000() {
        }
    }

    private CompositeSubscription subscriptions;

    public static RetryExecutor getInstance() {
    }

    public void run(BaseRetryCommand retryExecutor$BaseRetryCommand0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mission.timeline.utils.RetryExecutor.1 extends Subscriber {
            final CompletionCallback val$callback;

            dji.sdk.mission.timeline.utils.RetryExecutor.1(CompletionCallback commonCallbacks$CompletionCallback0) {
                RetryExecutor.this = retryExecutor0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            public void onNext(DJIError dJIError0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }


        class dji.sdk.mission.timeline.utils.RetryExecutor.2 implements OnSubscribe {
            final BaseRetryCommand val$currentCmd;

            dji.sdk.mission.timeline.utils.RetryExecutor.2(RetryExecutor retryExecutor0, BaseRetryCommand retryExecutor$BaseRetryCommand0) {
            }

            public void call(Subscriber subscriber0) {

                class dji.sdk.mission.timeline.utils.RetryExecutor.2.1 implements CompletionCallback {
                    final Subscriber val$subscriber;

                    dji.sdk.mission.timeline.utils.RetryExecutor.2.1(dji.sdk.mission.timeline.utils.RetryExecutor.2 retryExecutor$20, Subscriber subscriber0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                    public void onResult(DJIError dJIError0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.sdk.mission.timeline.utils.RetryExecutor.3 implements Func1 {
            final BaseRetryCommand val$currentCmd;

            dji.sdk.mission.timeline.utils.RetryExecutor.3(BaseRetryCommand retryExecutor$BaseRetryCommand0) {
                RetryExecutor.this = retryExecutor0;
                this.val$currentCmd = retryExecutor$BaseRetryCommand0;
                super();
            }

            public Boolean call(DJIError dJIError0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return this.call(((DJIError)object0));
            }
        }


        class dji.sdk.mission.timeline.utils.RetryExecutor.4 implements Func1 {
            final BaseRetryCommand val$currentCmd;

            dji.sdk.mission.timeline.utils.RetryExecutor.4(BaseRetryCommand retryExecutor$BaseRetryCommand0) {
                RetryExecutor.this = retryExecutor0;
                this.val$currentCmd = retryExecutor$BaseRetryCommand0;
                super();
            }

            public Boolean call(DJIError dJIError0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }
}

