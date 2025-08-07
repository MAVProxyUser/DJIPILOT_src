package io.reactivex;

import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.internal.observers.CallbackCompletableObserver;
import io.reactivex.internal.operators.completable.CompletableDetach;
import io.reactivex.internal.operators.completable.CompletableEmpty;
import io.reactivex.internal.operators.completable.CompletableFromObservable;
import io.reactivex.internal.operators.completable.CompletableFromPublisher;
import io.reactivex.internal.operators.completable.CompletableHide;
import io.reactivex.internal.operators.completable.CompletableMergeDelayErrorIterable;
import io.reactivex.internal.operators.completable.CompletableResumeNext;
import io.reactivex.internal.operators.completable.CompletableSubscribeOn;
import io.reactivex.internal.operators.completable.CompletableToObservable;
import io.reactivex.internal.operators.completable.CompletableToSingle;
import io.reactivex.internal.operators.maybe.MaybeIgnoreElementCompletable;
import io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import io.reactivex.observers.TestObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;

public abstract class Completable implements CompletableSource {
    public static Completable Wwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable Wwwwwwwwwwwwwwwwwwwwww(Observable observable0) {
        ObjectHelper.requireNonNull(observable0, "other is null");
        return observable0.concatWith(this.ehB());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
        ObjectHelper.requireNonNull(iterable0, "sources is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableMergeDelayErrorIterable(iterable0));
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0) {
        ObjectHelper.requireNonNull(callable0, "completionValueSupplier is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableToSingle(this, callable0, null));
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
    }

    public final Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Action action0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action action0) {
    }

    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scheduler scheduler0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action action0) {
    }

    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource[] arr_completableSource) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scheduler scheduler0) {
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableSubscribeOn(this, scheduler0));
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action action0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, int v) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource[] arr_completableSource) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action action0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Functions.eiD(), Functions.eiD(), Functions.nic, Functions.nic, Functions.nic, action0);
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
    }

    public final CompletableObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }

    private Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0, CompletableSource completableSource0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    @SchedulerSupport("none")
    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
        ObjectHelper.requireNonNull(publisher0, "publisher is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableFromPublisher(publisher0));
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, int v) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource[] arr_completableSource) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action action0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Functions.eiD(), Functions.eiD(), action0, Functions.nic, Functions.nic, Functions.nic);
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Predicate predicate0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
    }

    public final Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
        ObjectHelper.requireNonNull(singleSource0, "next is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleDelayWithCompletable(singleSource0, this));
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver arg1);

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableOnSubscribe completableOnSubscribe0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
        ObjectHelper.requireNonNull(maybeSource0, "maybe is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeIgnoreElementCompletable(maybeSource0));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0) {
        ObjectHelper.requireNonNull(observableSource0, "observable is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableFromObservable(observableSource0));
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action action0) {
    }

    private Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0, Consumer consumer1, Action action0, Action action1, Action action2, Action action3) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, Function function0, Consumer consumer0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Future future0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, int v) {
    }

    private static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, int v, boolean z) {
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableSource[] arr_completableSource) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Predicate predicate0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, CompletableSource completableSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0, CompletableSource completableSource0) {
        ObjectHelper.requireNonNull(completableSource0, "other is null");
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, timeUnit0, scheduler0, completableSource0);
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableOperator completableOperator0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableTransformer completableTransformer0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiPredicate biPredicate0) {
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ehz().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(biPredicate0));
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BooleanSupplier booleanSupplier0) {
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
        ObjectHelper.requireNonNull(function0, "errorMapper is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableResumeNext(this, function0));
    }

    public final Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Predicate predicate0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action action0, Consumer consumer0) {
        ObjectHelper.requireNonNull(consumer0, "onError is null");
        ObjectHelper.requireNonNull(action0, "onComplete is null");
        Disposable disposable0 = new CallbackCompletableObserver(consumer0, action0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((CompletableObserver)disposable0));
        return disposable0;
    }

    public final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableConverter completableConverter0) {
    }

    @Override  // io.reactivex.CompletableSource
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }

    public final Completable aE(long v) {
    }

    public final Completable aF(long v) {
    }

    public static Completable aj(Throwable throwable0) {
    }

    public final void blockingAwait() {
    }

    public final boolean blockingAwait(long v, TimeUnit timeUnit0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Throwable blockingGet() {
        BlockingMultiObserver blockingMultiObserver0 = new BlockingMultiObserver();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(blockingMultiObserver0);
        return blockingMultiObserver0.blockingGetError();
    }

    public final Throwable blockingGet(long v, TimeUnit timeUnit0) {
    }

    public final Maybe ehA() {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable ehB() {
        return (this instanceof FuseToObservable) ? ((FuseToObservable)this).eiJ() : RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new CompletableToObservable(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Completable ehq() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmpty.niJ);
    }

    public static Completable ehr() {
    }

    public final Completable ehs() {
    }

    public final Single eht() {
    }

    public final Completable ehu() {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Completable ehv() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableDetach(this));
    }

    public final Completable ehw() {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Completable ehx() {
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ehz().ehS());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Completable ehy() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableHide(this));
    }

    public final Flowable ehz() {
    }

    public final Single fu(Object object0) {
    }

    public final Disposable subscribe() {
    }

    public final TestObserver test() {
    }

    public final TestObserver test(boolean z) {
    }

    public final Object to(Function function0) {
    }

    private static NullPointerException toNpe(Throwable throwable0) {
    }
}

