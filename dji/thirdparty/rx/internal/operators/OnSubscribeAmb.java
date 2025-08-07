package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;

public final class OnSubscribeAmb implements OnSubscribe {
    static final class AmbSubscriber extends Subscriber {
        private boolean chosen;
        private final Selection selection;
        private final Subscriber subscriber;

        AmbSubscriber(long v, Subscriber subscriber0, Selection onSubscribeAmb$Selection0) {
        }

        static void access$100(AmbSubscriber onSubscribeAmb$AmbSubscriber0, long v) {
            onSubscribeAmb$AmbSubscriber0.requestMore(v);
        }

        private boolean isSelected() {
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

        private void requestMore(long v) {
        }
    }

    static class Selection {
        final Collection ambSubscribers;
        final AtomicReference choice;

        private Selection() {
        }

        Selection(dji.thirdparty.rx.internal.operators.OnSubscribeAmb.1 onSubscribeAmb$10) {
        }

        public void unsubscribeLosers() {
        }

        public void unsubscribeOthers(AmbSubscriber onSubscribeAmb$AmbSubscriber0) {
        }
    }

    final Iterable sources;

    private OnSubscribeAmb(Iterable iterable0) {
        this.sources = iterable0;
    }

    public static OnSubscribe amb(Observable observable0, Observable observable1) {
    }

    public static OnSubscribe amb(Observable observable0, Observable observable1, Observable observable2) {
    }

    public static OnSubscribe amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3) {
    }

    public static OnSubscribe amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4) {
    }

    public static OnSubscribe amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5) {
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(observable0);
        arrayList0.add(observable1);
        arrayList0.add(observable2);
        arrayList0.add(observable3);
        arrayList0.add(observable4);
        arrayList0.add(observable5);
        return OnSubscribeAmb.amb(arrayList0);
    }

    public static OnSubscribe amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6) {
    }

    public static OnSubscribe amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7) {
    }

    public static OnSubscribe amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7, Observable observable8) {
    }

    public static OnSubscribe amb(Iterable iterable0) {
        return new OnSubscribeAmb(iterable0);
    }

    public void call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OnSubscribeAmb.2 implements Producer {
            final AtomicReference val$choice;
            final Selection val$selection;

            dji.thirdparty.rx.internal.operators.OnSubscribeAmb.2(OnSubscribeAmb onSubscribeAmb0, AtomicReference atomicReference0, Selection onSubscribeAmb$Selection0) {
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
                AmbSubscriber onSubscribeAmb$AmbSubscriber0 = (AmbSubscriber)this.val$choice.get();
                if(onSubscribeAmb$AmbSubscriber0 != null) {
                    AmbSubscriber.access$100(onSubscribeAmb$AmbSubscriber0, v);
                    return;
                }
                for(Object object0: this.val$selection.ambSubscribers) {
                    AmbSubscriber onSubscribeAmb$AmbSubscriber1 = (AmbSubscriber)object0;
                    if(onSubscribeAmb$AmbSubscriber1.isUnsubscribed()) {
                        continue;
                    }
                    if(this.val$choice.get() == onSubscribeAmb$AmbSubscriber1) {
                        AmbSubscriber.access$100(onSubscribeAmb$AmbSubscriber1, v);
                        return;
                    }
                    AmbSubscriber.access$100(onSubscribeAmb$AmbSubscriber1, v);
                }
            }
        }


        class dji.thirdparty.rx.internal.operators.OnSubscribeAmb.1 implements Action0 {
            final AtomicReference val$choice;
            final Selection val$selection;

            dji.thirdparty.rx.internal.operators.OnSubscribeAmb.1(OnSubscribeAmb onSubscribeAmb0, AtomicReference atomicReference0, Selection onSubscribeAmb$Selection0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }

    static void unsubscribeAmbSubscribers(Collection collection0) {
    }
}

