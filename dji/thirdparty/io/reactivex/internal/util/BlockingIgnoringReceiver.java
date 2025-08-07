package dji.thirdparty.io.reactivex.internal.util;

import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;
import java.util.concurrent.CountDownLatch;

public final class BlockingIgnoringReceiver extends CountDownLatch implements Action, Consumer {
    public Throwable error;

    @Override  // dji.thirdparty.io.reactivex.functions.Consumer
    public void accept(Object object0) throws Exception {
        this.accept(((Throwable)object0));
    }

    public void accept(Throwable throwable0) {
        this.error = throwable0;
        this.countDown();
    }

    @Override  // dji.thirdparty.io.reactivex.functions.Action
    public void run() {
    }
}

