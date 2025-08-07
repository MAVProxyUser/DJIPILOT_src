package dji.publics;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class DJIExecutor {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Purpose extends Enum {
        public static final enum Purpose IO;
        public static final enum Purpose NORMAL;
        public static final enum Purpose URGENT;
        private static final Purpose[] lAq;

        static {
        }

        private Purpose(String s, int v) {
        }

        public static Purpose valueOf(String s) {
        }

        public static Purpose[] values() {
        }
    }

    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;
    static volatile HandlerThread JT;
    private static final int KEEP_ALIVE;
    private static final Object LOCK;
    private static final int MAXIMUM_POOL_SIZE;
    private static final String TAG;
    private static final int lAl;
    private static volatile ExecutorService lAm;
    private static volatile ExecutorService lAn;
    private static volatile ExecutorService lAo;

    static {
    }

    public static ExecutorService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Purpose dJIExecutor$Purpose0) {
        switch(dji.publics.DJIExecutor.4.lAp[dJIExecutor$Purpose0.ordinal()]) {
            case 1: {
                return DJIExecutor.dMq();
            }
            case 2: {
                return DJIExecutor.dMr();
            }
            case 3: {
                return DJIExecutor.dMs();
            }
            default: {
                return DJIExecutor.dMq();
            }
        }
    }

    private static ExecutorService dMq() {

        final class dji.publics.DJIExecutor.1 implements ThreadFactory {
            private final AtomicInteger mCount;

            dji.publics.DJIExecutor.1() {
                super();
                this.mCount = new AtomicInteger(1);
            }

            @Override
            public Thread newThread(Runnable runnable0) {
            }
        }

    }

    private static ExecutorService dMr() {

        final class dji.publics.DJIExecutor.2 implements ThreadFactory {
            private final AtomicInteger mCount;

            @Override
            public Thread newThread(Runnable runnable0) {
            }
        }

    }

    private static ExecutorService dMs() {
        if(DJIExecutor.lAo == null) {
            Object object0 = DJIExecutor.LOCK;
            synchronized(object0) {
                if(DJIExecutor.lAo == null) {
                    dji.publics.DJIExecutor.3 dJIExecutor$30 = new ThreadFactory() {
                        private final AtomicInteger mCount;

                        @Override
                        public Thread newThread(Runnable runnable0) {
                            Thread thread0 = new Thread(runnable0, "DJIExecutor Urgent #" + this.mCount.getAndIncrement());
                            thread0.setPriority(7);
                            return thread0;
                        }
                    };
                    TimeUnit timeUnit0 = TimeUnit.SECONDS;
                    LinkedBlockingQueue linkedBlockingQueue0 = new LinkedBlockingQueue();
                    DJIExecutor.lAo = new ThreadPoolExecutor(DJIExecutor.CORE_POOL_SIZE, DJIExecutor.lAl, 60L, timeUnit0, linkedBlockingQueue0, dJIExecutor$30);
                }
                return DJIExecutor.lAo;
            }
        }
        return DJIExecutor.lAo;
    }

    public static ExecutorService dMt() {
    }

    private static ExecutorService dMu() {
    }

    public static Looper getLooper() {
        if(DJIExecutor.JT == null) {
            Class class0 = DJIExecutor.class;
            synchronized(class0) {
                if(DJIExecutor.JT == null) {
                    HandlerThread handlerThread0 = new HandlerThread("DJIExecutor:handlerThread");
                    handlerThread0.start();
                    DJIExecutor.JT = handlerThread0;
                }
                return DJIExecutor.JT.getLooper();
            }
        }
        return DJIExecutor.JT.getLooper();
    }

    class dji.publics.DJIExecutor.4 {
        static final int[] lAp;

        static {
        }
    }

}

