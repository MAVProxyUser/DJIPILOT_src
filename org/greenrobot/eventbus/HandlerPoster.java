package org.greenrobot.eventbus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

final class HandlerPoster extends Handler {
    private final EventBus eventBus;
    private boolean handlerActive;
    private final int maxMillisInsideHandleMessage;
    private final PendingPostQueue queue;

    HandlerPoster(EventBus eventBus0, Looper looper0, int v) {
    }

    void enqueue(Subscription subscription0, Object object0) {
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
    }
}

