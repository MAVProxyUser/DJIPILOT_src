package com.dji.industry.pilot.proxy.rx.scheduler;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public class Rx2SchedulerProxy extends Scheduler {
    public static class RxWorkerProxy extends Worker implements Disposable {
        private final io.reactivex.Scheduler.Worker gnB;

        public RxWorkerProxy(io.reactivex.Scheduler.Worker scheduler$Worker0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public long now(TimeUnit timeUnit0) {
            return this.gnB.now(timeUnit0);
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedulePeriodically(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        }
    }

    private final io.reactivex.Scheduler gfD;

    public Rx2SchedulerProxy(io.reactivex.Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Worker createWorker() {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public long now(TimeUnit timeUnit0) {
        return this.gfD.now(timeUnit0);
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable scheduleDirect(Runnable runnable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable schedulePeriodicallyDirect(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public void shutdown() {
        this.gfD.shutdown();
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public void start() {
    }
}

