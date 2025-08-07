package okhttp3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.Util;

public final class Dispatcher {
    static final boolean $assertionsDisabled;
    private ExecutorService executorService;
    private Runnable idleCallback;
    private int maxRequests;
    private int maxRequestsPerHost;
    private final Deque readyAsyncCalls;
    private final Deque runningAsyncCalls;
    private final Deque runningSyncCalls;

    static {
    }

    public Dispatcher() {
    }

    public Dispatcher(ExecutorService executorService0) {
    }

    public void cancelAll() {
        synchronized(this) {
            for(Object object0: this.readyAsyncCalls) {
                ((AsyncCall)object0).get().cancel();
            }
            for(Object object1: this.runningAsyncCalls) {
                ((AsyncCall)object1).get().cancel();
            }
            for(Object object2: this.runningSyncCalls) {
                ((RealCall)object2).cancel();
            }
        }
    }

    void enqueue(AsyncCall realCall$AsyncCall0) {
    }

    void executed(RealCall realCall0) {
    }

    public ExecutorService executorService() {
        ExecutorService executorService0;
        synchronized(this) {
            if(this.executorService == null) {
                this.executorService = new ThreadPoolExecutor(0, 0x7FFFFFFF, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp Dispatcher", false));
            }
            executorService0 = this.executorService;
        }
        return executorService0;
    }

    private void finished(Deque deque0, Object object0) {
    }

    void finished(AsyncCall realCall$AsyncCall0) {
        this.finished(this.runningAsyncCalls, realCall$AsyncCall0);
    }

    void finished(RealCall realCall0) {
    }

    public int getMaxRequests() {
    }

    public int getMaxRequestsPerHost() {
    }

    private boolean promoteAndExecute() {
    }

    public List queuedCalls() {
    }

    public int queuedCallsCount() {
    }

    public List runningCalls() {
        List list0;
        synchronized(this) {
            ArrayList arrayList0 = new ArrayList();
            arrayList0.addAll(this.runningSyncCalls);
            for(Object object0: this.runningAsyncCalls) {
                arrayList0.add(((AsyncCall)object0).get());
            }
            list0 = Collections.unmodifiableList(arrayList0);
        }
        return list0;
    }

    public int runningCallsCount() {
    }

    private int runningCallsForHost(AsyncCall realCall$AsyncCall0) {
    }

    public void setIdleCallback(Runnable runnable0) {
    }

    public void setMaxRequests(int v) {
    }

    public void setMaxRequestsPerHost(int v) {
    }
}

