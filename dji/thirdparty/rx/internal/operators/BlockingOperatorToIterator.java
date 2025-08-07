package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Notification;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.internal.util.RxRingBuffer;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.BlockingQueue;

public final class BlockingOperatorToIterator {
    public static final class SubscriberIterator extends Subscriber implements Iterator {
        static final int LIMIT;
        private Notification buf;
        private final BlockingQueue notifications;
        private int received;

        static {
            SubscriberIterator.LIMIT = RxRingBuffer.SIZE * 3 / 4;
        }

        @Override
        public boolean hasNext() {
            if(this.buf == null) {
                this.buf = this.take();
                ++this.received;
                int v = this.received;
                if(v >= SubscriberIterator.LIMIT) {
                    this.request(((long)v));
                    this.received = 0;
                }
            }
            if(!this.buf.isOnError()) {
                return this.buf.isOnCompleted() ^ 1;
            }
            throw Exceptions.propagate(this.buf.getThrowable());
        }

        @Override
        public Object next() {
            if(this.hasNext()) {
                Object object0 = this.buf.getValue();
                this.buf = null;
                return object0;
            }
            throw new NoSuchElementException();
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        public void onNext(Notification notification0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
            this.onNext(((Notification)object0));
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void onStart() {
        }

        @Override
        public void remove() {
        }

        private Notification take() {
        }
    }

    public static Iterator toIterator(Observable observable0) {
    }
}

