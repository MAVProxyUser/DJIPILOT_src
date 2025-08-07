package dji.thirdparty.rx;

import dji.thirdparty.rx.exceptions.CompositeException;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Actions;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.functions.Func2;
import dji.thirdparty.rx.internal.util.SubscriptionList;
import dji.thirdparty.rx.internal.util.UtilityFunctions;
import dji.thirdparty.rx.plugins.RxJavaErrorHandler;
import dji.thirdparty.rx.schedulers.Schedulers;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.thirdparty.rx.subscriptions.MultipleAssignmentSubscription;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import dji.thirdparty.rx.subscriptions.Subscriptions;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

public class Completable {
    public interface CompletableOnSubscribe extends Action1 {
    }

    public interface CompletableOperator extends Func1 {
    }

    public interface CompletableSubscriber {
        void onCompleted();

        void onError(Throwable arg1);

        void onSubscribe(Subscription arg1);
    }

    public interface CompletableTransformer extends Func1 {
    }

    static final Completable COMPLETE;
    static final RxJavaErrorHandler ERROR_HANDLER;
    static final Completable NEVER;
    private final CompletableOnSubscribe onSubscribe;

    static {
    }

    protected Completable(CompletableOnSubscribe completable$CompletableOnSubscribe0) {
        this.onSubscribe = completable$CompletableOnSubscribe0;
    }

    static void access$000(Throwable throwable0) {
        Completable.deliverUncaughtException(throwable0);
    }

    public static Completable amb(Iterable iterable0) {

        final class dji.thirdparty.rx.Completable.4 implements CompletableOnSubscribe {
            final Iterable val$sources;

            dji.thirdparty.rx.Completable.4(Iterable iterable0) {
                this.val$sources = iterable0;
                super();
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {

                class dji.thirdparty.rx.Completable.4.1 implements CompletableSubscriber {
                    final AtomicBoolean val$once;
                    final CompletableSubscriber val$s;
                    final CompositeSubscription val$set;

                    dji.thirdparty.rx.Completable.4.1(dji.thirdparty.rx.Completable.4 completable$40, AtomicBoolean atomicBoolean0, CompositeSubscription compositeSubscription0, CompletableSubscriber completable$CompletableSubscriber0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static Completable amb(Completable[] arr_completable) {

        final class dji.thirdparty.rx.Completable.3 implements CompletableOnSubscribe {
            final Completable[] val$sources;

            dji.thirdparty.rx.Completable.3(Completable[] arr_completable) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {
                CompositeSubscription compositeSubscription0 = new CompositeSubscription();
                completable$CompletableSubscriber0.onSubscribe(compositeSubscription0);
                AtomicBoolean atomicBoolean0 = new AtomicBoolean();
                dji.thirdparty.rx.Completable.3.1 completable$3$10 = new CompletableSubscriber(atomicBoolean0, compositeSubscription0, completable$CompletableSubscriber0) {
                    final AtomicBoolean val$once;
                    final CompletableSubscriber val$s;
                    final CompositeSubscription val$set;

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {
                        if(this.val$once.compareAndSet(false, true)) {
                            this.val$set.unsubscribe();
                            this.val$s.onError(throwable0);
                        }
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {
                    }
                };
                Completable[] arr_completable = this.val$sources;
                for(int v = 0; v < arr_completable.length; ++v) {
                    Completable completable0 = arr_completable[v];
                    if(compositeSubscription0.isUnsubscribed()) {
                        return;
                    }
                    if(completable0 == null) {
                        NullPointerException nullPointerException0 = new NullPointerException("One of the sources is null");
                        if(atomicBoolean0.compareAndSet(false, true)) {
                            compositeSubscription0.unsubscribe();
                            completable$CompletableSubscriber0.onError(nullPointerException0);
                        }
                        return;
                    }
                    if((atomicBoolean0.get()) || (compositeSubscription0.isUnsubscribed())) {
                        return;
                    }
                    completable0.subscribe(completable$3$10);
                }
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((CompletableSubscriber)object0));
            }
        }

    }

    public final Completable ambWith(Completable completable0) {
    }

    public final Observable andThen(Observable observable0) {
    }

    public final Single andThen(Single single0) {
    }

    public final void await() {

        class dji.thirdparty.rx.Completable.14 implements CompletableSubscriber {
            final CountDownLatch val$cdl;
            final Throwable[] val$err;

            dji.thirdparty.rx.Completable.14(Completable completable0, CountDownLatch countDownLatch0, Throwable[] arr_throwable) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onError(Throwable throwable0) {
                this.val$err[0] = throwable0;
                this.val$cdl.countDown();
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onSubscribe(Subscription subscription0) {
            }
        }

    }

    public final boolean await(long v, TimeUnit timeUnit0) {

        class dji.thirdparty.rx.Completable.15 implements CompletableSubscriber {
            final CountDownLatch val$cdl;
            final Throwable[] val$err;

            dji.thirdparty.rx.Completable.15(Completable completable0, CountDownLatch countDownLatch0, Throwable[] arr_throwable) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onCompleted() {
                this.val$cdl.countDown();
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onSubscribe(Subscription subscription0) {
            }
        }

    }

    public static Completable complete() {
    }

    public final Completable compose(CompletableTransformer completable$CompletableTransformer0) {
    }

    public static Completable concat(Observable observable0) {
    }

    public static Completable concat(Observable observable0, int v) {
    }

    public static Completable concat(Iterable iterable0) {
    }

    public static Completable concat(Completable[] arr_completable) {
    }

    public final Completable concatWith(Completable completable0) {
    }

    public static Completable create(CompletableOnSubscribe completable$CompletableOnSubscribe0) {
        Completable.requireNonNull(completable$CompletableOnSubscribe0);
        try {
            return new Completable(completable$CompletableOnSubscribe0);
        }
        catch(NullPointerException nullPointerException0) {
            throw nullPointerException0;
        }
        catch(Throwable throwable0) {
            throw Completable.toNpe(throwable0);
        }
    }

    public static Completable defer(Func0 func00) {

        final class dji.thirdparty.rx.Completable.5 implements CompletableOnSubscribe {
            final Func0 val$completableFunc0;

            dji.thirdparty.rx.Completable.5(Func0 func00) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Completable delay(long v, TimeUnit timeUnit0) {
        return this.delay(v, timeUnit0, Schedulers.computation(), false);
    }

    public final Completable delay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Completable delay(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {

        class dji.thirdparty.rx.Completable.16 implements CompletableOnSubscribe {
            final long val$delay;
            final boolean val$delayError;
            final Scheduler val$scheduler;
            final TimeUnit val$unit;

            dji.thirdparty.rx.Completable.16(Completable completable0, Scheduler scheduler0, long v, TimeUnit timeUnit0, boolean z) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {

                class dji.thirdparty.rx.Completable.16.1 implements CompletableSubscriber {
                    final CompletableSubscriber val$s;
                    final CompositeSubscription val$set;
                    final Worker val$w;

                    dji.thirdparty.rx.Completable.16.1(CompositeSubscription compositeSubscription0, Worker scheduler$Worker0, CompletableSubscriber completable$CompletableSubscriber0) {
                        dji.thirdparty.rx.Completable.16.this = completable$160;
                        this.val$set = compositeSubscription0;
                        this.val$w = scheduler$Worker0;
                        this.val$s = completable$CompletableSubscriber0;
                        super();
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {

                        class dji.thirdparty.rx.Completable.16.1.1 implements Action0 {
                            dji.thirdparty.rx.Completable.16.1.1(dji.thirdparty.rx.Completable.16.1 completable$16$10) {
                            }

                            @Override  // dji.thirdparty.rx.functions.Action0
                            public void call() {
                            }
                        }

                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {

                        class dji.thirdparty.rx.Completable.16.1.2 implements Action0 {
                            final Throwable val$e;

                            dji.thirdparty.rx.Completable.16.1.2(dji.thirdparty.rx.Completable.16.1 completable$16$10, Throwable throwable0) {
                            }

                            @Override  // dji.thirdparty.rx.functions.Action0
                            public void call() {
                            }
                        }

                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private static void deliverUncaughtException(Throwable throwable0) {
        Thread thread0 = Thread.currentThread();
        thread0.getUncaughtExceptionHandler().uncaughtException(thread0, throwable0);
    }

    public final Completable doAfterTerminate(Action0 action00) {
    }

    @Deprecated
    public final Completable doOnComplete(Action0 action00) {
        return this.doOnCompleted(action00);
    }

    public final Completable doOnCompleted(Action0 action00) {
        return this.doOnLifecycle(Actions.empty(), Actions.empty(), action00, Actions.empty(), Actions.empty());
    }

    public final Completable doOnError(Action1 action10) {
    }

    protected final Completable doOnLifecycle(Action1 action10, Action1 action11, Action0 action00, Action0 action01, Action0 action02) {

        class dji.thirdparty.rx.Completable.17 implements CompletableOnSubscribe {
            final Action0 val$onAfterComplete;
            final Action0 val$onComplete;
            final Action1 val$onError;
            final Action1 val$onSubscribe;
            final Action0 val$onUnsubscribe;

            dji.thirdparty.rx.Completable.17(Action0 action00, Action0 action01, Action1 action10, Action1 action11, Action0 action02) {
                Completable.this = completable0;
                this.val$onComplete = action00;
                this.val$onAfterComplete = action01;
                this.val$onError = action10;
                this.val$onSubscribe = action11;
                this.val$onUnsubscribe = action02;
                super();
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {
                dji.thirdparty.rx.Completable.17.1 completable$17$10 = new CompletableSubscriber(completable$CompletableSubscriber0) {
                    final CompletableSubscriber val$s;

                    {
                        dji.thirdparty.rx.Completable.17.this = completable$170;
                        this.val$s = completable$CompletableSubscriber0;
                        super();
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {
                        try {
                            dji.thirdparty.rx.Completable.17.this.val$onSubscribe.call(subscription0);
                        }
                        catch(Throwable throwable0) {
                            subscription0.unsubscribe();
                            this.val$s.onSubscribe(Subscriptions.unsubscribed());
                            this.val$s.onError(throwable0);
                            return;
                        }
                        Subscription subscription1 = Subscriptions.create(new Action0(subscription0) {
                            final Subscription val$d;

                            @Override  // dji.thirdparty.rx.functions.Action0
                            public void call() {
                            }
                        });
                        this.val$s.onSubscribe(subscription1);
                    }
                };
                Completable.this.subscribe(completable$17$10);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Completable doOnSubscribe(Action1 action10) {
    }

    public final Completable doOnTerminate(Action0 action00) {
        return this.doOnLifecycle(Actions.empty(), new Action1(action00) {
            final Action0 val$onTerminate;

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }

            public void call(Throwable throwable0) {
            }
        }, action00, Actions.empty(), Actions.empty());
    }

    public final Completable doOnUnsubscribe(Action0 action00) {
    }

    public final Completable endWith(Completable completable0) {
    }

    public final Observable endWith(Observable observable0) {
    }

    public static Completable error(Func0 func00) {

        final class dji.thirdparty.rx.Completable.6 implements CompletableOnSubscribe {
            final Func0 val$errorFunc0;

            dji.thirdparty.rx.Completable.6(Func0 func00) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static Completable error(Throwable throwable0) {

        final class dji.thirdparty.rx.Completable.7 implements CompletableOnSubscribe {
            final Throwable val$error;

            dji.thirdparty.rx.Completable.7(Throwable throwable0) {
                this.val$error = throwable0;
                super();
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static Completable fromAction(Action0 action00) {
        Completable.requireNonNull(action00);
        return Completable.create(new CompletableOnSubscribe(action00) {
            final Action0 val$action;

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        });
    }

    public static Completable fromCallable(Callable callable0) {
        Completable.requireNonNull(callable0);
        return Completable.create(new CompletableOnSubscribe(callable0) {
            final Callable val$callable;

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        });
    }

    public static Completable fromFuture(Future future0) {
        Completable.requireNonNull(future0);
        return Completable.fromObservable(Observable.from(future0));
    }

    public static Completable fromObservable(Observable observable0) {

        final class dji.thirdparty.rx.Completable.10 implements CompletableOnSubscribe {
            final Observable val$flowable;

            dji.thirdparty.rx.Completable.10(Observable observable0) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {

                class dji.thirdparty.rx.Completable.10.1 extends Subscriber {
                    final CompletableSubscriber val$cs;

                    dji.thirdparty.rx.Completable.10.1(dji.thirdparty.rx.Completable.10 completable$100, CompletableSubscriber completable$CompletableSubscriber0) {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onError(Throwable throwable0) {
                        this.val$cs.onError(throwable0);
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onNext(Object object0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static Completable fromSingle(Single single0) {

        final class dji.thirdparty.rx.Completable.11 implements CompletableOnSubscribe {
            final Single val$single;

            dji.thirdparty.rx.Completable.11(Single single0) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {

                class dji.thirdparty.rx.Completable.11.1 extends SingleSubscriber {
                    final CompletableSubscriber val$s;

                    dji.thirdparty.rx.Completable.11.1(dji.thirdparty.rx.Completable.11 completable$110, CompletableSubscriber completable$CompletableSubscriber0) {
                    }

                    @Override  // dji.thirdparty.rx.SingleSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.SingleSubscriber
                    public void onSuccess(Object object0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Throwable get() {

        class dji.thirdparty.rx.Completable.19 implements CompletableSubscriber {
            final CountDownLatch val$cdl;
            final Throwable[] val$err;

            dji.thirdparty.rx.Completable.19(CountDownLatch countDownLatch0, Throwable[] arr_throwable) {
                Completable.this = completable0;
                this.val$cdl = countDownLatch0;
                this.val$err = arr_throwable;
                super();
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onError(Throwable throwable0) {
                this.val$err[0] = throwable0;
                this.val$cdl.countDown();
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onSubscribe(Subscription subscription0) {
            }
        }

    }

    public final Throwable get(long v, TimeUnit timeUnit0) {
        Completable.requireNonNull(timeUnit0);
        CountDownLatch countDownLatch0 = new CountDownLatch(1);
        Throwable[] arr_throwable = new Throwable[1];
        this.subscribe(new CompletableSubscriber(countDownLatch0, arr_throwable) {
            final CountDownLatch val$cdl;
            final Throwable[] val$err;

            {
                Completable.this = completable0;
                this.val$cdl = countDownLatch0;
                this.val$err = arr_throwable;
                super();
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onCompleted() {
                this.val$cdl.countDown();
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onSubscribe(Subscription subscription0) {
            }
        });
        if(countDownLatch0.getCount() == 0L) {
            return arr_throwable[0];
        }
        try {
            boolean z = countDownLatch0.await(v, timeUnit0);
        }
        catch(InterruptedException interruptedException0) {
            throw Exceptions.propagate(interruptedException0);
        }
        if(z) {
            return arr_throwable[0];
        }
        Exceptions.propagate(new TimeoutException());
        return null;
    }

    public final Completable lift(CompletableOperator completable$CompletableOperator0) {

        class dji.thirdparty.rx.Completable.21 implements CompletableOnSubscribe {
            final CompletableOperator val$onLift;

            dji.thirdparty.rx.Completable.21(Completable completable0, CompletableOperator completable$CompletableOperator0) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static Completable merge(Observable observable0) {
    }

    public static Completable merge(Observable observable0, int v) {
    }

    public static Completable merge(Iterable iterable0) {
    }

    public static Completable merge(Completable[] arr_completable) {
    }

    protected static Completable merge0(Observable observable0, int v, boolean z) {
    }

    public static Completable mergeDelayError(Observable observable0) {
    }

    public static Completable mergeDelayError(Observable observable0, int v) {
    }

    public static Completable mergeDelayError(Iterable iterable0) {
    }

    public static Completable mergeDelayError(Completable[] arr_completable) {
    }

    public final Completable mergeWith(Completable completable0) {
    }

    public static Completable never() {
    }

    public final Completable observeOn(Scheduler scheduler0) {

        class dji.thirdparty.rx.Completable.22 implements CompletableOnSubscribe {
            final Scheduler val$scheduler;

            dji.thirdparty.rx.Completable.22(Completable completable0, Scheduler scheduler0) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {

                class dji.thirdparty.rx.Completable.22.1 implements CompletableSubscriber {
                    final SubscriptionList val$ad;
                    final CompletableSubscriber val$s;
                    final Worker val$w;

                    dji.thirdparty.rx.Completable.22.1(dji.thirdparty.rx.Completable.22 completable$220, Worker scheduler$Worker0, CompletableSubscriber completable$CompletableSubscriber0, SubscriptionList subscriptionList0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {

                        class dji.thirdparty.rx.Completable.22.1.1 implements Action0 {
                            dji.thirdparty.rx.Completable.22.1.1(dji.thirdparty.rx.Completable.22.1 completable$22$10) {
                            }

                            @Override  // dji.thirdparty.rx.functions.Action0
                            public void call() {
                            }
                        }

                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {

                        class dji.thirdparty.rx.Completable.22.1.2 implements Action0 {
                            final Throwable val$e;

                            dji.thirdparty.rx.Completable.22.1.2(dji.thirdparty.rx.Completable.22.1 completable$22$10, Throwable throwable0) {
                            }

                            @Override  // dji.thirdparty.rx.functions.Action0
                            public void call() {
                            }
                        }

                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Completable onErrorComplete() {
        return this.onErrorComplete(UtilityFunctions.alwaysTrue());
    }

    public final Completable onErrorComplete(Func1 func10) {

        class dji.thirdparty.rx.Completable.23 implements CompletableOnSubscribe {
            final Func1 val$predicate;

            dji.thirdparty.rx.Completable.23(Completable completable0, Func1 func10) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {

                class dji.thirdparty.rx.Completable.23.1 implements CompletableSubscriber {
                    final CompletableSubscriber val$s;

                    dji.thirdparty.rx.Completable.23.1(dji.thirdparty.rx.Completable.23 completable$230, CompletableSubscriber completable$CompletableSubscriber0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {
                        this.val$s.onSubscribe(subscription0);
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Completable onErrorResumeNext(Func1 func10) {

        class dji.thirdparty.rx.Completable.24 implements CompletableOnSubscribe {
            final Func1 val$errorMapper;

            dji.thirdparty.rx.Completable.24(Completable completable0, Func1 func10) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {

                class dji.thirdparty.rx.Completable.24.1 implements CompletableSubscriber {
                    final CompletableSubscriber val$s;
                    final SerialSubscription val$sd;

                    dji.thirdparty.rx.Completable.24.1(dji.thirdparty.rx.Completable.24 completable$240, CompletableSubscriber completable$CompletableSubscriber0, SerialSubscription serialSubscription0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {

                        class dji.thirdparty.rx.Completable.24.1.1 implements CompletableSubscriber {
                            dji.thirdparty.rx.Completable.24.1.1(dji.thirdparty.rx.Completable.24.1 completable$24$10) {
                            }

                            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                            public void onCompleted() {
                            }

                            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                            public void onError(Throwable throwable0) {
                            }

                            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                            public void onSubscribe(Subscription subscription0) {
                                dji.thirdparty.rx.Completable.24.1.this.val$sd.set(subscription0);
                            }
                        }

                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Completable repeat() {
        return Completable.fromObservable(this.toObservable().repeat());
    }

    public final Completable repeat(long v) {
    }

    public final Completable repeatWhen(Func1 func10) {
    }

    static Object requireNonNull(Object object0) {
    }

    public final Completable retry() {
    }

    public final Completable retry(long v) {
    }

    public final Completable retry(Func2 func20) {
    }

    public final Completable retryWhen(Func1 func10) {
    }

    public final Completable startWith(Completable completable0) {
    }

    public final Observable startWith(Observable observable0) {
        Completable.requireNonNull(observable0);
        return this.toObservable().startWith(observable0);
    }

    public final Subscription subscribe() {

        class dji.thirdparty.rx.Completable.25 implements CompletableSubscriber {
            final MultipleAssignmentSubscription val$mad;

            dji.thirdparty.rx.Completable.25(Completable completable0, MultipleAssignmentSubscription multipleAssignmentSubscription0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onCompleted() {
                this.val$mad.unsubscribe();
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onSubscribe(Subscription subscription0) {
            }
        }

    }

    public final Subscription subscribe(Action0 action00) {

        class dji.thirdparty.rx.Completable.26 implements CompletableSubscriber {
            final MultipleAssignmentSubscription val$mad;
            final Action0 val$onComplete;

            dji.thirdparty.rx.Completable.26(Completable completable0, Action0 action00, MultipleAssignmentSubscription multipleAssignmentSubscription0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onSubscribe(Subscription subscription0) {
            }
        }

    }

    public final Subscription subscribe(Action1 action10, Action0 action00) {

        class dji.thirdparty.rx.Completable.27 implements CompletableSubscriber {
            final MultipleAssignmentSubscription val$mad;
            final Action0 val$onComplete;
            final Action1 val$onError;

            dji.thirdparty.rx.Completable.27(Action0 action00, MultipleAssignmentSubscription multipleAssignmentSubscription0, Action1 action10) {
                Completable.this = completable0;
                this.val$onComplete = action00;
                this.val$mad = multipleAssignmentSubscription0;
                this.val$onError = action10;
                super();
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onCompleted() {
                try {
                    this.val$onComplete.call();
                }
                catch(Throwable throwable0) {
                    this.onError(throwable0);
                    return;
                }
                this.val$mad.unsubscribe();
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onSubscribe(Subscription subscription0) {
            }
        }

    }

    public final void subscribe(CompletableSubscriber completable$CompletableSubscriber0) {
    }

    public final void subscribe(Subscriber subscriber0) {
        Completable.requireNonNull(subscriber0);
        if(subscriber0 == null) {
            throw new NullPointerException("The RxJavaPlugins.onSubscribe returned a null Subscriber");
        }
        try {
            this.subscribe(new CompletableSubscriber(subscriber0) {
                final Subscriber val$sw;

                @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                public void onCompleted() {
                }

                @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                public void onError(Throwable throwable0) {
                    this.val$sw.onError(throwable0);
                }

                @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                public void onSubscribe(Subscription subscription0) {
                    this.val$sw.add(subscription0);
                }
            });
            return;
        }
        catch(NullPointerException nullPointerException0) {
        }
        catch(Throwable throwable0) {
            throw Completable.toNpe(throwable0);
        }
        throw nullPointerException0;
    }

    public final Completable subscribeOn(Scheduler scheduler0) {

        class dji.thirdparty.rx.Completable.29 implements CompletableOnSubscribe {
            final Scheduler val$scheduler;

            dji.thirdparty.rx.Completable.29(Completable completable0, Scheduler scheduler0) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {

                class dji.thirdparty.rx.Completable.29.1 implements Action0 {
                    final CompletableSubscriber val$s;
                    final Worker val$w;

                    dji.thirdparty.rx.Completable.29.1(dji.thirdparty.rx.Completable.29 completable$290, CompletableSubscriber completable$CompletableSubscriber0, Worker scheduler$Worker0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {
                        try {
                            Completable.this.subscribe(this.val$s);
                        }
                        catch(Throwable throwable0) {
                            this.val$w.unsubscribe();
                            throw throwable0;
                        }
                        this.val$w.unsubscribe();
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Completable timeout(long v, TimeUnit timeUnit0) {
        return this.timeout0(v, timeUnit0, Schedulers.computation(), null);
    }

    public final Completable timeout(long v, TimeUnit timeUnit0, Completable completable0) {
    }

    public final Completable timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Completable timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0, Completable completable0) {
    }

    public final Completable timeout0(long v, TimeUnit timeUnit0, Scheduler scheduler0, Completable completable0) {
    }

    public static Completable timer(long v, TimeUnit timeUnit0) {
    }

    public static Completable timer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        Completable.requireNonNull(timeUnit0);
        Completable.requireNonNull(scheduler0);
        return Completable.create(new CompletableOnSubscribe(scheduler0, v, timeUnit0) {
            final long val$delay;
            final Scheduler val$scheduler;
            final TimeUnit val$unit;

            {
                this.val$scheduler = scheduler0;
                this.val$delay = v;
                this.val$unit = timeUnit0;
                super();
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {

                class dji.thirdparty.rx.Completable.12.1 implements Action0 {
                    final CompletableSubscriber val$s;
                    final Worker val$w;

                    dji.thirdparty.rx.Completable.12.1(CompletableSubscriber completable$CompletableSubscriber0, Worker scheduler$Worker0) {
                        dji.thirdparty.rx.Completable.12.this = completable$120;
                        this.val$s = completable$CompletableSubscriber0;
                        this.val$w = scheduler$Worker0;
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
        });
    }

    public final Object to(Func1 func10) {
    }

    static NullPointerException toNpe(Throwable throwable0) {
        NullPointerException nullPointerException0 = new NullPointerException("Actually not, but can\'t pass out an exception otherwise...");
        nullPointerException0.initCause(throwable0);
        return nullPointerException0;
    }

    public final Observable toObservable() {

        class dji.thirdparty.rx.Completable.30 implements OnSubscribe {
            dji.thirdparty.rx.Completable.30() {
                Completable.this = completable0;
                super();
            }

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Single toSingle(Func0 func00) {

        class dji.thirdparty.rx.Completable.31 implements dji.thirdparty.rx.Single.OnSubscribe {
            final Func0 val$completionValueFunc0;

            dji.thirdparty.rx.Completable.31(Func0 func00) {
                Completable.this = completable0;
                this.val$completionValueFunc0 = func00;
                super();
            }

            public void call(SingleSubscriber singleSubscriber0) {

                class dji.thirdparty.rx.Completable.31.1 implements CompletableSubscriber {
                    final SingleSubscriber val$s;

                    dji.thirdparty.rx.Completable.31.1(SingleSubscriber singleSubscriber0) {
                        dji.thirdparty.rx.Completable.31.this = completable$310;
                        this.val$s = singleSubscriber0;
                        super();
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {
                        this.val$s.add(subscription0);
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Single toSingleDefault(Object object0) {

        class dji.thirdparty.rx.Completable.32 implements Func0 {
            final Object val$completionValue;

            dji.thirdparty.rx.Completable.32(Completable completable0, Object object0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        }

    }

    public final Completable unsubscribeOn(Scheduler scheduler0) {

        class dji.thirdparty.rx.Completable.33 implements CompletableOnSubscribe {
            final Scheduler val$scheduler;

            dji.thirdparty.rx.Completable.33(Completable completable0, Scheduler scheduler0) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {
                dji.thirdparty.rx.Completable.33.1 completable$33$10 = new CompletableSubscriber(completable$CompletableSubscriber0) {
                    final CompletableSubscriber val$s;

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {

                        class dji.thirdparty.rx.Completable.33.1.1 implements Action0 {
                            final Subscription val$d;

                            dji.thirdparty.rx.Completable.33.1.1(dji.thirdparty.rx.Completable.33.1 completable$33$10, Subscription subscription0) {
                            }

                            @Override  // dji.thirdparty.rx.functions.Action0
                            public void call() {

                                class dji.thirdparty.rx.Completable.33.1.1.1 implements Action0 {
                                    final Worker val$w;

                                    dji.thirdparty.rx.Completable.33.1.1.1(Worker scheduler$Worker0) {
                                        dji.thirdparty.rx.Completable.33.1.1.this = completable$33$1$10;
                                        this.val$w = scheduler$Worker0;
                                        super();
                                    }

                                    @Override  // dji.thirdparty.rx.functions.Action0
                                    public void call() {
                                    }
                                }

                            }
                        }

                    }
                };
                Completable.this.subscribe(completable$33$10);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static Completable using(Func0 func00, Func1 func10, Action1 action10) {
        return Completable.using(func00, func10, action10, true);
    }

    public static Completable using(Func0 func00, Func1 func10, Action1 action10, boolean z) {

        final class dji.thirdparty.rx.Completable.13 implements CompletableOnSubscribe {
            final Func1 val$completableFunc1;
            final Action1 val$disposer;
            final boolean val$eager;
            final Func0 val$resourceFunc0;

            dji.thirdparty.rx.Completable.13(Func0 func00, Func1 func10, Action1 action10, boolean z) {
            }

            public void call(CompletableSubscriber completable$CompletableSubscriber0) {
                Completable completable0;
                Object object0;
                try {
                    object0 = this.val$resourceFunc0.call();
                }
                catch(Throwable throwable0) {
                    completable$CompletableSubscriber0.onSubscribe(Subscriptions.unsubscribed());
                    completable$CompletableSubscriber0.onError(throwable0);
                    return;
                }
                try {
                    completable0 = (Completable)this.val$completableFunc1.call(object0);
                }
                catch(Throwable throwable1) {
                    try {
                        this.val$disposer.call(object0);
                    }
                    catch(Throwable throwable2) {
                        Exceptions.throwIfFatal(throwable1);
                        Exceptions.throwIfFatal(throwable2);
                        completable$CompletableSubscriber0.onSubscribe(Subscriptions.unsubscribed());
                        completable$CompletableSubscriber0.onError(new CompositeException(Arrays.asList(new Throwable[]{throwable1, throwable2})));
                        return;
                    }
                    Exceptions.throwIfFatal(throwable1);
                    completable$CompletableSubscriber0.onSubscribe(Subscriptions.unsubscribed());
                    completable$CompletableSubscriber0.onError(throwable1);
                    return;
                }
                if(completable0 == null) {
                    try {
                        this.val$disposer.call(object0);
                    }
                    catch(Throwable throwable3) {
                        Exceptions.throwIfFatal(throwable3);
                        completable$CompletableSubscriber0.onSubscribe(Subscriptions.unsubscribed());
                        completable$CompletableSubscriber0.onError(new CompositeException(Arrays.asList(new Throwable[]{new NullPointerException("The completable supplied is null"), throwable3})));
                        return;
                    }
                    completable$CompletableSubscriber0.onSubscribe(Subscriptions.unsubscribed());
                    completable$CompletableSubscriber0.onError(new NullPointerException("The completable supplied is null"));
                    return;
                }
                completable0.subscribe(new CompletableSubscriber(new AtomicBoolean(), object0, completable$CompletableSubscriber0) {
                    Subscription d;
                    final AtomicBoolean val$once;
                    final Object val$resource;
                    final CompletableSubscriber val$s;

                    void dispose() {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {
                        if((dji.thirdparty.rx.Completable.13.this.val$eager) && (this.val$once.compareAndSet(false, true))) {
                            try {
                                dji.thirdparty.rx.Completable.13.this.val$disposer.call(this.val$resource);
                            }
                            catch(Throwable throwable0) {
                                this.val$s.onError(throwable0);
                                return;
                            }
                        }
                        this.val$s.onCompleted();
                        if(!dji.thirdparty.rx.Completable.13.this.val$eager) {
                            this.dispose();
                        }
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {
                        this.d = subscription0;
                        Subscription subscription1 = Subscriptions.create(new Action0() {
                            @Override  // dji.thirdparty.rx.functions.Action0
                            public void call() {
                            }
                        });
                        this.val$s.onSubscribe(subscription1);
                    }
                });
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    final class dji.thirdparty.rx.Completable.1 implements CompletableOnSubscribe {
        public void call(CompletableSubscriber completable$CompletableSubscriber0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
        }
    }


    final class dji.thirdparty.rx.Completable.2 implements CompletableOnSubscribe {
        public void call(CompletableSubscriber completable$CompletableSubscriber0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
            this.call(((CompletableSubscriber)object0));
        }
    }

}

