package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func2;
import dji.thirdparty.rx.internal.producers.SingleDelayedProducer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class OperatorToObservableSortedList implements Operator {
    static class DefaultComparableFunction implements Comparator {
        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    private static Comparator DEFAULT_SORT_FUNCTION;
    final int initialCapacity;
    final Comparator sortFunction;

    static {
    }

    public OperatorToObservableSortedList(int v) {
    }

    public OperatorToObservableSortedList(Func2 func20, int v) {

        class dji.thirdparty.rx.internal.operators.OperatorToObservableSortedList.1 implements Comparator {
            final Func2 val$sortFunction;

            dji.thirdparty.rx.internal.operators.OperatorToObservableSortedList.1(Func2 func20) {
                OperatorToObservableSortedList.this = operatorToObservableSortedList0;
                this.val$sortFunction = func20;
                super();
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorToObservableSortedList.2 extends Subscriber {
            boolean completed;
            List list;
            final Subscriber val$child;
            final SingleDelayedProducer val$producer;

            dji.thirdparty.rx.internal.operators.OperatorToObservableSortedList.2(SingleDelayedProducer singleDelayedProducer0, Subscriber subscriber0) {
                OperatorToObservableSortedList.this = operatorToObservableSortedList0;
                this.val$producer = singleDelayedProducer0;
                this.val$child = subscriber0;
                super();
                this.list = new ArrayList(OperatorToObservableSortedList.this.initialCapacity);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
                if(!this.completed) {
                    this.completed = true;
                    List list0 = this.list;
                    this.list = null;
                    try {
                        Collections.sort(list0, OperatorToObservableSortedList.this.sortFunction);
                    }
                    catch(Throwable throwable0) {
                        Exceptions.throwOrReport(throwable0, this);
                        return;
                    }
                    this.val$producer.setValue(list0);
                    return;
                }
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                if(!this.completed) {
                    this.list.add(object0);
                }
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

