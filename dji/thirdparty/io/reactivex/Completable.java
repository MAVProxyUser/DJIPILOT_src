package dji.thirdparty.io.reactivex;

import dji.thirdparty.io.reactivex.annotations.BackpressureKind;
import dji.thirdparty.io.reactivex.annotations.BackpressureSupport;
import dji.thirdparty.io.reactivex.annotations.SchedulerSupport;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.functions.BooleanSupplier;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.internal.functions.Functions;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToObservable;
import dji.thirdparty.io.reactivex.internal.observers.EmptyCompletableObserver;
import dji.thirdparty.io.reactivex.internal.operators.completable.CompletableAmb;
import dji.thirdparty.io.reactivex.internal.operators.completable.CompletableDelay;
import dji.thirdparty.io.reactivex.internal.operators.completable.CompletableError;
import dji.thirdparty.io.reactivex.internal.operators.completable.CompletableErrorSupplier;
import dji.thirdparty.io.reactivex.internal.operators.completable.CompletableFromSingle;
import dji.thirdparty.io.reactivex.internal.operators.completable.CompletableMergeIterable;
import dji.thirdparty.io.reactivex.internal.operators.completable.CompletableSubscribeOn;
import dji.thirdparty.io.reactivex.internal.operators.completable.CompletableToObservable;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeDelayWithCompletable;
import dji.thirdparty.io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import dji.thirdparty.io.reactivex.observers.TestObserver;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;
import dji.thirdparty.org.reactivestreams.Publisher;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public abstract class Completable implements CompletableSource {
    @SchedulerSupport("none")
    public static Completable amb(Iterable iterable0) {
        ObjectHelper.requireNonNull(iterable0, "sources is null");
        return RxJavaPlugins.onAssembly(new CompletableAmb(null, iterable0));
    }

    @SchedulerSupport("none")
    public static Completable ambArray(CompletableSource[] arr_completableSource) {
        ObjectHelper.requireNonNull(arr_completableSource, "sources is null");
        if(arr_completableSource.length == 0) {
            return Completable.complete();
        }
        return arr_completableSource.length == 1 ? Completable.wrap(arr_completableSource[0]) : RxJavaPlugins.onAssembly(new CompletableAmb(arr_completableSource, null));
    }

    @SchedulerSupport("none")
    public final Completable ambWith(CompletableSource completableSource0) {
        ObjectHelper.requireNonNull(completableSource0, "other is null");
        return Completable.ambArray(new CompletableSource[]{this, completableSource0});
    }

    public final Completable andThen(CompletableSource completableSource0) {
    }

    public final Flowable andThen(Publisher publisher0) {
    }

    @SchedulerSupport("none")
    public final Maybe andThen(MaybeSource maybeSource0) {
        ObjectHelper.requireNonNull(maybeSource0, "next is null");
        return RxJavaPlugins.onAssembly(new MaybeDelayWithCompletable(maybeSource0, this));
    }

    public final Observable andThen(ObservableSource observableSource0) {
    }

    @SchedulerSupport("none")
    public final Single andThen(SingleSource singleSource0) {
        ObjectHelper.requireNonNull(singleSource0, "next is null");
        return RxJavaPlugins.onAssembly(new SingleDelayWithCompletable(singleSource0, this));
    }

    public final void blockingAwait() {
    }

    public final boolean blockingAwait(long v, TimeUnit timeUnit0) {
    }

    public final Throwable blockingGet() {
    }

    public final Throwable blockingGet(long v, TimeUnit timeUnit0) {
    }

    public static Completable complete() {
    }

    public final Completable compose(CompletableTransformer completableTransformer0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Completable concat(Publisher publisher0) {
        return Completable.concat(publisher0, 2);
    }

    public static Completable concat(Publisher publisher0, int v) {
    }

    public static Completable concat(Iterable iterable0) {
    }

    public static Completable concatArray(CompletableSource[] arr_completableSource) {
    }

    public final Completable concatWith(CompletableSource completableSource0) {
    }

    public static Completable create(CompletableOnSubscribe completableOnSubscribe0) {
    }

    public static Completable defer(Callable callable0) {
    }

    public final Completable delay(long v, TimeUnit timeUnit0) {
    }

    public final Completable delay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @SchedulerSupport("custom")
    public final Completable delay(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return RxJavaPlugins.onAssembly(new CompletableDelay(this, v, timeUnit0, scheduler0, z));
    }

    public final Completable doAfterTerminate(Action action0) {
    }

    public final Completable doOnComplete(Action action0) {
    }

    public final Completable doOnDispose(Action action0) {
    }

    public final Completable doOnError(Consumer consumer0) {
    }

    public final Completable doOnEvent(Consumer consumer0) {
    }

    private Completable doOnLifecycle(Consumer consumer0, Consumer consumer1, Action action0, Action action1, Action action2, Action action3) {
    }

    public final Completable doOnSubscribe(Consumer consumer0) {
    }

    @SchedulerSupport("none")
    public final Completable doOnTerminate(Action action0) {
        return this.doOnLifecycle(Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, action0, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION);
    }

    @SchedulerSupport("none")
    public static Completable error(Throwable throwable0) {
        ObjectHelper.requireNonNull(throwable0, "error is null");
        return RxJavaPlugins.onAssembly(new CompletableError(throwable0));
    }

    @SchedulerSupport("none")
    public static Completable error(Callable callable0) {
        ObjectHelper.requireNonNull(callable0, "errorSupplier is null");
        return RxJavaPlugins.onAssembly(new CompletableErrorSupplier(callable0));
    }

    public static Completable fromAction(Action action0) {
    }

    public static Completable fromCallable(Callable callable0) {
    }

    public static Completable fromFuture(Future future0) {
    }

    public static Completable fromObservable(ObservableSource observableSource0) {
    }

    public static Completable fromPublisher(Publisher publisher0) {
    }

    public static Completable fromRunnable(Runnable runnable0) {
    }

    @SchedulerSupport("none")
    public static Completable fromSingle(SingleSource singleSource0) {
        ObjectHelper.requireNonNull(singleSource0, "single is null");
        return RxJavaPlugins.onAssembly(new CompletableFromSingle(singleSource0));
    }

    public final Completable lift(CompletableOperator completableOperator0) {
    }

    public static Completable merge(Publisher publisher0) {
    }

    public static Completable merge(Publisher publisher0, int v) {
    }

    @SchedulerSupport("none")
    public static Completable merge(Iterable iterable0) {
        ObjectHelper.requireNonNull(iterable0, "sources is null");
        return RxJavaPlugins.onAssembly(new CompletableMergeIterable(iterable0));
    }

    private static Completable merge0(Publisher publisher0, int v, boolean z) {
    }

    public static Completable mergeArray(CompletableSource[] arr_completableSource) {
    }

    public static Completable mergeArrayDelayError(CompletableSource[] arr_completableSource) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public static Completable mergeDelayError(Publisher publisher0) {
        return Completable.merge0(publisher0, 0x7FFFFFFF, true);
    }

    public static Completable mergeDelayError(Publisher publisher0, int v) {
    }

    public static Completable mergeDelayError(Iterable iterable0) {
    }

    public final Completable mergeWith(CompletableSource completableSource0) {
    }

    public static Completable never() {
    }

    public final Completable observeOn(Scheduler scheduler0) {
    }

    public final Completable onErrorComplete() {
    }

    public final Completable onErrorComplete(Predicate predicate0) {
    }

    public final Completable onErrorResumeNext(Function function0) {
    }

    public final Completable repeat() {
    }

    public final Completable repeat(long v) {
    }

    @SchedulerSupport("none")
    public final Completable repeatUntil(BooleanSupplier booleanSupplier0) {
        return Completable.fromPublisher(this.toFlowable().repeatUntil(booleanSupplier0));
    }

    public final Completable repeatWhen(Function function0) {
    }

    public final Completable retry() {
    }

    public final Completable retry(long v) {
    }

    public final Completable retry(BiPredicate biPredicate0) {
    }

    public final Completable retry(Predicate predicate0) {
    }

    public final Completable retryWhen(Function function0) {
    }

    public final Completable startWith(CompletableSource completableSource0) {
    }

    public final Flowable startWith(Publisher publisher0) {
    }

    public final Observable startWith(Observable observable0) {
    }

    @SchedulerSupport("none")
    public final Disposable subscribe() {
        Disposable disposable0 = new EmptyCompletableObserver();
        this.subscribe(((CompletableObserver)disposable0));
        return disposable0;
    }

    public final Disposable subscribe(Action action0) {
    }

    public final Disposable subscribe(Action action0, Consumer consumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableSource
    public final void subscribe(CompletableObserver completableObserver0) {
    }

    protected abstract void subscribeActual(CompletableObserver arg1);

    @SchedulerSupport("custom")
    public final Completable subscribeOn(Scheduler scheduler0) {
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return RxJavaPlugins.onAssembly(new CompletableSubscribeOn(this, scheduler0));
    }

    public final CompletableObserver subscribeWith(CompletableObserver completableObserver0) {
    }

    public final TestObserver test() {
    }

    public final TestObserver test(boolean z) {
    }

    @SchedulerSupport("io.reactivex:computation")
    public final Completable timeout(long v, TimeUnit timeUnit0) {
        return this.timeout0(v, timeUnit0, Schedulers.computation(), null);
    }

    public final Completable timeout(long v, TimeUnit timeUnit0, CompletableSource completableSource0) {
    }

    @SchedulerSupport("custom")
    public final Completable timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        return this.timeout0(v, timeUnit0, scheduler0, null);
    }

    @SchedulerSupport("custom")
    public final Completable timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0, CompletableSource completableSource0) {
        ObjectHelper.requireNonNull(completableSource0, "other is null");
        return this.timeout0(v, timeUnit0, scheduler0, completableSource0);
    }

    private Completable timeout0(long v, TimeUnit timeUnit0, Scheduler scheduler0, CompletableSource completableSource0) {
    }

    public static Completable timer(long v, TimeUnit timeUnit0) {
    }

    public static Completable timer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Object to(Function function0) {
    }

    public final Flowable toFlowable() {
    }

    public final Maybe toMaybe() {
    }

    private static NullPointerException toNpe(Throwable throwable0) {
    }

    @SchedulerSupport("none")
    public final Observable toObservable() {
        return (this instanceof FuseToObservable) ? ((FuseToObservable)this).fuseToObservable() : RxJavaPlugins.onAssembly(new CompletableToObservable(this));
    }

    public final Single toSingle(Callable callable0) {
    }

    public final Single toSingleDefault(Object object0) {
    }

    public static Completable unsafeCreate(CompletableSource completableSource0) {
    }

    public final Completable unsubscribeOn(Scheduler scheduler0) {
    }

    public static Completable using(Callable callable0, Function function0, Consumer consumer0) {
    }

    public static Completable using(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    public static Completable wrap(CompletableSource completableSource0) {
    }
}

