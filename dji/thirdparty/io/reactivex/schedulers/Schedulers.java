package dji.thirdparty.io.reactivex.schedulers;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.internal.schedulers.IoScheduler;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final class Schedulers {
    static final class ComputationHolder {
        static final Scheduler DEFAULT;

        static {
        }
    }

    static final class IoHolder {
        static final Scheduler DEFAULT;

        static {
            IoHolder.DEFAULT = new IoScheduler();
        }
    }

    static final class NewThreadHolder {
        static final Scheduler DEFAULT;

        static {
        }
    }

    static final class SingleHolder {
        static final Scheduler DEFAULT;

        static {
        }
    }

    static final Scheduler COMPUTATION;
    static final Scheduler IO;
    static final Scheduler NEW_THREAD;
    static final Scheduler SINGLE;
    static final Scheduler TRAMPOLINE;

    static {
    }

    public static Scheduler computation() {
    }

    public static Scheduler from(Executor executor0) {
    }

    public static Scheduler io() {
    }

    public static Scheduler newThread() {
    }

    public static void shutdown() {
    }

    public static Scheduler single() {
    }

    public static void start() {
    }

    public static Scheduler trampoline() {
    }

    final class dji.thirdparty.io.reactivex.schedulers.Schedulers.1 implements Callable {
        public Scheduler call() throws Exception {
        }

        @Override
        public Object call() throws Exception {
        }
    }


    final class dji.thirdparty.io.reactivex.schedulers.Schedulers.2 implements Callable {
        public Scheduler call() throws Exception {
        }

        @Override
        public Object call() throws Exception {
        }
    }


    final class dji.thirdparty.io.reactivex.schedulers.Schedulers.3 implements Callable {
        dji.thirdparty.io.reactivex.schedulers.Schedulers.3() {
            super();
        }

        public Scheduler call() throws Exception {
        }

        @Override
        public Object call() throws Exception {
        }
    }


    final class dji.thirdparty.io.reactivex.schedulers.Schedulers.4 implements Callable {
        public Scheduler call() throws Exception {
        }

        @Override
        public Object call() throws Exception {
            return this.call();
        }
    }

}

