package dji.thirdparty.io.reactivex.plugins;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.flowables.ConnectableFlowable;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.observables.ConnectableObservable;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;

public final class RxJavaPlugins {
    static volatile Consumer errorHandler;
    static volatile boolean lockdown;
    static volatile Function onCompletableAssembly;
    static volatile BiFunction onCompletableSubscribe;
    static volatile Function onComputationHandler;
    static volatile Function onConnectableFlowableAssembly;
    static volatile Function onConnectableObservableAssembly;
    static volatile Function onFlowableAssembly;
    static volatile BiFunction onFlowableSubscribe;
    static volatile Function onInitComputationHandler;
    static volatile Function onInitIoHandler;
    static volatile Function onInitNewThreadHandler;
    static volatile Function onInitSingleHandler;
    static volatile Function onIoHandler;
    static volatile Function onMaybeAssembly;
    static volatile BiFunction onMaybeSubscribe;
    static volatile Function onNewThreadHandler;
    static volatile Function onObservableAssembly;
    static volatile BiFunction onObservableSubscribe;
    static volatile Function onScheduleHandler;
    static volatile Function onSingleAssembly;
    static volatile Function onSingleHandler;
    static volatile BiFunction onSingleSubscribe;

    private RxJavaPlugins() {
        throw new IllegalStateException("No instances!");
    }

    static Object apply(BiFunction biFunction0, Object object0, Object object1) {
    }

    static Object apply(Function function0, Object object0) {
        try {
            return function0.apply(object0);
        }
        catch(Throwable throwable0) {
            throw ExceptionHelper.wrapOrThrow(throwable0);
        }
    }

    static Scheduler applyRequireNonNull(Function function0, Callable callable0) {
        return (Scheduler)ObjectHelper.requireNonNull(RxJavaPlugins.apply(function0, callable0), "Scheduler Callable result can\'t be null");
    }

    static Scheduler callRequireNonNull(Callable callable0) {
        try {
            return (Scheduler)ObjectHelper.requireNonNull(callable0.call(), "Scheduler Callable result can\'t be null");
        }
        catch(Throwable throwable0) {
            throw ExceptionHelper.wrapOrThrow(throwable0);
        }
    }

    public static Function getComputationSchedulerHandler() {
    }

    public static Consumer getErrorHandler() {
        return RxJavaPlugins.errorHandler;
    }

    public static Function getInitComputationSchedulerHandler() {
    }

    public static Function getInitIoSchedulerHandler() {
    }

    public static Function getInitNewThreadSchedulerHandler() {
    }

    public static Function getInitSingleSchedulerHandler() {
    }

    public static Function getIoSchedulerHandler() {
    }

    public static Function getNewThreadSchedulerHandler() {
    }

    public static Function getOnCompletableAssembly() {
    }

    public static BiFunction getOnCompletableSubscribe() {
    }

    public static Function getOnConnectableFlowableAssembly() {
        return RxJavaPlugins.onConnectableFlowableAssembly;
    }

    public static Function getOnConnectableObservableAssembly() {
    }

    public static Function getOnFlowableAssembly() {
    }

    public static BiFunction getOnFlowableSubscribe() {
        return RxJavaPlugins.onFlowableSubscribe;
    }

    public static Function getOnMaybeAssembly() {
    }

    public static BiFunction getOnMaybeSubscribe() {
    }

    public static Function getOnObservableAssembly() {
    }

    public static BiFunction getOnObservableSubscribe() {
        return RxJavaPlugins.onObservableSubscribe;
    }

    public static Function getOnSingleAssembly() {
        return RxJavaPlugins.onSingleAssembly;
    }

    public static BiFunction getOnSingleSubscribe() {
    }

    public static Function getScheduleHandler() {
        return RxJavaPlugins.onScheduleHandler;
    }

    public static Function getSingleSchedulerHandler() {
    }

    public static Scheduler initComputationScheduler(Callable callable0) {
    }

    public static Scheduler initIoScheduler(Callable callable0) {
        ObjectHelper.requireNonNull(callable0, "Scheduler Callable can\'t be null");
        return RxJavaPlugins.onInitIoHandler == null ? RxJavaPlugins.callRequireNonNull(callable0) : RxJavaPlugins.applyRequireNonNull(RxJavaPlugins.onInitIoHandler, callable0);
    }

    public static Scheduler initNewThreadScheduler(Callable callable0) {
    }

    public static Scheduler initSingleScheduler(Callable callable0) {
    }

    public static boolean isLockdown() {
    }

    public static void lockdown() {
    }

    public static Completable onAssembly(Completable completable0) {
    }

    public static Flowable onAssembly(Flowable flowable0) {
    }

    public static Maybe onAssembly(Maybe maybe0) {
        return RxJavaPlugins.onMaybeAssembly == null ? maybe0 : ((Maybe)RxJavaPlugins.apply(RxJavaPlugins.onMaybeAssembly, maybe0));
    }

    public static Observable onAssembly(Observable observable0) {
    }

    public static Single onAssembly(Single single0) {
        return RxJavaPlugins.onSingleAssembly == null ? single0 : ((Single)RxJavaPlugins.apply(RxJavaPlugins.onSingleAssembly, single0));
    }

    public static ConnectableFlowable onAssembly(ConnectableFlowable connectableFlowable0) {
    }

    public static ConnectableObservable onAssembly(ConnectableObservable connectableObservable0) {
        return RxJavaPlugins.onConnectableObservableAssembly == null ? connectableObservable0 : ((ConnectableObservable)RxJavaPlugins.apply(RxJavaPlugins.onConnectableObservableAssembly, connectableObservable0));
    }

    public static Scheduler onComputationScheduler(Scheduler scheduler0) {
    }

    public static void onError(Throwable throwable0) {
        Consumer consumer0 = RxJavaPlugins.errorHandler;
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        if(consumer0 != null) {
            try {
                consumer0.accept(throwable0);
                return;
            }
            catch(Throwable throwable1) {
                throwable1.printStackTrace();
                RxJavaPlugins.uncaught(throwable1);
            }
        }
        throwable0.printStackTrace();
        RxJavaPlugins.uncaught(throwable0);
    }

    public static Scheduler onIoScheduler(Scheduler scheduler0) {
    }

    public static Scheduler onNewThreadScheduler(Scheduler scheduler0) {
    }

    public static Runnable onSchedule(Runnable runnable0) {
        return RxJavaPlugins.onScheduleHandler == null ? runnable0 : ((Runnable)RxJavaPlugins.apply(RxJavaPlugins.onScheduleHandler, runnable0));
    }

    public static Scheduler onSingleScheduler(Scheduler scheduler0) {
        return RxJavaPlugins.onSingleHandler == null ? scheduler0 : ((Scheduler)RxJavaPlugins.apply(RxJavaPlugins.onSingleHandler, scheduler0));
    }

    public static CompletableObserver onSubscribe(Completable completable0, CompletableObserver completableObserver0) {
    }

    public static MaybeObserver onSubscribe(Maybe maybe0, MaybeObserver maybeObserver0) {
        return RxJavaPlugins.onMaybeSubscribe == null ? maybeObserver0 : ((MaybeObserver)RxJavaPlugins.apply(RxJavaPlugins.onMaybeSubscribe, maybe0, maybeObserver0));
    }

    public static Observer onSubscribe(Observable observable0, Observer observer0) {
    }

    public static SingleObserver onSubscribe(Single single0, SingleObserver singleObserver0) {
        return RxJavaPlugins.onSingleSubscribe == null ? singleObserver0 : ((SingleObserver)RxJavaPlugins.apply(RxJavaPlugins.onSingleSubscribe, single0, singleObserver0));
    }

    public static Subscriber onSubscribe(Flowable flowable0, Subscriber subscriber0) {
    }

    public static void reset() {
    }

    public static void setComputationSchedulerHandler(Function function0) {
    }

    public static void setErrorHandler(Consumer consumer0) {
    }

    public static void setInitComputationSchedulerHandler(Function function0) {
        if(!RxJavaPlugins.lockdown) {
            RxJavaPlugins.onInitComputationHandler = function0;
            return;
        }
        throw new IllegalStateException("Plugins can\'t be changed anymore");
    }

    public static void setInitIoSchedulerHandler(Function function0) {
    }

    public static void setInitNewThreadSchedulerHandler(Function function0) {
    }

    public static void setInitSingleSchedulerHandler(Function function0) {
    }

    public static void setIoSchedulerHandler(Function function0) {
    }

    public static void setNewThreadSchedulerHandler(Function function0) {
    }

    public static void setOnCompletableAssembly(Function function0) {
    }

    public static void setOnCompletableSubscribe(BiFunction biFunction0) {
    }

    public static void setOnConnectableFlowableAssembly(Function function0) {
    }

    public static void setOnConnectableObservableAssembly(Function function0) {
    }

    public static void setOnFlowableAssembly(Function function0) {
    }

    public static void setOnFlowableSubscribe(BiFunction biFunction0) {
    }

    public static void setOnMaybeAssembly(Function function0) {
    }

    public static void setOnMaybeSubscribe(BiFunction biFunction0) {
    }

    public static void setOnObservableAssembly(Function function0) {
    }

    public static void setOnObservableSubscribe(BiFunction biFunction0) {
    }

    public static void setOnSingleAssembly(Function function0) {
        if(!RxJavaPlugins.lockdown) {
            RxJavaPlugins.onSingleAssembly = function0;
            return;
        }
        throw new IllegalStateException("Plugins can\'t be changed anymore");
    }

    public static void setOnSingleSubscribe(BiFunction biFunction0) {
        if(!RxJavaPlugins.lockdown) {
            RxJavaPlugins.onSingleSubscribe = biFunction0;
            return;
        }
        throw new IllegalStateException("Plugins can\'t be changed anymore");
    }

    public static void setScheduleHandler(Function function0) {
    }

    public static void setSingleSchedulerHandler(Function function0) {
    }

    static void uncaught(Throwable throwable0) {
        Thread thread0 = Thread.currentThread();
        thread0.getUncaughtExceptionHandler().uncaughtException(thread0, throwable0);
    }

    static void unlock() {
    }
}

