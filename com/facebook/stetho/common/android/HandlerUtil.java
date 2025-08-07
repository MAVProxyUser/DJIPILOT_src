package com.facebook.stetho.common.android;

import android.os.Handler;
import android.os.Looper;
import com.facebook.stetho.common.UncheckedCallable;

public final class HandlerUtil {
    static abstract class WaitableRunnable implements Runnable {
        private Exception mException;
        private boolean mIsDone;
        private Object mValue;

        public Object invoke(Handler handler0) {
        }

        private void join() {
            __monitor_enter(this);
            while(!this.mIsDone) {
                try {
                    this.wait();
                }
                catch(InterruptedException unused_ex) {
                }
                catch(Throwable throwable0) {
                    goto label_7;
                }
            }
            try {
                __monitor_exit(this);
                return;
            label_7:
                __monitor_exit(this);
            }
            catch(Throwable throwable0) {
                goto label_7;
            }
            throw throwable0;
        }

        protected abstract Object onRun();

        @Override
        public final void run() {
        }
    }

    public static boolean checkThreadAccess(Handler handler0) {
        return Looper.myLooper() == handler0.getLooper();
    }

    public static Object postAndWait(Handler handler0, UncheckedCallable uncheckedCallable0) {
        if(HandlerUtil.checkThreadAccess(handler0)) {
            try {
                return uncheckedCallable0.call();
            }
            catch(Exception exception0) {
                throw new RuntimeException(exception0);
            }
        }
        return new WaitableRunnable(uncheckedCallable0) {
            final UncheckedCallable val$c;

            @Override  // com.facebook.stetho.common.android.HandlerUtil$WaitableRunnable
            protected Object onRun() {
            }
        }.invoke(handler0);
    }

    public static void postAndWait(Handler handler0, Runnable runnable0) {
        if(HandlerUtil.checkThreadAccess(handler0)) {
            try {
                runnable0.run();
                return;
            }
            catch(RuntimeException runtimeException0) {
                throw new RuntimeException(runtimeException0);
            }
        }
        new WaitableRunnable(runnable0) {
            final Runnable val$r;

            @Override  // com.facebook.stetho.common.android.HandlerUtil$WaitableRunnable
            protected Object onRun() {
            }

            protected Void onRun() {
            }
        }.invoke(handler0);
    }

    public static void verifyThreadAccess(Handler handler0) {
    }
}

