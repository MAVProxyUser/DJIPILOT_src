package dji.thirdparty.io.reactivex.subjects;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate;
import dji.thirdparty.io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;

final class SerializedSubject extends Subject implements NonThrowingPredicate {
    final Subject actual;
    volatile boolean done;
    boolean emitting;
    AppendOnlyLinkedArrayList queue;

    SerializedSubject(Subject subject0) {
    }

    void emitLoop() {
        AppendOnlyLinkedArrayList appendOnlyLinkedArrayList0;
        while(true) {
            __monitor_enter(this);
            try {
                appendOnlyLinkedArrayList0 = this.queue;
                if(appendOnlyLinkedArrayList0 == null) {
                    this.emitting = false;
                    __monitor_exit(this);
                    return;
                }
                this.queue = null;
                __monitor_exit(this);
            }
            catch(Throwable throwable0) {
                break;
            }
            appendOnlyLinkedArrayList0.forEachWhile(this);
        }
        __monitor_exit(this);
        throw throwable0;
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public Throwable getThrowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasThrowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
        if(this.done) {
            return;
        }
        synchronized(this) {
            if(this.done) {
                return;
            }
            this.done = true;
            if(this.emitting) {
                AppendOnlyLinkedArrayList appendOnlyLinkedArrayList0 = this.queue;
                if(appendOnlyLinkedArrayList0 == null) {
                    appendOnlyLinkedArrayList0 = new AppendOnlyLinkedArrayList(4);
                    this.queue = appendOnlyLinkedArrayList0;
                }
                appendOnlyLinkedArrayList0.add(NotificationLite.complete());
                return;
            }
            this.emitting = true;
        }
        this.actual.onComplete();
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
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
        this.actual.onSubscribe(disposable0);
        this.emitLoop();
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.AppendOnlyLinkedArrayList$NonThrowingPredicate
    public boolean test(Object object0) {
        return NotificationLite.acceptFull(object0, this.actual);
    }
}

