package dji.thirdparty.okhttp3;

import java.util.Deque;
import java.util.List;
import java.util.concurrent.ExecutorService;

public final class Dispatcher {
    private ExecutorService executorService;
    private Runnable idleCallback;
    private int maxRequests;
    private int maxRequestsPerHost;
    private final Deque readyAsyncCalls;
    private final Deque runningAsyncCalls;
    private final Deque runningSyncCalls;

    public Dispatcher() {
    }

    public Dispatcher(ExecutorService executorService0) {
    }

    public void cancelAll() {
    }

    void enqueue(AsyncCall realCall$AsyncCall0) {
    }

    void executed(RealCall realCall0) {
    }

    public ExecutorService executorService() {
    }

    private void finished(Deque deque0, Object object0, boolean z) {
    }

    void finished(AsyncCall realCall$AsyncCall0) {
        this.finished(this.runningAsyncCalls, realCall$AsyncCall0, true);
    }

    void finished(RealCall realCall0) {
    }

    public int getMaxRequests() {
    }

    public int getMaxRequestsPerHost() {
    }

    private void promoteCalls() {
    }

    public List queuedCalls() {
    }

    public int queuedCallsCount() {
    }

    public List runningCalls() {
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

