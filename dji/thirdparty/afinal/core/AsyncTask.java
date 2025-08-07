package dji.thirdparty.afinal.core;

import android.os.Handler;
import android.os.Looper;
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

public abstract class AsyncTask {
    static class AsyncTaskResult {
        final Object[] mData;
        final AsyncTask mTask;

        AsyncTaskResult(AsyncTask asyncTask0, Object[] arr_object) {
        }
    }

    static class InternalHandler extends Handler {
        public InternalHandler() {
            super(Looper.getMainLooper());
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            AsyncTaskResult asyncTask$AsyncTaskResult0 = (AsyncTaskResult)message0.obj;
            switch(message0.what) {
                case 1: {
                    AsyncTask.access$500(asyncTask$AsyncTaskResult0.mTask, asyncTask$AsyncTaskResult0.mData[0]);
                    return;
                }
                case 2: {
                    asyncTask$AsyncTaskResult0.mTask.onProgressUpdate(asyncTask$AsyncTaskResult0.mData);
                    return;
                }
                default: {
                    return;
                }
            }
        }
    }

    static class SerialExecutor implements Executor {
        Runnable mActive;
        final ArrayDeque mTasks;

        private SerialExecutor() {
        }

        SerialExecutor(dji.thirdparty.afinal.core.AsyncTask.1 asyncTask$10) {
        }

        @Override
        public void execute(Runnable runnable0) {

            class dji.thirdparty.afinal.core.AsyncTask.SerialExecutor.1 implements Runnable {
                final Runnable val$r;

                dji.thirdparty.afinal.core.AsyncTask.SerialExecutor.1(Runnable runnable0) {
                    SerialExecutor.this = asyncTask$SerialExecutor0;
                    this.val$r = runnable0;
                    super();
                }

                @Override
                public void run() {
                }
            }

        }

        protected void scheduleNext() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Status extends Enum {
        private static final Status[] $VALUES;
        public static final enum Status FINISHED;
        public static final enum Status PENDING;
        public static final enum Status RUNNING;

        static {
        }

        private Status(String s, int v) {
        }

        public static Status valueOf(String s) {
        }

        public static Status[] values() {
        }
    }

    static abstract class WorkerRunnable implements Callable {
        Object[] mParams;

        private WorkerRunnable() {
        }

        WorkerRunnable(dji.thirdparty.afinal.core.AsyncTask.1 asyncTask$10) {
        }
    }

    private static final int CORE_POOL_SIZE;
    public static final Executor DUAL_THREAD_EXECUTOR;
    private static final int KEEP_ALIVE;
    private static final String LOG_TAG;
    private static final int MAXIMUM_POOL_SIZE;
    private static final int MESSAGE_POST_PROGRESS;
    private static final int MESSAGE_POST_RESULT;
    public static final Executor SERIAL_EXECUTOR;
    public static final Executor THREAD_POOL_EXECUTOR;
    private final AtomicBoolean mCancelled;
    private final FutureTask mFuture;
    private volatile Status mStatus;
    private final AtomicBoolean mTaskInvoked;
    private final WorkerRunnable mWorker;
    private static volatile Executor sDefaultExecutor;
    private static final InternalHandler sHandler;
    private static final BlockingQueue sPoolWorkQueue;
    private static final ThreadFactory sThreadFactory;

    static {
    }

    public AsyncTask() {
        this.mStatus = Status.PENDING;
        this.mCancelled = new AtomicBoolean();
        this.mTaskInvoked = new AtomicBoolean();
        this.mWorker = new WorkerRunnable() {
            {
                AsyncTask.this = asyncTask0;
                super(null);
            }

            @Override
            public Object call() throws Exception {
            }
        };
        this.mFuture = new FutureTask(this.mWorker) {
            @Override
            protected void done() {
            }
        };
    }

    static AtomicBoolean access$200(AsyncTask asyncTask0) {
    }

    static Object access$300(AsyncTask asyncTask0, Object object0) {
        return asyncTask0.postResult(object0);
    }

    static void access$400(AsyncTask asyncTask0, Object object0) {
        asyncTask0.postResultIfNotInvoked(object0);
    }

    static void access$500(AsyncTask asyncTask0, Object object0) {
    }

    public final boolean cancel(boolean z) {
        this.mCancelled.set(true);
        return this.mFuture.cancel(z);
    }

    protected abstract Object doInBackground(Object[] arg1);

    public static void execute(Runnable runnable0) {
        AsyncTask.sDefaultExecutor.execute(runnable0);
    }

    public final AsyncTask execute(Object[] arr_object) {
    }

    public final AsyncTask executeOnExecutor(Executor executor0, Object[] arr_object) {
        if(this.mStatus != Status.PENDING) {
            switch(dji.thirdparty.afinal.core.AsyncTask.4.$SwitchMap$dji$thirdparty$afinal$core$AsyncTask$Status[this.mStatus.ordinal()]) {
                case 1: {
                    throw new IllegalStateException("Cannot execute task: the task is already running.");
                }
                case 2: {
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                }
                default: {
                    this.mStatus = Status.RUNNING;
                    this.mWorker.mParams = arr_object;
                    executor0.execute(this.mFuture);
                    return this;
                }
            }
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        this.mStatus = Status.RUNNING;
        this.mWorker.mParams = arr_object;
        executor0.execute(this.mFuture);
        return this;
    }

    private void finish(Object object0) {
    }

    public final Object get() throws InterruptedException, ExecutionException {
    }

    public final Object get(long v, TimeUnit timeUnit0) throws InterruptedException, ExecutionException, TimeoutException {
    }

    public final Status getStatus() {
    }

    public static void init() {
        AsyncTask.sHandler.getLooper();
    }

    public final boolean isCancelled() {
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

    private Object postResult(Object object0) {
    }

    private void postResultIfNotInvoked(Object object0) {
    }

    protected final void publishProgress(Object[] arr_object) {
    }

    public static void setDefaultExecutor(Executor executor0) {
    }

    final class dji.thirdparty.afinal.core.AsyncTask.1 implements ThreadFactory {
        private final AtomicInteger mCount;

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }


    class dji.thirdparty.afinal.core.AsyncTask.4 {
        static final int[] $SwitchMap$dji$thirdparty$afinal$core$AsyncTask$Status;

        static {
        }
    }

}

