package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;

final class SerializedSubject extends Subject implements NonThrowingPredicate {
    volatile boolean done;
    boolean emitting;
    final Subject nqd;
    AppendOnlyLinkedArrayList queue;

    SerializedSubject(Subject subject0) {
    }

    void emitLoop() {
    }

    @Override  // io.reactivex.subjects.Subject
    public Throwable getThrowable() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasComplete() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasThrowable() {
    }

    @Override  // io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // io.reactivex.Observer
    public void onError(Throwable throwable0) {
        int v;
        if(this.done) {
            RxJavaPlugins.onError(throwable0);
            return;
        }
        synchronized(this) {
            if(this.done) {
                v = 1;
            }
            else {
                this.done = true;
                if(this.emitting) {
                    AppendOnlyLinkedArrayList appendOnlyLinkedArrayList0 = this.queue;
                    if(appendOnlyLinkedArrayList0 == null) {
                        appendOnlyLinkedArrayList0 = new AppendOnlyLinkedArrayList(4);
                        this.queue = appendOnlyLinkedArrayList0;
                    }
                    appendOnlyLinkedArrayList0.setFirst(NotificationLite.error(throwable0));
                    return;
                }
                v = 0;
                this.emitting = true;
            }
        }
        if(v != 0) {
            RxJavaPlugins.onError(throwable0);
            return;
        }
        this.nqd.onError(throwable0);
    }

    @Override  // io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
        int v = 1;
        if(!this.done) {
            synchronized(this) {
                if(!this.done) {
                    if(this.emitting) {
                        AppendOnlyLinkedArrayList appendOnlyLinkedArrayList0 = this.queue;
                        if(appendOnlyLinkedArrayList0 == null) {
                            appendOnlyLinkedArrayList0 = new AppendOnlyLinkedArrayList(4);
                            this.queue = appendOnlyLinkedArrayList0;
                        }
                        appendOnlyLinkedArrayList0.add(NotificationLite.disposable(disposable0));
                        return;
                    }
                    this.emitting = true;
                    v = 0;
                }
            }
        }
        if(v != 0) {
            disposable0.dispose();
            return;
        }
        this.nqd.onSubscribe(disposable0);
        this.emitLoop();
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }

    @Override  // io.reactivex.internal.util.AppendOnlyLinkedArrayList$NonThrowingPredicate
    public boolean test(Object object0) {
    }
}

