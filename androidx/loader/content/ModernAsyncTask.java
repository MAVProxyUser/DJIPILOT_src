package androidx.loader.content;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

abstract class ModernAsyncTask {
    static class AsyncTaskResult {
        final ModernAsyncTask asL;
        final Object[] mData;

        AsyncTaskResult(ModernAsyncTask modernAsyncTask0, Object[] arr_object) {
        }
    }

    static class InternalHandler extends Handler {
        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Status extends Enum {
        public static final enum Status FINISHED;
        public static final enum Status PENDING;
        public static final enum Status RUNNING;
        private static final Status[] asM;

        static {
        }

        private Status(String s, int v) {
            super(s, v);
        }

        public static Status valueOf(String s) {
        }

        public static Status[] values() {
        }
    }

    static abstract class WorkerRunnable implements Callable {
        Object[] mParams;

    }

    private static final int CORE_POOL_SIZE;
    private static final int KEEP_ALIVE;
    private static final String LOG_TAG;
    private static final int MAXIMUM_POOL_SIZE;
    private static final int MESSAGE_POST_PROGRESS;
    private static final int MESSAGE_POST_RESULT;
    public static final Executor THREAD_POOL_EXECUTOR;
    private static InternalHandler asG;
    private final WorkerRunnable asH;
    private volatile Status asI;
    final AtomicBoolean mCancelled;
    private final FutureTask mFuture;
    final AtomicBoolean mTaskInvoked;
    private static volatile Executor sDefaultExecutor;
    private static final BlockingQueue sPoolWorkQueue;
    private static final ThreadFactory sThreadFactory;

    static {
    }

    public final ModernAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Executor executor0, Object[] arr_object) {
    }

    public final ModernAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object) {
    }

    public final boolean cancel(boolean z) {
    }

    protected abstract Object doInBackground(Object[] arg1);

    public static void execute(Runnable runnable0) {
    }

    void finish(Object object0) {
    }

    public final Object get() throws InterruptedException, ExecutionException {
    }

    public final Object get(long v, TimeUnit timeUnit0) throws InterruptedException, ExecutionException, TimeoutException {
    }

    private static Handler getHandler() {
    }

    public final boolean isCancelled() {
    }

    public final Status li() {
        return this.asI;
    }

    protected void onCancelled() {
    }

    protected void onCancelled(Object object0) {
    }

    protected void onPostExecute(Object object0) {
    }

    protected void onPreExecute() {
    }

    protected void onProgressUpdate(Object[] arr_object) {
    }

    Object postResult(Object object0) {
    }

    void postResultIfNotInvoked(Object object0) {
    }

    protected final void publishProgress(Object[] arr_object) {
    }

    public static void setDefaultExecutor(Executor executor0) {
    }

    final class androidx.loader.content.ModernAsyncTask.1 implements ThreadFactory {
        private final AtomicInteger mCount;

        @Override
        public Thread newThread(Runnable runnable0) {
            return new Thread(runnable0, "ModernAsyncTask #" + this.mCount.getAndIncrement());
        }
    }


    class androidx.loader.content.ModernAsyncTask.4 {
        static final int[] asK;

        static {
        }
    }

}

