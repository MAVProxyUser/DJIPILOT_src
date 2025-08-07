package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import java.util.concurrent.atomic.AtomicBoolean;

public final class OperatorElementAt implements Operator {
    static class InnerProducer extends AtomicBoolean implements Producer {
        final Producer actual;
        private static final long serialVersionUID;

        public InnerProducer(Producer producer0) {
            this.actual = producer0;
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
            int v1 = Long.compare(v, 0L);
            if(v1 >= 0) {
                if(v1 > 0 && (this.compareAndSet(false, true))) {
                    this.actual.request(0x7FFFFFFFFFFFFFFFL);
                }
                return;
            }
            throw new IllegalArgumentException("n >= 0 required");
        }
    }

    final Object defaultValue;
    final boolean hasDefault;
    final int index;

    public OperatorElementAt(int v) {
    }

    public OperatorElementAt(int v, Object object0) {
        this(v, object0, true);
    }

    private OperatorElementAt(int v, Object object0, boolean z) {
    }

    public Subscriber call(Subscriber subscriber0) {
        Subscriber subscriber1 = new Subscriber(subscriber0) {
            private int currentIndex;
            final Subscriber val$child;

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                int v = this.currentIndex;
                this.currentIndex = v + 1;
                if(v == OperatorElementAt.this.index) {
                    this.val$child.onNext(object0);
                    this.val$child.onCompleted();
                    this.unsubscribe();
                }
            }

            @Override  // dji.thirdparty.rx.Subscriber
            public void setProducer(Producer producer0) {
            }
        };
        subscriber0.add(subscriber1);
        return subscriber1;
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
        return this.call(((Subscriber)object0));
    }
}

