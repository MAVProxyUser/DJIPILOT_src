package org.greenrobot.greendao.async;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.DaoLog;
import org.greenrobot.greendao.database.Database;

class AsyncOperationExecutor implements Handler.Callback, Runnable {
    private int countOperationsCompleted;
    private int countOperationsEnqueued;
    private volatile boolean executorRunning;
    private static ExecutorService executorService;
    private Handler handlerMainThread;
    private int lastSequenceNumber;
    private volatile AsyncOperationListener listener;
    private volatile AsyncOperationListener listenerMainThread;
    private volatile int maxOperationCountToMerge;
    private final BlockingQueue queue;
    private volatile int waitForMergeMillis;

    static {
        AsyncOperationExecutor.executorService = Executors.newCachedThreadPool();
    }

    AsyncOperationExecutor() {
        this.queue = new LinkedBlockingQueue();
        this.maxOperationCountToMerge = 50;
        this.waitForMergeMillis = 50;
    }

    public void enqueue(AsyncOperation asyncOperation0) {
    }

    private void executeOperation(AsyncOperation asyncOperation0) {
    }

    private void executeOperationAndPostCompleted(AsyncOperation asyncOperation0) {
    }

    private void executeTransactionCallable(AsyncOperation asyncOperation0) throws Exception {
    }

    private void executeTransactionRunnable(AsyncOperation asyncOperation0) {
    }

    public AsyncOperationListener getListener() {
    }

    public AsyncOperationListener getListenerMainThread() {
        return this.listenerMainThread;
    }

    public int getMaxOperationCountToMerge() {
    }

    public int getWaitForMergeMillis() {
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    private void handleOperationCompleted(AsyncOperation asyncOperation0) {
        asyncOperation0.setCompleted();
        AsyncOperationListener asyncOperationListener0 = this.listener;
        if(asyncOperationListener0 != null) {
            asyncOperationListener0.onAsyncOperationCompleted(asyncOperation0);
        }
        if(this.listenerMainThread != null) {
            if(this.handlerMainThread == null) {
                this.handlerMainThread = new Handler(Looper.getMainLooper(), this);
            }
            Message message0 = this.handlerMainThread.obtainMessage(1, asyncOperation0);
            this.handlerMainThread.sendMessage(message0);
        }
        synchronized(this) {
            ++this.countOperationsCompleted;
            if(this.countOperationsCompleted == this.countOperationsEnqueued) {
                this.notifyAll();
            }
            return;
        }
    }

    public boolean isCompleted() {
    }

    private void mergeTxAndExecute(AsyncOperation asyncOperation0, AsyncOperation asyncOperation1) {
        boolean z1;
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(asyncOperation0);
        arrayList0.add(asyncOperation1);
        Database database0 = asyncOperation0.getDatabase();
        database0.beginTransaction();
        boolean z = false;
        int v = 0;
        try {
            while(true) {
            label_7:
                z1 = true;
                if(v >= arrayList0.size()) {
                    goto label_35;
                }
                AsyncOperation asyncOperation2 = (AsyncOperation)arrayList0.get(v);
                this.executeOperation(asyncOperation2);
                if(asyncOperation2.isFailed()) {
                    z1 = false;
                    goto label_36;
                }
                if(v != arrayList0.size() - 1) {
                    break;
                }
                AsyncOperation asyncOperation3 = (AsyncOperation)this.queue.peek();
                if(v < this.maxOperationCountToMerge && (asyncOperation2.isMergeableWith(asyncOperation3))) {
                    AsyncOperation asyncOperation4 = (AsyncOperation)this.queue.remove();
                    if(asyncOperation4 == asyncOperation3) {
                        arrayList0.add(asyncOperation4);
                        break;
                    }
                    throw new DaoException("Internal error: peeked op did not match removed op");
                }
                database0.setTransactionSuccessful();
                goto label_36;
            }
        }
        catch(Throwable throwable0) {
            try {
                database0.endTransaction();
            }
            catch(RuntimeException runtimeException0) {
                DaoLog.i(("Async transaction could not be ended, success so far was: " + false), runtimeException0);
            }
            throw throwable0;
        }
        ++v;
        goto label_7;
    label_35:
        z1 = false;
        try {
        label_36:
            database0.endTransaction();
        }
        catch(RuntimeException runtimeException1) {
            DaoLog.i(("Async transaction could not be ended, success so far was: " + z1), runtimeException1);
            goto label_43;
        }
        z = z1;
    label_43:
        if(z) {
            int v1 = arrayList0.size();
            for(Object object0: arrayList0) {
                ((AsyncOperation)object0).mergedOperationsCount = v1;
                this.handleOperationCompleted(((AsyncOperation)object0));
            }
        }
        else {
            DaoLog.i("Reverted merged transaction because one of the operations failed. Executing operations one by one instead...");
            for(Object object1: arrayList0) {
                ((AsyncOperation)object1).reset();
                this.executeOperationAndPostCompleted(((AsyncOperation)object1));
            }
        }
    }

    @Override
    public void run() {
    }

    public void setListener(AsyncOperationListener asyncOperationListener0) {
        this.listener = asyncOperationListener0;
    }

    public void setListenerMainThread(AsyncOperationListener asyncOperationListener0) {
    }

    public void setMaxOperationCountToMerge(int v) {
    }

    public void setWaitForMergeMillis(int v) {
    }

    public void waitForCompletion() {
    }

    public boolean waitForCompletion(int v) {
    }

    class org.greenrobot.greendao.async.AsyncOperationExecutor.1 {
        static final int[] $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType;

        static {
        }
    }

}

