package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SizeReadyCallback;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class RequestFutureTarget implements FutureTarget, Runnable {
    static class Waiter {
        public void Illlllllllllll(Object object0) {
            object0.notifyAll();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, long v) throws InterruptedException {
        }
    }

    private static final Waiter bAV;
    private final boolean bAW;
    private final Waiter bAX;
    private Request bAY;
    private boolean bAZ;
    private boolean bBa;
    private boolean bqc;
    private Exception exception;
    private final int height;
    private final Handler mainHandler;
    private Object resource;
    private final int width;

    static {
        RequestFutureTarget.bAV = new Waiter();
    }

    public RequestFutureTarget(Handler handler0, int v, int v1) {
        this(handler0, v, v1, true, RequestFutureTarget.bAV);
    }

    RequestFutureTarget(Handler handler0, int v, int v1, boolean z, Waiter requestFutureTarget$Waiter0) {
    }

    @Override  // com.bumptech.glide.request.target.Target
    public Request DA() {
    }

    @Override  // com.bumptech.glide.request.target.Target
    public void Kkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.request.target.Target
    public void Kkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.request.target.Target
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Request request0) {
    }

    private Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) throws ExecutionException, InterruptedException, TimeoutException {
    }

    @Override  // com.bumptech.glide.request.target.Target
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SizeReadyCallback sizeReadyCallback0) {
    }

    @Override  // com.bumptech.glide.request.target.Target
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0, Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.request.target.Target
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, GlideAnimation glideAnimation0) {
    }

    @Override
    public boolean cancel(boolean z) {
    }

    @Override  // com.bumptech.glide.request.FutureTarget
    public void clear() {
    }

    @Override
    public Object get() throws InterruptedException, ExecutionException {
    }

    @Override
    public Object get(long v, TimeUnit timeUnit0) throws InterruptedException, ExecutionException, TimeoutException {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long.valueOf(timeUnit0.toMillis(v)));
    }

    @Override
    public boolean isCancelled() {
    }

    @Override
    public boolean isDone() {
        __monitor_enter(this);
        __monitor_exit(this);
        return (this.bqc) || (this.bAZ);
    }

    @Override  // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override  // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
    }

    @Override  // com.bumptech.glide.manager.LifecycleListener
    public void onStop() {
    }

    @Override
    public void run() {
    }
}

