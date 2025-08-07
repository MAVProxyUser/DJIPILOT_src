package dji.thirdparty.rx.observables;

import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.internal.operators.NotificationLite;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockingObservable {
    static final Object ON_START;
    static final Object SET_PRODUCER;
    static final Object UNSUBSCRIBE;
    private final Observable o;

    static {
    }

    private BlockingObservable(Observable observable0) {
    }

    private Object blockForSingle(Observable observable0) {

        class dji.thirdparty.rx.observables.BlockingObservable.3 extends Subscriber {
            final CountDownLatch val$latch;
            final AtomicReference val$returnException;
            final AtomicReference val$returnItem;

            dji.thirdparty.rx.observables.BlockingObservable.3(BlockingObservable blockingObservable0, CountDownLatch countDownLatch0, AtomicReference atomicReference0, AtomicReference atomicReference1) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
                this.val$latch.countDown();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }

    }

    public Object first() {
    }

    public Object first(Func1 func10) {
    }

    public Object firstOrDefault(Object object0) {
    }

    public Object firstOrDefault(Object object0, Func1 func10) {
    }

    public void forEach(Action1 action10) {

        class dji.thirdparty.rx.observables.BlockingObservable.1 extends Subscriber {
            final AtomicReference val$exceptionFromOnError;
            final CountDownLatch val$latch;
            final Action1 val$onNext;

            dji.thirdparty.rx.observables.BlockingObservable.1(BlockingObservable blockingObservable0, CountDownLatch countDownLatch0, AtomicReference atomicReference0, Action1 action10) {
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

    public static BlockingObservable from(Observable observable0) {
    }

    public Iterator getIterator() {
    }

    public Object last() {
    }

    public Object last(Func1 func10) {
    }

    public Object lastOrDefault(Object object0) {
    }

    public Object lastOrDefault(Object object0, Func1 func10) {
    }

    public Iterable latest() {
    }

    public Iterable mostRecent(Object object0) {
    }

    public Iterable next() {
    }

    public Object single() {
    }

    public Object single(Func1 func10) {
    }

    public Object singleOrDefault(Object object0) {
    }

    public Object singleOrDefault(Object object0, Func1 func10) {
    }

    public void subscribe() {

        class dji.thirdparty.rx.observables.BlockingObservable.4 extends Subscriber {
            final CountDownLatch val$cdl;
            final Throwable[] val$error;

            dji.thirdparty.rx.observables.BlockingObservable.4(Throwable[] arr_throwable, CountDownLatch countDownLatch0) {
                BlockingObservable.this = blockingObservable0;
                this.val$error = arr_throwable;
                this.val$cdl = countDownLatch0;
                super();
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

    public void subscribe(Observer observer0) {

        class dji.thirdparty.rx.observables.BlockingObservable.5 extends Subscriber {
            final NotificationLite val$nl;
            final BlockingQueue val$queue;

            dji.thirdparty.rx.observables.BlockingObservable.5(BlockingObservable blockingObservable0, BlockingQueue blockingQueue0, NotificationLite notificationLite0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
                this.val$queue.offer(this.val$nl.completed());
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }

    }

    public void subscribe(Subscriber subscriber0) {

        class dji.thirdparty.rx.observables.BlockingObservable.6 extends Subscriber {
            final NotificationLite val$nl;
            final BlockingQueue val$queue;
            final Producer[] val$theProducer;

            dji.thirdparty.rx.observables.BlockingObservable.6(BlockingObservable blockingObservable0, BlockingQueue blockingQueue0, NotificationLite notificationLite0, Producer[] arr_producer) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
                Object object0 = this.val$nl.error(throwable0);
                this.val$queue.offer(object0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.rx.Subscriber
            public void onStart() {
            }

            @Override  // dji.thirdparty.rx.Subscriber
            public void setProducer(Producer producer0) {
            }
        }


        class dji.thirdparty.rx.observables.BlockingObservable.7 implements Action0 {
            final BlockingQueue val$queue;

            dji.thirdparty.rx.observables.BlockingObservable.7(BlockingQueue blockingQueue0) {
                BlockingObservable.this = blockingObservable0;
                this.val$queue = blockingQueue0;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
                this.val$queue.offer(BlockingObservable.UNSUBSCRIBE);
            }
        }

    }

    public void subscribe(Action1 action10) {

        class dji.thirdparty.rx.observables.BlockingObservable.8 implements Action1 {
            dji.thirdparty.rx.observables.BlockingObservable.8(BlockingObservable blockingObservable0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }

            public void call(Throwable throwable0) {
            }
        }

    }

    public void subscribe(Action1 action10, Action1 action11) {
    }

    public void subscribe(Action1 action10, Action1 action11, Action0 action00) {

        class dji.thirdparty.rx.observables.BlockingObservable.9 implements Observer {
            final Action0 val$onCompleted;
            final Action1 val$onError;
            final Action1 val$onNext;

            dji.thirdparty.rx.observables.BlockingObservable.9(BlockingObservable blockingObservable0, Action1 action10, Action1 action11, Action0 action00) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
                this.val$onCompleted.call();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
                this.val$onError.call(throwable0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }

    }

    public Future toFuture() {
    }

    public Iterable toIterable() {

        class dji.thirdparty.rx.observables.BlockingObservable.2 implements Iterable {
            dji.thirdparty.rx.observables.BlockingObservable.2(BlockingObservable blockingObservable0) {
            }

            @Override
            public Iterator iterator() {
            }
        }

    }
}

