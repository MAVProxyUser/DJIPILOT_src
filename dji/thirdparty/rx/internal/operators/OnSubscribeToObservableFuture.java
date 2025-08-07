package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class OnSubscribeToObservableFuture {
    static class ToObservableFuture implements OnSubscribe {
        final Future that;
        private final long time;
        private final TimeUnit unit;

        public ToObservableFuture(Future future0) {
        }

        public ToObservableFuture(Future future0, long v, TimeUnit timeUnit0) {
            this.that = future0;
            this.time = v;
            this.unit = timeUnit0;
        }

        public void call(Subscriber subscriber0) {

            class dji.thirdparty.rx.internal.operators.OnSubscribeToObservableFuture.ToObservableFuture.1 implements Action0 {
                dji.thirdparty.rx.internal.operators.OnSubscribeToObservableFuture.ToObservableFuture.1() {
                    ToObservableFuture.this = onSubscribeToObservableFuture$ToObservableFuture0;
                    super();
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }

        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
        }
    }

    public static OnSubscribe toObservableFuture(Future future0) {
    }

    public static OnSubscribe toObservableFuture(Future future0, long v, TimeUnit timeUnit0) {
    }
}

