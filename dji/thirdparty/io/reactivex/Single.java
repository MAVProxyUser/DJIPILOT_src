package dji.thirdparty.io.reactivex;

import dji.thirdparty.io.reactivex.annotations.BackpressureKind;
import dji.thirdparty.io.reactivex.annotations.BackpressureSupport;
import dji.thirdparty.io.reactivex.annotations.SchedulerSupport;
import dji.thirdparty.io.reactivex.disposables.Disposable;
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
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToFlowable;
import dji.thirdparty.io.reactivex.internal.operators.completable.CompletableToFlowable;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableSingleSingle;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableConcatMap;
import dji.thirdparty.io.reactivex.internal.operators.single.SingleAmb;
import dji.thirdparty.io.reactivex.internal.operators.single.SingleDelay;
import dji.thirdparty.io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import dji.thirdparty.io.reactivex.internal.operators.single.SingleDelayWithObservable;
import dji.thirdparty.io.reactivex.internal.operators.single.SingleDoOnEvent;
import dji.thirdparty.io.reactivex.internal.operators.single.SingleFlatMapMaybe;
import dji.thirdparty.io.reactivex.internal.operators.single.SingleInternalHelper;
import dji.thirdparty.io.reactivex.internal.operators.single.SingleResumeNext;
import dji.thirdparty.io.reactivex.internal.operators.single.SingleSubscribeOn;
import dji.thirdparty.io.reactivex.internal.operators.single.SingleToFlowable;
import dji.thirdparty.io.reactivex.internal.util.ErrorMode;
import dji.thirdparty.io.reactivex.observers.TestObserver;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public abstract class Single implements SingleSource {
    @SchedulerSupport("none")
    public static Single amb(Iterable iterable0) {
        ObjectHelper.requireNonNull(iterable0, "sources is null");
        return RxJavaPlugins.onAssembly(new SingleAmb(null, iterable0));
    }

    public static Single ambArray(SingleSource[] arr_singleSource) {
    }

    public final Single ambWith(SingleSource singleSource0) {
    }

    public final Object blockingGet() {
    }

    public final Single cache() {
    }

    public final Single cast(Class class0) {
    }

    public final Single compose(SingleTransformer singleTransformer0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable concat(SingleSource singleSource0, SingleSource singleSource1) {
        ObjectHelper.requireNonNull(singleSource0, "source1 is null");
        ObjectHelper.requireNonNull(singleSource1, "source2 is null");
        return Single.concat(Flowable.fromArray(new SingleSource[]{singleSource0, singleSource1}));
    }

    public static Flowable concat(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2) {
    }

    public static Flowable concat(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3) {
    }

    public static Flowable concat(Publisher publisher0) {
    }

    public static Flowable concat(Publisher publisher0, int v) {
    }

    public static Flowable concat(Iterable iterable0) {
    }

    @SchedulerSupport("none")
    public static Observable concat(ObservableSource observableSource0) {
        return RxJavaPlugins.onAssembly(new ObservableConcatMap(observableSource0, SingleInternalHelper.toObservable(), 2, ErrorMode.IMMEDIATE));
    }

    public static Flowable concatArray(SingleSource[] arr_singleSource) {
    }

    public final Flowable concatWith(SingleSource singleSource0) {
    }

    public final Single contains(Object object0) {
    }

    public final Single contains(Object object0, BiPredicate biPredicate0) {
    }

    public static Single create(SingleOnSubscribe singleOnSubscribe0) {
    }

    public static Single defer(Callable callable0) {
    }

    public final Single delay(long v, TimeUnit timeUnit0) {
    }

    @SchedulerSupport("custom")
    public final Single delay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleDelay(this, v, timeUnit0, scheduler0));
    }

    public final Single delaySubscription(long v, TimeUnit timeUnit0) {
    }

    public final Single delaySubscription(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @SchedulerSupport("none")
    public final Single delaySubscription(CompletableSource completableSource0) {
        return RxJavaPlugins.onAssembly(new SingleDelayWithCompletable(this, completableSource0));
    }

    @SchedulerSupport("none")
    public final Single delaySubscription(ObservableSource observableSource0) {
        return RxJavaPlugins.onAssembly(new SingleDelayWithObservable(this, observableSource0));
    }

    public final Single delaySubscription(SingleSource singleSource0) {
    }

    public final Single delaySubscription(Publisher publisher0) {
    }

    public final Single doOnDispose(Action action0) {
    }

    public final Single doOnError(Consumer consumer0) {
    }

    @SchedulerSupport("none")
    public final Single doOnEvent(BiConsumer biConsumer0) {
        ObjectHelper.requireNonNull(biConsumer0, "onEvent is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnEvent(this, biConsumer0));
    }

    public final Single doOnSubscribe(Consumer consumer0) {
    }

    public final Single doOnSuccess(Consumer consumer0) {
    }

    public static Single equals(SingleSource singleSource0, SingleSource singleSource1) {
    }

    @SchedulerSupport("none")
    public static Single error(Throwable throwable0) {
        ObjectHelper.requireNonNull(throwable0, "error is null");
        return Single.error(Functions.justCallable(throwable0));
    }

    public static Single error(Callable callable0) {
    }

    public final Maybe filter(Predicate predicate0) {
    }

    public final Single flatMap(Function function0) {
    }

    public final Completable flatMapCompletable(Function function0) {
    }

    @SchedulerSupport("none")
    public final Maybe flatMapMaybe(Function function0) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        return RxJavaPlugins.onAssembly(new SingleFlatMapMaybe(this, function0));
    }

    @SchedulerSupport("none")
    public final Observable flatMapObservable(Function function0) {
        return this.toObservable().flatMap(function0);
    }

    public final Flowable flatMapPublisher(Function function0) {
    }

    public final Flowable flattenAsFlowable(Function function0) {
    }

    public final Observable flattenAsObservable(Function function0) {
    }

    public static Single fromCallable(Callable callable0) {
    }

    public static Single fromFuture(Future future0) {
    }

    public static Single fromFuture(Future future0, long v, TimeUnit timeUnit0) {
    }

    public static Single fromFuture(Future future0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Single fromFuture(Future future0, Scheduler scheduler0) {
    }

    public static Single fromObservable(ObservableSource observableSource0) {
    }

    public static Single fromPublisher(Publisher publisher0) {
    }

    public final Single hide() {
    }

    public static Single just(Object object0) {
    }

    public final Single lift(SingleOperator singleOperator0) {
    }

    public final Single map(Function function0) {
    }

    public static Flowable merge(SingleSource singleSource0, SingleSource singleSource1) {
    }

    public static Flowable merge(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable merge(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3) {
        ObjectHelper.requireNonNull(singleSource0, "source1 is null");
        ObjectHelper.requireNonNull(singleSource1, "source2 is null");
        ObjectHelper.requireNonNull(singleSource2, "source3 is null");
        ObjectHelper.requireNonNull(singleSource3, "source4 is null");
        return Single.merge(Flowable.fromArray(new SingleSource[]{singleSource0, singleSource1, singleSource2, singleSource3}));
    }

    public static Flowable merge(Publisher publisher0) {
    }

    public static Flowable merge(Iterable iterable0) {
    }

    public static Single merge(SingleSource singleSource0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable mergeWith(SingleSource singleSource0) {
        return Single.merge(this, singleSource0);
    }

    public static Single never() {
    }

    public final Single observeOn(Scheduler scheduler0) {
    }

    public final Single onErrorResumeNext(Single single0) {
    }

    @SchedulerSupport("none")
    public final Single onErrorResumeNext(Function function0) {
        ObjectHelper.requireNonNull(function0, "resumeFunctionInCaseOfError is null");
        return RxJavaPlugins.onAssembly(new SingleResumeNext(this, function0));
    }

    public final Single onErrorReturn(Function function0) {
    }

    public final Single onErrorReturnItem(Object object0) {
    }

    public final Flowable repeat() {
    }

    public final Flowable repeat(long v) {
    }

    public final Flowable repeatUntil(BooleanSupplier booleanSupplier0) {
    }

    public final Flowable repeatWhen(Function function0) {
    }

    public final Single retry() {
    }

    public final Single retry(long v) {
    }

    @SchedulerSupport("none")
    public final Single retry(BiPredicate biPredicate0) {
        return Single.toSingle(this.toFlowable().retry(biPredicate0));
    }

    @SchedulerSupport("none")
    public final Single retry(Predicate predicate0) {
        return Single.toSingle(this.toFlowable().retry(predicate0));
    }

    public final Single retryWhen(Function function0) {
    }

    public final Disposable subscribe() {
    }

    public final Disposable subscribe(BiConsumer biConsumer0) {
    }

    public final Disposable subscribe(Consumer consumer0) {
    }

    public final Disposable subscribe(Consumer consumer0, Consumer consumer1) {
    }

    @Override  // dji.thirdparty.io.reactivex.SingleSource
    public final void subscribe(SingleObserver singleObserver0) {
    }

    protected abstract void subscribeActual(SingleObserver arg1);

    @SchedulerSupport("custom")
    public final Single subscribeOn(Scheduler scheduler0) {
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleSubscribeOn(this, scheduler0));
    }

    public final SingleObserver subscribeWith(SingleObserver singleObserver0) {
    }

    @SchedulerSupport("none")
    public final Single takeUntil(CompletableSource completableSource0) {
        return this.takeUntil(new CompletableToFlowable(completableSource0));
    }

    public final Single takeUntil(SingleSource singleSource0) {
    }

    public final Single takeUntil(Publisher publisher0) {
    }

    public final TestObserver test() {
    }

    public final TestObserver test(boolean z) {
    }

    public final Single timeout(long v, TimeUnit timeUnit0) {
    }

    public final Single timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Single timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0, SingleSource singleSource0) {
    }

    public final Single timeout(long v, TimeUnit timeUnit0, SingleSource singleSource0) {
    }

    private Single timeout0(long v, TimeUnit timeUnit0, Scheduler scheduler0, SingleSource singleSource0) {
    }

    public static Single timer(long v, TimeUnit timeUnit0) {
    }

    public static Single timer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Object to(Function function0) {
    }

    public final Completable toCompletable() {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable toFlowable() {
        return (this instanceof FuseToFlowable) ? ((FuseToFlowable)this).fuseToFlowable() : RxJavaPlugins.onAssembly(new SingleToFlowable(this));
    }

    public final Future toFuture() {
    }

    public final Maybe toMaybe() {
    }

    public final Observable toObservable() {
    }

    private static Single toSingle(Flowable flowable0) {
        return RxJavaPlugins.onAssembly(new FlowableSingleSingle(flowable0, null));
    }

    public static Single unsafeCreate(SingleSource singleSource0) {
    }

    public static Single using(Callable callable0, Function function0, Consumer consumer0) {
    }

    public static Single using(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    public static Single wrap(SingleSource singleSource0) {
    }

    public static Single zip(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, SingleSource singleSource4, SingleSource singleSource5, SingleSource singleSource6, SingleSource singleSource7, SingleSource singleSource8, Function9 function90) {
    }

    public static Single zip(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, SingleSource singleSource4, SingleSource singleSource5, SingleSource singleSource6, SingleSource singleSource7, Function8 function80) {
    }

    public static Single zip(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, SingleSource singleSource4, SingleSource singleSource5, SingleSource singleSource6, Function7 function70) {
    }

    public static Single zip(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, SingleSource singleSource4, SingleSource singleSource5, Function6 function60) {
    }

    public static Single zip(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, SingleSource singleSource4, Function5 function50) {
    }

    @SchedulerSupport("none")
    public static Single zip(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, Function4 function40) {
        ObjectHelper.requireNonNull(singleSource0, "source1 is null");
        ObjectHelper.requireNonNull(singleSource1, "source2 is null");
        ObjectHelper.requireNonNull(singleSource2, "source3 is null");
        ObjectHelper.requireNonNull(singleSource3, "source4 is null");
        return Single.zipArray(Functions.toFunction(function40), new SingleSource[]{singleSource0, singleSource1, singleSource2, singleSource3});
    }

    public static Single zip(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, Function3 function30) {
    }

    @SchedulerSupport("none")
    public static Single zip(SingleSource singleSource0, SingleSource singleSource1, BiFunction biFunction0) {
        ObjectHelper.requireNonNull(singleSource0, "source1 is null");
        ObjectHelper.requireNonNull(singleSource1, "source2 is null");
        return Single.zipArray(Functions.toFunction(biFunction0), new SingleSource[]{singleSource0, singleSource1});
    }

    public static Single zip(Iterable iterable0, Function function0) {
    }

    @SchedulerSupport("none")
    public static Single zipArray(Function function0, SingleSource[] arr_singleSource) {
        ObjectHelper.requireNonNull(arr_singleSource, "sources is null");
        Publisher[] arr_publisher = new Publisher[arr_singleSource.length];
        int v1 = 0;
        for(int v = 0; v < arr_singleSource.length; ++v) {
            SingleSource singleSource0 = arr_singleSource[v];
            ObjectHelper.requireNonNull(singleSource0, "The " + v1 + "th source is null");
            arr_publisher[v1] = RxJavaPlugins.onAssembly(new SingleToFlowable(singleSource0));
            ++v1;
        }
        return Single.toSingle(Flowable.zipArray(function0, false, 1, arr_publisher));
    }

    public final Single zipWith(SingleSource singleSource0, BiFunction biFunction0) {
    }
}

