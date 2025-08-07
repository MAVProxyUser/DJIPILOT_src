package dji.midware.util;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class ResettableCountDownLatch {
    private volatile CountDownLatch latch;
    private final int lqJ;

    public ResettableCountDownLatch(int v) {
    }

    public void await() throws InterruptedException {
    }

    public boolean await(long v, TimeUnit timeUnit0) throws InterruptedException {
    }

    public void countDown() {
    }

    public void reset() {
        this.latch = new CountDownLatch(this.lqJ);
    }
}

