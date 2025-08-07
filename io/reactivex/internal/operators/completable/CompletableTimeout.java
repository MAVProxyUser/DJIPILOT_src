package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

public final class CompletableTimeout extends Completable {
    final class DisposeTask implements Runnable {
        final class DisposeObserver implements CompletableObserver {
            final DisposeTask niW;

            DisposeObserver(DisposeTask completableTimeout$DisposeTask0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
                this.niW.set.dispose();
                this.niW.downstream.onComplete();
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
                this.niW.set.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            }
        }

        final CompletableObserver downstream;
        final CompletableTimeout niV;
        private final AtomicBoolean once;
        final CompositeDisposable set;

        DisposeTask(CompletableTimeout completableTimeout0, AtomicBoolean atomicBoolean0, CompositeDisposable compositeDisposable0, CompletableObserver completableObserver0) {
        }

        @Override
        public void run() {
            if(this.once.compareAndSet(false, true)) {
                this.set.clear();
                if(this.niV.other == null) {
                    this.downstream.onError(new TimeoutException(ExceptionHelper.Kkkkkkkkkkkkkkkkkkkkkkk(this.niV.timeout, this.niV.unit)));
                    return;
                }
                DisposeObserver completableTimeout$DisposeTask$DisposeObserver0 = new DisposeObserver(this);
                this.niV.other.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completableTimeout$DisposeTask$DisposeObserver0);
            }
        }
    }

    static final class TimeOutObserver implements CompletableObserver {
        private final CompletableObserver downstream;
        private final AtomicBoolean once;
        private final CompositeDisposable set;

        TimeOutObserver(CompositeDisposable compositeDisposable0, AtomicBoolean atomicBoolean0, CompletableObserver completableObserver0) {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final CompletableSource other;
    final Scheduler scheduler;
    final CompletableSource source;
    final long timeout;
    final TimeUnit unit;

    public CompletableTimeout(CompletableSource completableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, CompletableSource completableSource1) {
        this.source = completableSource0;
        this.timeout = v;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
        this.other = completableSource1;
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

