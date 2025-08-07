package dji.thirdparty.rx.singles;

import dji.thirdparty.rx.Single;
import dji.thirdparty.rx.SingleSubscriber;
import dji.thirdparty.rx.internal.util.BlockingUtils;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

public class BlockingSingle {
    private final Single single;

    private BlockingSingle(Single single0) {
    }

    public static BlockingSingle from(Single single0) {
    }

    public Future toFuture() {
    }

    public Object value() {
        AtomicReference atomicReference0 = new AtomicReference();
        AtomicReference atomicReference1 = new AtomicReference();
        CountDownLatch countDownLatch0 = new CountDownLatch(1);
        dji.thirdparty.rx.singles.BlockingSingle.1 blockingSingle$10 = new SingleSubscriber(atomicReference0, countDownLatch0, atomicReference1) {
            final CountDownLatch val$latch;
            final AtomicReference val$returnException;
            final AtomicReference val$returnItem;

            {
                BlockingSingle.this = blockingSingle0;
                this.val$returnItem = atomicReference0;
                this.val$latch = countDownLatch0;
                this.val$returnException = atomicReference1;
                super();
            }

            @Override  // dji.thirdparty.rx.SingleSubscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.SingleSubscriber
            public void onSuccess(Object object0) {
                this.val$returnItem.set(object0);
                this.val$latch.countDown();
            }
        };
        BlockingUtils.awaitForComplete(countDownLatch0, this.single.subscribe(blockingSingle$10));
        Throwable throwable0 = (Throwable)atomicReference1.get();
        if(throwable0 != null) {
            throw (throwable0 instanceof RuntimeException) ? ((RuntimeException)throwable0) : new RuntimeException(throwable0);
        }
        return atomicReference0.get();
    }
}

