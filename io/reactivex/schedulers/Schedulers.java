package io.reactivex.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final class Schedulers {
    static final class ComputationHolder {
        static final Scheduler nhV;

        static {
        }
    }

    static final class ComputationTask implements Callable {
        @Override
        public Object call() throws Exception {
        }

        public Scheduler eiv() throws Exception {
        }
    }

    static final class IOTask implements Callable {
        @Override
        public Object call() throws Exception {
        }

        public Scheduler eiv() throws Exception {
        }
    }

    static final class IoHolder {
        static final Scheduler nhV;

        static {
        }
    }

    static final class NewThreadHolder {
        static final Scheduler nhV;

        static {
        }
    }

    static final class NewThreadTask implements Callable {
        @Override
        public Object call() throws Exception {
            return this.eiv();
        }

        public Scheduler eiv() throws Exception {
        }
    }

    static final class SingleHolder {
        static final Scheduler nhV;

        static {
        }
    }

    static final class SingleTask implements Callable {
        @Override
        public Object call() throws Exception {
        }

        public Scheduler eiv() throws Exception {
            return SingleHolder.nhV;
        }
    }

    static final Scheduler npG;
    static final Scheduler npH;
    static final Scheduler npI;
    static final Scheduler npJ;
    static final Scheduler npK;

    static {
    }

    public static Scheduler Wwwwwwwwwwwwwwwwwwwwwwwwwww(Executor executor0) {
    }

    public static Scheduler ekK() {
        return RxJavaPlugins.Wwwwwwwwwwwwwww(Schedulers.npH);
    }

    public static Scheduler ekL() {
        return RxJavaPlugins.Wwwwwwwwwwwwww(Schedulers.npI);
    }

    public static Scheduler ekM() {
    }

    public static Scheduler ekN() {
        return RxJavaPlugins.Wwwwwwwwwwwww(Schedulers.npK);
    }

    public static Scheduler ekO() {
        return RxJavaPlugins.Wwwwwwwwwwww(Schedulers.npG);
    }

    public static void shutdown() {
    }

    public static void start() {
    }
}

