package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableWindowBoundarySelector extends AbstractFlowableWithUpstream {
    static final class OperatorWindowBoundaryCloseSubscriber extends DisposableSubscriber {
        boolean done;
        final WindowBoundaryMainSubscriber nkx;
        final UnicastProcessor nky;

        OperatorWindowBoundaryCloseSubscriber(WindowBoundaryMainSubscriber flowableWindowBoundarySelector$WindowBoundaryMainSubscriber0, UnicastProcessor unicastProcessor0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.nkx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    static final class OperatorWindowBoundaryOpenSubscriber extends DisposableSubscriber {
        final WindowBoundaryMainSubscriber nkx;

        OperatorWindowBoundaryOpenSubscriber(WindowBoundaryMainSubscriber flowableWindowBoundarySelector$WindowBoundaryMainSubscriber0) {
            this.nkx = flowableWindowBoundarySelector$WindowBoundaryMainSubscriber0;
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    static final class WindowBoundaryMainSubscriber extends QueueDrainSubscriber implements Subscription {
        final AtomicReference boundary;
        final int bufferSize;
        final Publisher nkv;
        final Function nkw;
        final CompositeDisposable nkz;
        Subscription upstream;
        final AtomicLong windows;
        final List ws;

        WindowBoundaryMainSubscriber(Subscriber subscriber0, Publisher publisher0, Function function0, int v) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OperatorWindowBoundaryCloseSubscriber flowableWindowBoundarySelector$OperatorWindowBoundaryCloseSubscriber0) {
        }

        @Override  // io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Object object0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
        }

        void dispose() {
        }

        void drainLoop() {
            Publisher publisher0;
            Object object0;
            SimplePlainQueue simplePlainQueue0 = this.queue;
            Subscriber subscriber0 = this.downstream;
            List list0 = this.ws;
            int v = 1;
            while(true) {
            label_4:
                boolean z = this.done;
                object0 = simplePlainQueue0.poll();
                int v1 = object0 == null ? 1 : 0;
                if((z) && v1 != 0) {
                    this.dispose();
                    Throwable throwable0 = this.error;
                    if(throwable0 == null) {
                        for(Object object2: list0) {
                            ((UnicastProcessor)object2).onComplete();
                        }
                    }
                    else {
                        for(Object object1: list0) {
                            ((UnicastProcessor)object1).onError(throwable0);
                        }
                    }
                    list0.clear();
                    return;
                }
                if(v1 != 0) {
                    v = this.leave(-v);
                    if(v != 0) {
                        goto label_4;
                    }
                    return;
                }
                if(!(object0 instanceof WindowOperation)) {
                    break;
                }
                WindowOperation flowableWindowBoundarySelector$WindowOperation0 = (WindowOperation)object0;
                if(flowableWindowBoundarySelector$WindowOperation0.nky != null) {
                    if(!list0.remove(flowableWindowBoundarySelector$WindowOperation0.nky)) {
                        goto label_4;
                    }
                    flowableWindowBoundarySelector$WindowOperation0.nky.onComplete();
                    if(this.windows.decrementAndGet() != 0L) {
                        goto label_4;
                    }
                    this.dispose();
                    return;
                }
                if(this.cancelled) {
                    goto label_4;
                }
                UnicastProcessor unicastProcessor0 = UnicastProcessor.WC(this.bufferSize);
                long v2 = this.requested();
                if(v2 != 0L) {
                    list0.add(unicastProcessor0);
                    subscriber0.onNext(unicastProcessor0);
                    if(v2 != 0x7FFFFFFFFFFFFFFFL) {
                        this.produced(1L);
                    }
                    try {
                        publisher0 = (Publisher)ObjectHelper.requireNonNull(this.nkw.apply(flowableWindowBoundarySelector$WindowOperation0.open), "The publisher supplied is null");
                    }
                    catch(Throwable throwable1) {
                        this.cancelled = true;
                        subscriber0.onError(throwable1);
                        goto label_4;
                    }
                    OperatorWindowBoundaryCloseSubscriber flowableWindowBoundarySelector$OperatorWindowBoundaryCloseSubscriber0 = new OperatorWindowBoundaryCloseSubscriber(this, unicastProcessor0);
                    if(!this.nkz.Wwwwwwwwwwwwwwwwwwwwwwww(flowableWindowBoundarySelector$OperatorWindowBoundaryCloseSubscriber0)) {
                        goto label_4;
                    }
                    this.windows.getAndIncrement();
                    publisher0.subscribe(flowableWindowBoundarySelector$OperatorWindowBoundaryCloseSubscriber0);
                    goto label_4;
                }
                this.cancelled = true;
                subscriber0.onError(new MissingBackpressureException("Could not deliver new window due to lack of requests"));
            }
            Iterator iterator2 = list0.iterator();
            while(true) {
                if(!iterator2.hasNext()) {
                    goto label_4;
                }
                Object object3 = iterator2.next();
                ((UnicastProcessor)object3).onNext(NotificationLite.getValue(object0));
            }
        }

        void error(Throwable throwable0) {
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
            if(this.fastEnter()) {
                for(Object object1: this.ws) {
                    ((UnicastProcessor)object1).onNext(object0);
                }
                if(this.leave(-1) == 0) {
                    return;
                }
            }
            else {
                this.queue.offer(NotificationLite.next(object0));
                if(!this.enter()) {
                    return;
                }
            }
            this.drainLoop();
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        void open(Object object0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class WindowOperation {
        final UnicastProcessor nky;
        final Object open;

        WindowOperation(UnicastProcessor unicastProcessor0, Object object0) {
        }
    }

    final int bufferSize;
    final Publisher nkv;
    final Function nkw;

    public FlowableWindowBoundarySelector(Flowable flowable0, Publisher publisher0, Function function0, int v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

