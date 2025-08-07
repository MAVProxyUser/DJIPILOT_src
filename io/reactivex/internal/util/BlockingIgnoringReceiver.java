package io.reactivex.internal.util;

import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.CountDownLatch;

public final class BlockingIgnoringReceiver extends CountDownLatch implements Action, Consumer {
    public Throwable error;

    @Override  // io.reactivex.functions.Consumer
    public void accept(Object object0) throws Exception {
    }

    public void accept(Throwable throwable0) {
    }

    @Override  // io.reactivex.functions.Action
    public void run() {
    }
}

