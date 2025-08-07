package com.dji.industry.pandora.thread;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

public final class StaticHandler extends Handler {
    public interface StaticHoler {
        boolean isFinished();
    }

    private final WeakReference ceP;
    private Handler.Callback ceQ;

    public StaticHandler(Looper looper0, StaticHoler staticHandler$StaticHoler0, Handler.Callback handler$Callback0) {
        super(looper0);
        this.ceQ = null;
        this.ceP = new WeakReference(staticHandler$StaticHoler0);
        this.ceQ = handler$Callback0;
    }

    public StaticHandler(StaticHoler staticHandler$StaticHoler0, Handler.Callback handler$Callback0) {
        this(Looper.getMainLooper(), staticHandler$StaticHoler0, handler$Callback0);
    }

    @Override  // android.os.Handler
    public void dispatchMessage(Message message0) {
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
    }
}

