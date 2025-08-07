package dji.common.util;

import java.util.concurrent.CountDownLatch;

public class LatchHelper {
    private CountDownLatch latch;
    private static LatchHelper uniqueInstance;

    static {
    }

    public LatchHelper() {
        this.latch = null;
    }

    public void countDownLatch() {
    }

    public static LatchHelper getInstance() {
    }

    public void setUpLatch(int v) {
        synchronized(this) {
            this.latch = new CountDownLatch(v);
        }
    }

    public void waitForLatch(long v) {
    }
}

