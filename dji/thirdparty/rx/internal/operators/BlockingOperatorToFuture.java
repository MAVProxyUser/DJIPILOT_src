package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockingOperatorToFuture {
    public static Future toFuture(Observable observable0) {

        final class dji.thirdparty.rx.internal.operators.BlockingOperatorToFuture.2 implements Future {
            private volatile boolean cancelled;
            final AtomicReference val$error;
            final CountDownLatch val$finished;
            final Subscription val$s;
            final AtomicReference val$value;

            dji.thirdparty.rx.internal.operators.BlockingOperatorToFuture.2(CountDownLatch countDownLatch0, Subscription subscription0, AtomicReference atomicReference0, AtomicReference atomicReference1) {
            }

            @Override
            public boolean cancel(boolean z) {
                if(this.val$finished.getCount() > 0L) {
                    this.cancelled = true;
                    this.val$s.unsubscribe();
                    this.val$finished.countDown();
                    return true;
                }
                return false;
            }

            @Override
            public Object get() throws InterruptedException, ExecutionException {
            }

            @Override
            public Object get(long v, TimeUnit timeUnit0) throws InterruptedException, ExecutionException, TimeoutException {
            }

            private Object getValue() throws ExecutionException {
            }

            @Override
            public boolean isCancelled() {
                return this.cancelled;
            }

            @Override
            public boolean isDone() {
            }
        }


        final class dji.thirdparty.rx.internal.operators.BlockingOperatorToFuture.1 extends Subscriber {
            final AtomicReference val$error;
            final CountDownLatch val$finished;
            final AtomicReference val$value;

            dji.thirdparty.rx.internal.operators.BlockingOperatorToFuture.1(CountDownLatch countDownLatch0, AtomicReference atomicReference0, AtomicReference atomicReference1) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }

    }
}

