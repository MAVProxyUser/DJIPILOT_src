package dji.thirdparty.io.reactivex.internal.util;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.CountDownLatch;

public final class BlockingHelper {
    public static void awaitForComplete(CountDownLatch countDownLatch0, Disposable disposable0) {
        if(countDownLatch0.getCount() == 0L) {
            return;
        }
        try {
            countDownLatch0.await();
            return;
        }
        catch(InterruptedException interruptedException0) {
            disposable0.dispose();
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for subscription to complete.", interruptedException0);
        }
    }
}

