package dji.thirdparty.io.reactivex;

import dji.thirdparty.io.reactivex.annotations.BackpressureKind;
import dji.thirdparty.io.reactivex.annotations.BackpressureSupport;
import dji.thirdparty.io.reactivex.annotations.SchedulerSupport;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.BiConsumer;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.functions.BooleanSupplier;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function3;
import dji.thirdparty.io.reactivex.functions.Function4;
import dji.thirdparty.io.reactivex.functions.Function5;
import dji.thirdparty.io.reactivex.functions.Function6;
import dji.thirdparty.io.reactivex.functions.Function7;
import dji.thirdparty.io.reactivex.functions.Function8;
import dji.thirdparty.io.reactivex.functions.Function9;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.internal.functions.Functions;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeCache;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeConcatIterable;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeFilter;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeFlatMapNotification;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeFromAction;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeJust;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeNever;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeOnErrorComplete;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeOnErrorNext;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeOnErrorReturn;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybePeek;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeSubscribeOn;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeToSingle;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeUnsafeCreate;
import dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeZipIterable;
import dji.thirdparty.io.reactivex.observers.TestObserver;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;
import dji.thirdparty.org.reactivestreams.Publisher;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public abstract class Maybe implements MaybeSource {
    public static Maybe amb(Iterable iterable0) {
    }

    public static Maybe ambArray(MaybeSource[] arr_maybeSource) {
    }

    @SchedulerSupport("none")
    public final Maybe ambWith(MaybeSource maybeSource0) {
        ObjectHelper.requireNonNull(maybeSource0, "other is null");
        return Maybe.ambArray(new MaybeSource[]{this, maybeSource0});
    }

    public final Object blockingGet() {
    }

    public final Object blockingGet(Object object0) {
    }

    @SchedulerSupport("none")
    public final Maybe cache() {
        return RxJavaPlugins.onAssembly(new MaybeCache(this));
    }

    public final Maybe cast(Class class0) {
    }

    public final Maybe compose(MaybeTransformer maybeTransformer0) {
    }

    public static Flowable concat(MaybeSource maybeSource0, MaybeSource maybeSource1) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable concat(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2) {
        ObjectHelper.requireNonNull(maybeSource0, "source1 is null");
        ObjectHelper.requireNonNull(maybeSource1, "source2 is null");
        ObjectHelper.requireNonNull(maybeSource2, "source3 is null");
        return Maybe.concatArray(new MaybeSource[]{maybeSource0, maybeSource1, maybeSource2});
    }

    public static Flowable concat(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3) {
    }

    public static Flowable concat(Publisher publisher0) {
    }

    public static Flowable concat(Publisher publisher0, int v) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable concat(Iterable iterable0) {
        ObjectHelper.requireNonNull(iterable0, "sources is null");
        return RxJavaPlugins.onAssembly(new MaybeConcatIterable(iterable0));
    }

    public static Flowable concatArray(MaybeSource[] arr_maybeSource) {
    }

    public static Flowable concatArrayDelayError(MaybeSource[] arr_maybeSource) {
    }

    public static Flowable concatArrayEager(MaybeSource[] arr_maybeSource) {
    }

    public static Flowable concatDelayError(Publisher publisher0) {
    }

    public static Flowable concatDelayError(Iterable iterable0) {
    }

    public static Flowable concatEager(Publisher publisher0) {
    }

    public static Flowable concatEager(Iterable iterable0) {
    }

    public final Maybe concatMap(Function function0) {
    }

    public final Flowable concatWith(MaybeSource maybeSource0) {
    }

    public final Single contains(Object object0) {
    }

    public final Single count() {
    }

    public static Maybe create(MaybeOnSubscribe maybeOnSubscribe0) {
    }

    public final Maybe defaultIfEmpty(Object object0) {
    }

    public static Maybe defer(Callable callable0) {
    }

    public final Maybe delay(long v, TimeUnit timeUnit0) {
    }

    public final Maybe delay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Maybe delay(Publisher publisher0) {
    }

    public final Maybe delaySubscription(long v, TimeUnit timeUnit0) {
    }

    public final Maybe delaySubscription(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Maybe delaySubscription(Publisher publisher0) {
    }

    @SchedulerSupport("none")
    public final Maybe doAfterTerminate(Action action0) {
        Action action1 = (Action)ObjectHelper.requireNonNull(action0, "onAfterTerminate is null");
        return RxJavaPlugins.onAssembly(new MaybePeek(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, action1, Functions.EMPTY_ACTION));
    }

    public final Maybe doOnComplete(Action action0) {
    }

    @SchedulerSupport("none")
    public final Maybe doOnDispose(Action action0) {
        Action action1 = (Action)ObjectHelper.requireNonNull(action0, "onDispose is null");
        return RxJavaPlugins.onAssembly(new MaybePeek(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, action1));
    }

    public final Maybe doOnError(Consumer consumer0) {
    }

    public final Maybe doOnEvent(BiConsumer biConsumer0) {
    }

    @SchedulerSupport("none")
    public final Maybe doOnSubscribe(Consumer consumer0) {
        return RxJavaPlugins.onAssembly(new MaybePeek(this, ((Consumer)ObjectHelper.requireNonNull(consumer0, "onSubscribe is null")), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION));
    }

    public final Maybe doOnSuccess(Consumer consumer0) {
    }

    public static Maybe empty() {
    }

    public static Maybe error(Throwable throwable0) {
    }

    public static Maybe error(Callable callable0) {
    }

    @SchedulerSupport("none")
    public final Maybe filter(Predicate predicate0) {
        ObjectHelper.requireNonNull(predicate0, "predicate is null");
        return RxJavaPlugins.onAssembly(new MaybeFilter(this, predicate0));
    }

    public final Maybe flatMap(Function function0) {
    }

    public final Maybe flatMap(Function function0, BiFunction biFunction0) {
    }

    @SchedulerSupport("none")
    public final Maybe flatMap(Function function0, Function function1, Callable callable0) {
        ObjectHelper.requireNonNull(function0, "onSuccessMapper is null");
        ObjectHelper.requireNonNull(function1, "onErrorMapper is null");
        ObjectHelper.requireNonNull(callable0, "onCompleteSupplier is null");
        return RxJavaPlugins.onAssembly(new MaybeFlatMapNotification(this, function0, function1, callable0));
    }

    public final Completable flatMapCompletable(Function function0) {
    }

    public final Observable flatMapObservable(Function function0) {
    }

    public final Flowable flatMapPublisher(Function function0) {
    }

    public final Single flatMapSingle(Function function0) {
    }

    public final Flowable flattenAsFlowable(Function function0) {
    }

    public final Observable flattenAsObservable(Function function0) {
    }

    @SchedulerSupport("none")
    public static Maybe fromAction(Action action0) {
        ObjectHelper.requireNonNull(action0, "run is null");
        return RxJavaPlugins.onAssembly(new MaybeFromAction(action0));
    }

    public static Maybe fromCallable(Callable callable0) {
    }

    public static Maybe fromCompletable(CompletableSource completableSource0) {
    }

    public static Maybe fromFuture(Future future0) {
    }

    public static Maybe fromFuture(Future future0, long v, TimeUnit timeUnit0) {
    }

    public static Maybe fromRunnable(Runnable runnable0) {
    }

    public static Maybe fromSingle(SingleSource singleSource0) {
    }

    public final Maybe hide() {
    }

    public final Completable ignoreElement() {
    }

    public final Single isEmpty() {
    }

    @SchedulerSupport("none")
    public static Maybe just(Object object0) {
        ObjectHelper.requireNonNull(object0, "item is null");
        return RxJavaPlugins.onAssembly(new MaybeJust(object0));
    }

    public final Maybe lift(MaybeOperator maybeOperator0) {
    }

    public final Maybe map(Function function0) {
    }

    public static Flowable merge(MaybeSource maybeSource0, MaybeSource maybeSource1) {
    }

    public static Flowable merge(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2) {
    }

    public static Flowable merge(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable merge(Publisher publisher0) {
        return Maybe.merge(publisher0, 0x7FFFFFFF);
    }

    public static Flowable merge(Publisher publisher0, int v) {
    }

    public static Flowable merge(Iterable iterable0) {
    }

    public static Maybe merge(MaybeSource maybeSource0) {
    }

    public static Flowable mergeArray(MaybeSource[] arr_maybeSource) {
    }

    public static Flowable mergeArrayDelayError(MaybeSource[] arr_maybeSource) {
    }

    public static Flowable mergeDelayError(MaybeSource maybeSource0, MaybeSource maybeSource1) {
    }

    public static Flowable mergeDelayError(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2) {
    }

    public static Flowable mergeDelayError(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3) {
    }

    public static Flowable mergeDelayError(Publisher publisher0) {
    }

    public static Flowable mergeDelayError(Iterable iterable0) {
    }

    public final Flowable mergeWith(MaybeSource maybeSource0) {
    }

    @SchedulerSupport("none")
    public static Maybe never() {
        return RxJavaPlugins.onAssembly(MaybeNever.INSTANCE);
    }

    public final Maybe observeOn(Scheduler scheduler0) {
    }

    public final Maybe ofType(Class class0) {
    }

    public final Maybe onErrorComplete() {
    }

    @SchedulerSupport("none")
    public final Maybe onErrorComplete(Predicate predicate0) {
        ObjectHelper.requireNonNull(predicate0, "predicate is null");
        return RxJavaPlugins.onAssembly(new MaybeOnErrorComplete(this, predicate0));
    }

    public final Maybe onErrorResumeNext(MaybeSource maybeSource0) {
    }

    @SchedulerSupport("none")
    public final Maybe onErrorResumeNext(Function function0) {
        ObjectHelper.requireNonNull(function0, "resumeFunction is null");
        return RxJavaPlugins.onAssembly(new MaybeOnErrorNext(this, function0, true));
    }

    @SchedulerSupport("none")
    public final Maybe onErrorReturn(Function function0) {
        ObjectHelper.requireNonNull(function0, "valueSupplier is null");
        return RxJavaPlugins.onAssembly(new MaybeOnErrorReturn(this, function0));
    }

    @SchedulerSupport("none")
    public final Maybe onErrorReturnItem(Object object0) {
        ObjectHelper.requireNonNull(object0, "item is null");
        return this.onErrorReturn(Functions.justFunction(object0));
    }

    public final Maybe onExceptionResumeNext(MaybeSource maybeSource0) {
    }

    public final Maybe onTerminateDetach() {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable repeat() {
        return this.repeat(0x7FFFFFFFFFFFFFFFL);
    }

    public final Flowable repeat(long v) {
    }

    public final Flowable repeatUntil(BooleanSupplier booleanSupplier0) {
    }

    public final Flowable repeatWhen(Function function0) {
    }

    public final Maybe retry() {
    }

    public final Maybe retry(long v) {
    }

    public final Maybe retry(long v, Predicate predicate0) {
    }

    public final Maybe retry(BiPredicate biPredicate0) {
    }

    public final Maybe retry(Predicate predicate0) {
    }

    public final Maybe retryUntil(BooleanSupplier booleanSupplier0) {
    }

    public final Maybe retryWhen(Function function0) {
    }

    @SchedulerSupport("none")
    public static Single sequenceEqual(MaybeSource maybeSource0, MaybeSource maybeSource1) {
        return Maybe.sequenceEqual(maybeSource0, maybeSource1, ObjectHelper.equalsPredicate());
    }

    public static Single sequenceEqual(MaybeSource maybeSource0, MaybeSource maybeSource1, BiPredicate biPredicate0) {
    }

    public final Disposable subscribe() {
    }

    @SchedulerSupport("none")
    public final Disposable subscribe(Consumer consumer0) {
        return this.subscribe(consumer0, Functions.ERROR_CONSUMER, Functions.EMPTY_ACTION);
    }

    public final Disposable subscribe(Consumer consumer0, Consumer consumer1) {
    }

    public final Disposable subscribe(Consumer consumer0, Consumer consumer1, Action action0) {
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeSource
    @SchedulerSupport("none")
    public final void subscribe(MaybeObserver maybeObserver0) {
        ObjectHelper.requireNonNull(maybeObserver0, "observer is null");
        MaybeObserver maybeObserver1 = RxJavaPlugins.onSubscribe(this, maybeObserver0);
        ObjectHelper.requireNonNull(maybeObserver1, "observer returned by the RxJavaPlugins hook is null");
        try {
            this.subscribeActual(maybeObserver1);
            return;
        }
        catch(NullPointerException nullPointerException0) {
            throw nullPointerException0;
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            NullPointerException nullPointerException1 = new NullPointerException("subscribeActual failed");
            nullPointerException1.initCause(throwable0);
            throw nullPointerException1;
        }
    }

    protected abstract void subscribeActual(MaybeObserver arg1);

    @SchedulerSupport("custom")
    public final Maybe subscribeOn(Scheduler scheduler0) {
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return RxJavaPlugins.onAssembly(new MaybeSubscribeOn(this, scheduler0));
    }

    public final MaybeObserver subscribeWith(MaybeObserver maybeObserver0) {
    }

    public final Maybe switchIfEmpty(MaybeSource maybeSource0) {
    }

    public final Maybe takeUntil(MaybeSource maybeSource0) {
    }

    public final Maybe takeUntil(Publisher publisher0) {
    }

    public final TestObserver test() {
    }

    public final TestObserver test(boolean z) {
    }

    public final Maybe timeout(long v, TimeUnit timeUnit0) {
    }

    @SchedulerSupport("io.reactivex:computation")
    public final Maybe timeout(long v, TimeUnit timeUnit0, MaybeSource maybeSource0) {
        ObjectHelper.requireNonNull(maybeSource0, "other is null");
        return this.timeout(v, timeUnit0, Schedulers.computation(), maybeSource0);
    }

    public final Maybe timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Maybe timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0, MaybeSource maybeSource0) {
    }

    public final Maybe timeout(MaybeSource maybeSource0) {
    }

    public final Maybe timeout(MaybeSource maybeSource0, MaybeSource maybeSource1) {
    }

    public final Maybe timeout(Publisher publisher0) {
    }

    public final Maybe timeout(Publisher publisher0, MaybeSource maybeSource0) {
    }

    public static Maybe timer(long v, TimeUnit timeUnit0) {
    }

    public static Maybe timer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Object to(Function function0) {
    }

    public final Flowable toFlowable() {
    }

    public final Observable toObservable() {
    }

    @SchedulerSupport("none")
    public final Single toSingle() {
        return RxJavaPlugins.onAssembly(new MaybeToSingle(this, null));
    }

    public final Single toSingle(Object object0) {
    }

    @SchedulerSupport("none")
    public static Maybe unsafeCreate(MaybeSource maybeSource0) {
        if(!(maybeSource0 instanceof Maybe)) {
            ObjectHelper.requireNonNull(maybeSource0, "onSubscribe is null");
            return RxJavaPlugins.onAssembly(new MaybeUnsafeCreate(maybeSource0));
        }
        throw new IllegalArgumentException("unsafeCreate(Maybe) should be upgraded");
    }

    public final Maybe unsubscribeOn(Scheduler scheduler0) {
    }

    public static Maybe using(Callable callable0, Function function0, Consumer consumer0) {
    }

    public static Maybe using(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    public static Maybe wrap(MaybeSource maybeSource0) {
    }

    @SchedulerSupport("none")
    public static Maybe zip(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, MaybeSource maybeSource4, MaybeSource maybeSource5, MaybeSource maybeSource6, MaybeSource maybeSource7, MaybeSource maybeSource8, Function9 function90) {
        ObjectHelper.requireNonNull(maybeSource0, "source1 is null");
        ObjectHelper.requireNonNull(maybeSource1, "source2 is null");
        ObjectHelper.requireNonNull(maybeSource2, "source3 is null");
        ObjectHelper.requireNonNull(maybeSource3, "source4 is null");
        ObjectHelper.requireNonNull(maybeSource4, "source5 is null");
        ObjectHelper.requireNonNull(maybeSource5, "source6 is null");
        ObjectHelper.requireNonNull(maybeSource6, "source7 is null");
        ObjectHelper.requireNonNull(maybeSource7, "source8 is null");
        ObjectHelper.requireNonNull(maybeSource8, "source9 is null");
        return Maybe.zipArray(Functions.toFunction(function90), new MaybeSource[]{maybeSource0, maybeSource1, maybeSource2, maybeSource3, maybeSource4, maybeSource5, maybeSource6, maybeSource7, maybeSource8});
    }

    public static Maybe zip(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, MaybeSource maybeSource4, MaybeSource maybeSource5, MaybeSource maybeSource6, MaybeSource maybeSource7, Function8 function80) {
    }

    public static Maybe zip(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, MaybeSource maybeSource4, MaybeSource maybeSource5, MaybeSource maybeSource6, Function7 function70) {
    }

    public static Maybe zip(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, MaybeSource maybeSource4, MaybeSource maybeSource5, Function6 function60) {
    }

    public static Maybe zip(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, MaybeSource maybeSource4, Function5 function50) {
    }

    @SchedulerSupport("none")
    public static Maybe zip(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, Function4 function40) {
        ObjectHelper.requireNonNull(maybeSource0, "source1 is null");
        ObjectHelper.requireNonNull(maybeSource1, "source2 is null");
        ObjectHelper.requireNonNull(maybeSource2, "source3 is null");
        ObjectHelper.requireNonNull(maybeSource3, "source4 is null");
        return Maybe.zipArray(Functions.toFunction(function40), new MaybeSource[]{maybeSource0, maybeSource1, maybeSource2, maybeSource3});
    }

    public static Maybe zip(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, Function3 function30) {
    }

    public static Maybe zip(MaybeSource maybeSource0, MaybeSource maybeSource1, BiFunction biFunction0) {
    }

    @SchedulerSupport("none")
    public static Maybe zip(Iterable iterable0, Function function0) {
        ObjectHelper.requireNonNull(function0, "zipper is null");
        ObjectHelper.requireNonNull(iterable0, "sources is null");
        return RxJavaPlugins.onAssembly(new MaybeZipIterable(iterable0, function0));
    }

    public static Maybe zipArray(Function function0, MaybeSource[] arr_maybeSource) {
    }

    @SchedulerSupport("none")
    public final Maybe zipWith(MaybeSource maybeSource0, BiFunction biFunction0) {
        ObjectHelper.requireNonNull(maybeSource0, "other is null");
        return Maybe.zip(this, maybeSource0, biFunction0);
    }
}

