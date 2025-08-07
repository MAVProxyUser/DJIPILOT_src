package dji.thirdparty.io.reactivex.android.schedulers;

import android.os.Handler;
import android.os.Looper;
import dji.thirdparty.io.reactivex.Scheduler;
import java.util.concurrent.Callable;

public final class AndroidSchedulers {
    static final class MainHolder {
        static final Scheduler DEFAULT;

        static {
            MainHolder.DEFAULT = new HandlerScheduler(new Handler(Looper.getMainLooper()));
        }
    }

    private static final Scheduler MAIN_THREAD;

    static {
    }

    public static Scheduler from(Looper looper0) {
    }

    public static Scheduler mainThread() {
    }

    final class dji.thirdparty.io.reactivex.android.schedulers.AndroidSchedulers.1 implements Callable {
        public Scheduler call() throws Exception {
        }

        @Override
        public Object call() throws Exception {
        }
    }

}

