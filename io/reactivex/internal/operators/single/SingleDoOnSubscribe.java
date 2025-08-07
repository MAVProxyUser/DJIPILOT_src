package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

public final class SingleDoOnSubscribe extends Single {
    static final class DoOnSubscribeSingleObserver implements SingleObserver {
        boolean done;
        final SingleObserver downstream;
        final Consumer onSubscribe;

        DoOnSubscribeSingleObserver(SingleObserver singleObserver0, Consumer consumer0) {
            this.downstream = singleObserver0;
            this.onSubscribe = consumer0;
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
            if(this.done) {
                return;
            }
            this.downstream.onSuccess(object0);
        }
    }

    final Consumer onSubscribe;
    final SingleSource source;

    public SingleDoOnSubscribe(SingleSource singleSource0, Consumer consumer0) {
        this.source = singleSource0;
        this.onSubscribe = consumer0;
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        DoOnSubscribeSingleObserver singleDoOnSubscribe$DoOnSubscribeSingleObserver0 = new DoOnSubscribeSingleObserver(singleObserver0, this.onSubscribe);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleDoOnSubscribe$DoOnSubscribeSingleObserver0);
    }
}

