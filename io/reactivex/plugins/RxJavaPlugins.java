package io.reactivex.plugins;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.schedulers.ComputationScheduler;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;
import org.reactivestreams.Subscriber;

public final class RxJavaPlugins {
    static volatile boolean lockdown;
    static volatile Consumer noN;
    static volatile Function noO;
    static volatile Function noP;
    static volatile Function noQ;
    static volatile Function noR;
    static volatile Function noS;
    static volatile Function noT;
    static volatile Function noU;
    static volatile Function noV;
    static volatile Function noW;
    static volatile Function noX;
    static volatile Function noY;
    static volatile Function noZ;
    static volatile Function npa;
    static volatile Function npb;
    static volatile Function npc;
    static volatile Function npd;
    static volatile Function npe;
    static volatile BiFunction npf;
    static volatile BiFunction npg;
    static volatile BiFunction nph;
    static volatile BiFunction npi;
    static volatile BiFunction npj;
    static volatile BooleanSupplier npk;
    static volatile boolean npl;

    public static void Illlll(Function function0) {
    }

    public static void Illllll(Function function0) {
    }

    public static void Illlllll(Function function0) {
    }

    public static void Illllllll(Function function0) {
        if(!RxJavaPlugins.lockdown) {
            RxJavaPlugins.noZ = function0;
            return;
        }
        throw new IllegalStateException("Plugins can\'t be changed anymore");
    }

    public static void Illlllllll(Function function0) {
    }

    public static void Illllllllll(Function function0) {
    }

    public static void Illlllllllll(Function function0) {
    }

    public static void Illllllllllll(Function function0) {
    }

    public static void Illlllllllllll(Function function0) {
    }

    public static void Illllllllllllll(Function function0) {
    }

    public static void Illlllllllllllll(Function function0) {
        if(!RxJavaPlugins.lockdown) {
            RxJavaPlugins.noW = function0;
            return;
        }
        throw new IllegalStateException("Plugins can\'t be changed anymore");
    }

    public static void Illllllllllllllll(Function function0) {
        if(!RxJavaPlugins.lockdown) {
            RxJavaPlugins.noV = function0;
            return;
        }
        throw new IllegalStateException("Plugins can\'t be changed anymore");
    }

    public static void Illlllllllllllllll(Function function0) {
    }

    public static void Illllllllllllllllll(Function function0) {
    }

    public static void Illlllllllllllllllll(Function function0) {
    }

    public static void Illllllllllllllllllll(Function function0) {
        if(!RxJavaPlugins.lockdown) {
            RxJavaPlugins.noP = function0;
            return;
        }
        throw new IllegalStateException("Plugins can\'t be changed anymore");
    }

    public static void Illlllllllllllllllllll(Function function0) {
    }

    public static void Wwwwww(Consumer consumer0) {
    }

    public static Scheduler Wwwwwwwww(Callable callable0) {
        ObjectHelper.requireNonNull(callable0, "Scheduler Callable can\'t be null");
        return RxJavaPlugins.noQ == null ? RxJavaPlugins.Wwwwwwwwwwwwww(callable0) : RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxJavaPlugins.noQ, callable0);
    }

    public static Scheduler Wwwwwwwwww(Callable callable0) {
    }

    public static Scheduler Wwwwwwwwwww(Callable callable0) {
        ObjectHelper.requireNonNull(callable0, "Scheduler Callable can\'t be null");
        return RxJavaPlugins.noR == null ? RxJavaPlugins.Wwwwwwwwwwwwww(callable0) : RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxJavaPlugins.noR, callable0);
    }

    public static Scheduler Wwwwwwwwwwww(Scheduler scheduler0) {
    }

    public static Scheduler Wwwwwwwwwwww(Callable callable0) {
    }

    public static Scheduler Wwwwwwwwwwwww(Scheduler scheduler0) {
    }

    public static Scheduler Wwwwwwwwwwwwww(Scheduler scheduler0) {
    }

    static Scheduler Wwwwwwwwwwwwww(Callable callable0) {
    }

    public static Scheduler Wwwwwwwwwwwwwww(Scheduler scheduler0) {
    }

    public static Observable Wwwwwwwwwwwwwwwwwww(Observable observable0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(BiFunction biFunction0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(BiFunction biFunction0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(BooleanSupplier booleanSupplier0) {
        if(!RxJavaPlugins.lockdown) {
            RxJavaPlugins.npk = booleanSupplier0;
            return;
        }
        throw new IllegalStateException("Plugins can\'t be changed anymore");
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiFunction biFunction0) {
    }

    public static Scheduler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThreadFactory threadFactory0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiFunction biFunction0) {
    }

    public static Scheduler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThreadFactory threadFactory0) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Single single0) {
        return RxJavaPlugins.npc == null ? single0 : ((Single)RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxJavaPlugins.npc, single0));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiFunction biFunction0) {
        if(!RxJavaPlugins.lockdown) {
            RxJavaPlugins.npj = biFunction0;
            return;
        }
        throw new IllegalStateException("Plugins can\'t be changed anymore");
    }

    public static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Completable completable0) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Maybe maybe0) {
    }

    public static Scheduler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThreadFactory threadFactory0) {
    }

    public static ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParallelFlowable parallelFlowable0) {
    }

    static Scheduler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, Callable callable0) {
    }

    public static Scheduler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThreadFactory threadFactory0) {
        return new ComputationScheduler(((ThreadFactory)ObjectHelper.requireNonNull(threadFactory0, "threadFactory is null")));
    }

    public static CompletableObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Completable completable0, CompletableObserver completableObserver0) {
    }

    public static MaybeObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Maybe maybe0, MaybeObserver maybeObserver0) {
    }

    public static Observer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0, Observer observer0) {
    }

    public static SingleObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Single single0, SingleObserver singleObserver0) {
    }

    public static ConnectableFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectableFlowable connectableFlowable0) {
        return RxJavaPlugins.noY == null ? connectableFlowable0 : ((ConnectableFlowable)RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxJavaPlugins.noY, connectableFlowable0));
    }

    public static ConnectableObservable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectableObservable connectableObservable0) {
        return RxJavaPlugins.npa == null ? connectableObservable0 : ((ConnectableObservable)RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxJavaPlugins.npa, connectableObservable0));
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiFunction biFunction0, Object object0, Object object1) {
        try {
            return biFunction0.apply(object0, object1);
        }
        catch(Throwable throwable0) {
            throw ExceptionHelper.wrapOrThrow(throwable0);
        }
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, Object object0) {
    }

    public static Subscriber Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0, Subscriber subscriber0) {
        return RxJavaPlugins.npf == null ? subscriber0 : ((Subscriber)RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxJavaPlugins.npf, flowable0, subscriber0));
    }

    static boolean ar(Throwable throwable0) {
    }

    public static boolean ejZ() {
    }

    public static Function eka() {
    }

    public static Consumer ekb() {
    }

    public static Function ekc() {
    }

    public static Function ekd() {
    }

    public static Function eke() {
    }

    public static Function ekf() {
    }

    public static Function ekg() {
    }

    public static Function ekh() {
    }

    public static Function eki() {
    }

    public static Function ekj() {
        return RxJavaPlugins.noU;
    }

    public static Function ekk() {
        return RxJavaPlugins.npd;
    }

    public static BiFunction ekl() {
    }

    public static Function ekm() {
    }

    public static Function ekn() {
    }

    public static BiFunction eko() {
        return RxJavaPlugins.npf;
    }

    public static BiFunction ekp() {
    }

    public static Function ekq() {
    }

    public static Function ekr() {
        return RxJavaPlugins.npc;
    }

    public static BiFunction eks() {
    }

    public static Function ekt() {
    }

    public static Function eku() {
    }

    public static BiFunction ekv() {
    }

    public static Function ekw() {
    }

    public static boolean ekx() {
    }

    public static BooleanSupplier eky() {
    }

    public static boolean isLockdown() {
        return RxJavaPlugins.lockdown;
    }

    public static void lockdown() {
    }

    public static void onError(Throwable throwable0) {
        Consumer consumer0 = RxJavaPlugins.noN;
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        else if(!RxJavaPlugins.ar(throwable0)) {
            throwable0 = new UndeliverableException(throwable0);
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

    public static Runnable onSchedule(Runnable runnable0) {
        ObjectHelper.requireNonNull(runnable0, "run is null");
        return RxJavaPlugins.noO == null ? runnable0 : ((Runnable)RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxJavaPlugins.noO, runnable0));
    }

    public static void reset() {
    }

    static void uncaught(Throwable throwable0) {
    }

    static void unlock() {
    }

    public static void xa(boolean z) {
        if(!RxJavaPlugins.lockdown) {
            RxJavaPlugins.npl = z;
            return;
        }
        throw new IllegalStateException("Plugins can\'t be changed anymore");
    }
}

