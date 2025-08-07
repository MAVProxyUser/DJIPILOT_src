package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public final class OperatorToMultimap implements Operator {
    public static final class DefaultMultimapCollectionFactory implements Func1 {
        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
        }

        public Collection call(Object object0) {
        }
    }

    public static final class DefaultToMultimapFactory implements Func0 {
        @Override  // dji.thirdparty.rx.functions.Func0
        public Object call() {
        }

        public Map call() {
            return new HashMap();
        }
    }

    final Func1 collectionFactory;
    final Func1 keySelector;
    private final Func0 mapFactory;
    final Func1 valueSelector;

    public OperatorToMultimap(Func1 func10, Func1 func11) {
        this(func10, func11, new DefaultToMultimapFactory(), new DefaultMultimapCollectionFactory());
    }

    public OperatorToMultimap(Func1 func10, Func1 func11, Func0 func00) {
    }

    public OperatorToMultimap(Func1 func10, Func1 func11, Func0 func00, Func1 func12) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorToMultimap.1 extends Subscriber {
            private Map map;
            final Map val$fLocalMap;
            final Subscriber val$subscriber;

            dji.thirdparty.rx.internal.operators.OperatorToMultimap.1(OperatorToMultimap operatorToMultimap0, Subscriber subscriber0, Map map0, Subscriber subscriber1) {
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

            @Override  // dji.thirdparty.rx.Subscriber
            public void onStart() {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

