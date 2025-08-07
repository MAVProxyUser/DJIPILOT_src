package io.reactivex;

import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function3;
import io.reactivex.functions.Function4;
import io.reactivex.functions.Function5;
import io.reactivex.functions.Function6;
import io.reactivex.functions.Function7;
import io.reactivex.functions.Function8;
import io.reactivex.functions.Function9;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.observers.BiConsumerSingleObserver;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.internal.operators.single.SingleDelayWithObservable;
import io.reactivex.internal.operators.single.SingleDelayWithPublisher;
import io.reactivex.internal.operators.single.SingleDoAfterTerminate;
import io.reactivex.internal.operators.single.SingleDoOnError;
import io.reactivex.internal.operators.single.SingleDoOnSubscribe;
import io.reactivex.internal.operators.single.SingleNever;
import io.reactivex.internal.operators.single.SingleOnErrorReturn;
import io.reactivex.internal.operators.single.SingleTimeout;
import io.reactivex.internal.operators.single.SingleToFlowable;
import io.reactivex.internal.operators.single.SingleUnsubscribeOn;
import io.reactivex.internal.operators.single.SingleZipArray;
import io.reactivex.observers.TestObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;

public abstract class Single implements SingleSource {
    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single Illlllllllllllllllllll(Class class0) {
        ObjectHelper.requireNonNull(class0, "clazz is null");
        return this.Kkkkkkk(Functions.Illllllllllllllllllll(class0));
    }

    public final Single Kkkk(Function function0) {
    }

    public final Single Kkkkk(Function function0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single Kkkkkk(Function function0) {
        ObjectHelper.requireNonNull(function0, "resumeFunction is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleOnErrorReturn(this, function0, null));
    }

    public final Single Kkkkkkk(Function function0) {
    }

    public final Maybe Kkkkkkkk(Function function0) {
    }

    public final Single Kkkkkkkkk(Function function0) {
    }

    public final Maybe Kkkkkkkkkk(Function function0) {
    }

    public final Flowable Kkkkkkkkkkkkkkkkkk(Function function0) {
    }

    public final Observable Kkkkkkkkkkkkkkkkkkk(Function function0) {
    }

    public final Observable Kkkkkkkkkkkkkkkkkkkk(Function function0) {
    }

    public final Flowable Kkkkkkkkkkkkkkkkkkkkk(Function function0) {
    }

    public final Single Kkkkkkkkkkkkkkkkkkkkkkkkk(long v, TimeUnit timeUnit0) {
    }

    public final Single Kkkkkkkkkkkkkkkkkkkkkkkkk(Publisher publisher0) {
    }

    public final Single Kkkkkkkkkkkkkkkkkkkkkkkkkk(long v, TimeUnit timeUnit0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single Kkkkkkkkkkkkkkkkkkkkkkkkkk(Publisher publisher0) {
        ObjectHelper.requireNonNull(publisher0, "other is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleDelayWithPublisher(this, publisher0));
    }

    public static Single Www(Publisher publisher0) {
    }

    public final Single Www(long v, TimeUnit timeUnit0) {
    }

    public static Single Wwww(long v, TimeUnit timeUnit0) {
    }

    public final Single Wwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Single Wwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Single Wwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Single Wwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public final Flowable Wwwwwwwww(Function function0) {
        return this.ehz().Wwwwwwwww(function0);
    }

    public static Single Wwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public final Single Wwwwwwwwwwwwwww(Action action0) {
    }

    public static Single Wwwwwwwwwwwwwwww(Callable callable0) {
    }

    public final Single Wwwwwwwwwwwwwwww(Action action0) {
    }

    public static Single Wwwwwwwwwwwwwwwww(Callable callable0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single Wwwwwwwwwwwwwwwww(Action action0) {
        ObjectHelper.requireNonNull(action0, "onAfterTerminate is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleDoAfterTerminate(this, action0));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single Wwwwwwwwwwwwwwwww(Consumer consumer0) {
        ObjectHelper.requireNonNull(consumer0, "onError is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleDoOnError(this, consumer0));
    }

    public static Flowable Wwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public static Single Wwwwwwwwwwwwwwwwww(Callable callable0) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final Single Wwwwwwwwwwwwwwwwww(Scheduler scheduler0) {
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleUnsubscribeOn(this, scheduler0));
    }

    public final Single Wwwwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwww(Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single Wwwwwwwwwwwwwwwwwww(Consumer consumer0) {
        ObjectHelper.requireNonNull(consumer0, "onSubscribe is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleDoOnSubscribe(this, consumer0));
    }

    public final Single Wwwwwwwwwwwwwwwwwwww(Scheduler scheduler0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwww(Predicate predicate0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwww(Predicate predicate0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(publisher0, 2);
    }

    private static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function function0) {
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, boolean z) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(v, timeUnit0, Schedulers.ekK(), z);
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiPredicate biPredicate0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, int v) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, Function function0, Consumer consumer0) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Future future0) {
    }

    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Predicate predicate0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0) {
        ObjectHelper.requireNonNull(observableSource0, "other is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleDelayWithObservable(this, observableSource0));
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource[] arr_singleSource) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Future future0, long v, TimeUnit timeUnit0) {
    }

    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
    }

    public final SingleObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiConsumer biConsumer0) {
        ObjectHelper.requireNonNull(biConsumer0, "onCallback is null");
        Disposable disposable0 = new BiConsumerSingleObserver(biConsumer0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((SingleObserver)disposable0));
        return disposable0;
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource[] arr_singleSource) {
    }

    private Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0, SingleSource singleSource0) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleTimeout(this, v, timeUnit0, scheduler0, singleSource0));
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Future future0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Future future0, Scheduler scheduler0) {
    }

    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BooleanSupplier booleanSupplier0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Single single0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiConsumer biConsumer0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver arg1);

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleOnSubscribe singleOnSubscribe0) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, SingleSource singleSource4, SingleSource singleSource5, SingleSource singleSource6, SingleSource singleSource7, SingleSource singleSource8, Function9 function90) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, SingleSource singleSource4, SingleSource singleSource5, SingleSource singleSource6, SingleSource singleSource7, Function8 function80) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, SingleSource singleSource4, SingleSource singleSource5, SingleSource singleSource6, Function7 function70) {
        ObjectHelper.requireNonNull(singleSource0, "source1 is null");
        ObjectHelper.requireNonNull(singleSource1, "source2 is null");
        ObjectHelper.requireNonNull(singleSource2, "source3 is null");
        ObjectHelper.requireNonNull(singleSource3, "source4 is null");
        ObjectHelper.requireNonNull(singleSource4, "source5 is null");
        ObjectHelper.requireNonNull(singleSource5, "source6 is null");
        ObjectHelper.requireNonNull(singleSource6, "source7 is null");
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function70), new SingleSource[]{singleSource0, singleSource1, singleSource2, singleSource3, singleSource4, singleSource5, singleSource6});
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, SingleSource singleSource4, SingleSource singleSource5, Function6 function60) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, SingleSource singleSource4, Function5 function50) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, SingleSource singleSource3, Function4 function40) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, SingleSource singleSource2, Function3 function30) {
        ObjectHelper.requireNonNull(singleSource0, "source1 is null");
        ObjectHelper.requireNonNull(singleSource1, "source2 is null");
        ObjectHelper.requireNonNull(singleSource2, "source3 is null");
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function30), new SingleSource[]{singleSource0, singleSource1, singleSource2});
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, SingleSource singleSource1, BiFunction biFunction0) {
        ObjectHelper.requireNonNull(singleSource0, "source1 is null");
        ObjectHelper.requireNonNull(singleSource1, "source2 is null");
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(biFunction0), new SingleSource[]{singleSource0, singleSource1});
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, SingleSource[] arr_singleSource) {
        ObjectHelper.requireNonNull(function0, "zipper is null");
        ObjectHelper.requireNonNull(arr_singleSource, "sources is null");
        return arr_singleSource.length == 0 ? Single.an(new NoSuchElementException()) : RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleZipArray(arr_singleSource, function0));
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource[] arr_singleSource) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0, SingleSource singleSource0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, SingleSource singleSource0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleOperator singleOperator0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0, BiFunction biFunction0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleTransformer singleTransformer0) {
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, BiPredicate biPredicate0) {
    }

    public final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleConverter singleConverter0) {
    }

    @Override  // io.reactivex.SingleSource
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }

    public final Flowable aH(long v) {
    }

    public final Single aO(long v) {
    }

    public static Single an(Throwable throwable0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Object blockingGet() {
        BlockingMultiObserver blockingMultiObserver0 = new BlockingMultiObserver();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(blockingMultiObserver0);
        return blockingMultiObserver0.blockingGet();
    }

    public static Observable concat(ObservableSource observableSource0) {
    }

    public final Single contains(Object object0) {
    }

    public final Maybe ehA() {
    }

    public final Observable ehB() {
    }

    public final Flowable ehQ() {
    }

    public final Single eht() {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public final Flowable ehz() {
        return (this instanceof FuseToFlowable) ? ((FuseToFlowable)this).eiH() : RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwww(new SingleToFlowable(this));
    }

    public final Completable eie() {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Single eim() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleNever.nnt);
    }

    public final Single ein() {
    }

    public final Single eio() {
    }

    public final Single eip() {
    }

    public final Single eiq() {
    }

    public final Completable eir() {
    }

    public static Single fE(Object object0) {
    }

    public final Single fF(Object object0) {
    }

    public final Completable flatMapCompletable(Function function0) {
    }

    @SchedulerSupport("none")
    public final Disposable subscribe() {
        return this.subscribe(Functions.eiD(), Functions.nif);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Disposable subscribe(Consumer consumer0) {
        return this.subscribe(consumer0, Functions.nif);
    }

    public final Disposable subscribe(Consumer consumer0, Consumer consumer1) {
    }

    public final TestObserver test() {
    }

    public final TestObserver test(boolean z) {
    }

    public final Object to(Function function0) {
    }

    public final Future toFuture() {
    }
}

