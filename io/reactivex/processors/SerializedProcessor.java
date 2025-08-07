package io.reactivex.processors;

import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

final class SerializedProcessor extends FlowableProcessor {
    volatile boolean done;
    boolean emitting;
    final FlowableProcessor npD;
    AppendOnlyLinkedArrayList queue;

    SerializedProcessor(FlowableProcessor flowableProcessor0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    void emitLoop() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
        return this.npD.getThrowable();
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
        return this.npD.hasSubscribers();
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        synchronized(this) {
            if(this.done) {
                return;
            }
            if(this.emitting) {
                AppendOnlyLinkedArrayList appendOnlyLinkedArrayList0 = this.queue;
                if(appendOnlyLinkedArrayList0 == null) {
                    appendOnlyLinkedArrayList0 = new AppendOnlyLinkedArrayList(4);
                    this.queue = appendOnlyLinkedArrayList0;
                }
                appendOnlyLinkedArrayList0.add(NotificationLite.next(object0));
                return;
            }
            this.emitting = true;
        }
        this.npD.onNext(object0);
        this.emitLoop();
    }

    @Override  // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }
}

