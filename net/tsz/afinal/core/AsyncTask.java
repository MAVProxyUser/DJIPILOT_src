package net.tsz.afinal.core;

import android.os.Handler;
import android.os.Message;
import android.os.Process;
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
        final AsyncTask nJQ;

        AsyncTaskResult(AsyncTask asyncTask0, Object[] arr_object) {
        }
    }

    static class InternalHandler extends Handler {
        private InternalHandler() {
        }

        InternalHandler(InternalHandler asyncTask$InternalHandler0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            AsyncTaskResult asyncTask$AsyncTaskResult0 = (AsyncTaskResult)message0.obj;
            switch(message0.what) {
                case 1: {
                    asyncTask$AsyncTaskResult0.nJQ.finish(asyncTask$AsyncTaskResult0.mData[0]);
                    return;
                }
                case 2: {
                    asyncTask$AsyncTaskResult0.nJQ.onProgressUpdate(asyncTask$AsyncTaskResult0.mData);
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
        final ArrayDeque nJR;

        private SerialExecutor() {
        }

        SerialExecutor(SerialExecutor asyncTask$SerialExecutor0) {
        }

        @Override
        public void execute(Runnable runnable0) {

            class net.tsz.afinal.core.AsyncTask.SerialExecutor.1 implements Runnable {
                final SerialExecutor nJS;
                private final Runnable val$r;

                net.tsz.afinal.core.AsyncTask.SerialExecutor.1(SerialExecutor asyncTask$SerialExecutor0, Runnable runnable0) {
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
        public static final enum Status FINISHED;
        public static final enum Status PENDING;
        public static final enum Status RUNNING;
        private static final Status[] nJT;

        static {
        }

        private Status(String s, int v) {
        }

        public static Status valueOf(String s) {
            return (Status)Enum.valueOf(Status.class, s);
        }

        public static Status[] values() {
            Status[] arr_asyncTask$Status = new Status[Status.nJT.length];
            System.arraycopy(Status.nJT, 0, arr_asyncTask$Status, 0, Status.nJT.length);
            return arr_asyncTask$Status;
        }
    }

    static abstract class WorkerRunnable implements Callable {
        Object[] mParams;

        private WorkerRunnable() {
        }

        WorkerRunnable(WorkerRunnable asyncTask$WorkerRunnable0) {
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
    private final AtomicBoolean mTaskInvoked;
    private static final InternalHandler nJL;
    private final WorkerRunnable nJM;
    private volatile Status nJN;
    private static int[] nJO;
    private static volatile Executor sDefaultExecutor;
    private static final BlockingQueue sPoolWorkQueue;
    private static final ThreadFactory sThreadFactory;

    static {
    }

    public AsyncTask() {
        this.nJN = Status.PENDING;
        this.mCancelled = new AtomicBoolean();
        this.mTaskInvoked = new AtomicBoolean();
        this.nJM = new WorkerRunnable() {
            final AsyncTask nJP;

            @Override
            public Object call() throws Exception {
                AsyncTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nJP).set(true);
                Process.setThreadPriority(10);
                Object object0 = this.nJP.doInBackground(this.mParams);
                return this.nJP.postResult(object0);
            }
        };
        this.mFuture = new FutureTask(this.nJM) {
            final AsyncTask nJP;

            @Override
            protected void done() {
            }
        };
    }

    public final AsyncTask O0(Object[] arr_object) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AsyncTask asyncTask0, Object object0) {
        asyncTask0.postResultIfNotInvoked(object0);
    }

    public final AsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Executor executor0, Object[] arr_object) {
    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AsyncTask asyncTask0) {
    }

    public final boolean cancel(boolean z) {
    }

    protected abstract Object doInBackground(Object[] arg1);

    public final Status ewG() {
    }

    static int[] ewH() {
    }

    public static void execute(Runnable runnable0) {
    }

    private void finish(Object object0) {
    }

    public final Object get() throws InterruptedException, ExecutionException {
    }

    public final Object get(long v, TimeUnit timeUnit0) throws InterruptedException, ExecutionException, TimeoutException {
    }

    public static void init() {
        AsyncTask.nJL.getLooper();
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
        if(!this.mTaskInvoked.get()) {
            this.postResult(object0);
        }
    }

    protected final void publishProgress(Object[] arr_object) {
    }

    public static void setDefaultExecutor(Executor executor0) {
    }

    class net.tsz.afinal.core.AsyncTask.1 implements ThreadFactory {
        private final AtomicInteger mCount;

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }

}

