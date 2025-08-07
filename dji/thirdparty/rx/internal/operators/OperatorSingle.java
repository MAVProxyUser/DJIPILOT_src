package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import java.util.concurrent.atomic.AtomicBoolean;

public final class OperatorSingle implements Operator {
    static class Holder {
        static final OperatorSingle INSTANCE;

        static {
            Holder.INSTANCE = new OperatorSingle();
        }
    }

    static final class ParentSubscriber extends Subscriber {
        private final Subscriber child;
        private final Object defaultValue;
        private final boolean hasDefaultValue;
        private boolean hasTooManyElements;
        private boolean isNonEmpty;
        private Object value;

        ParentSubscriber(Subscriber subscriber0, boolean z, Object object0) {
            this.isNonEmpty = false;
            this.hasTooManyElements = false;
            this.child = subscriber0;
            this.hasDefaultValue = z;
            this.defaultValue = object0;
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        void requestMore(long v) {
        }
    }

    private final Object defaultValue;
    private final boolean hasDefaultValue;

    OperatorSingle() {
    }

    public OperatorSingle(Object object0) {
        this(true, object0);
    }

    private OperatorSingle(boolean z, Object object0) {
    }

    public Subscriber call(Subscriber subscriber0) {
        Subscriber subscriber1 = new ParentSubscriber(subscriber0, this.hasDefaultValue, this.defaultValue);
        subscriber0.setProducer(new Producer(((ParentSubscriber)subscriber1)) {
            private final AtomicBoolean requestedTwo;
            final ParentSubscriber val$parent;

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        });
        subscriber0.add(subscriber1);
        return subscriber1;
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }

    public static OperatorSingle instance() {
    }
}

