package androidx.arch.core.executor;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class DefaultTaskExecutor extends TaskExecutor {
    private final Object mLock;
    private volatile Handler mMainHandler;
    private final ExecutorService uD;

    @Override  // androidx.arch.core.executor.TaskExecutor
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
        if(this.mMainHandler == null) {
            Object object0 = this.mLock;
            synchronized(object0) {
                if(this.mMainHandler == null) {
                    this.mMainHandler = new Handler(Looper.getMainLooper());
                }
            }
        }
        this.mMainHandler.post(runnable0);
    }

    @Override  // androidx.arch.core.executor.TaskExecutor
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    @Override  // androidx.arch.core.executor.TaskExecutor
    public boolean isMainThread() {
    }

    class androidx.arch.core.executor.DefaultTaskExecutor.1 implements ThreadFactory {
        private final AtomicInteger mThreadId;
        private static final String uE;
        final DefaultTaskExecutor uF;

        androidx.arch.core.executor.DefaultTaskExecutor.1(DefaultTaskExecutor defaultTaskExecutor0) {
        }

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }

}

