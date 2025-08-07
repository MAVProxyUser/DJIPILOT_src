package com.mapzen.android.lost.internal;

import android.os.Handler;
import android.os.Looper;

class AndroidHandlerFactory implements HandlerFactory {
    @Override  // com.mapzen.android.lost.internal.HandlerFactory
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Looper looper0, Runnable runnable0) {
        new Handler(looper0).post(runnable0);
    }
}

