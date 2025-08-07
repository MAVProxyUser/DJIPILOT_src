package androidx.core.provider;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class SelfDestructiveThread {
    public interface ReplyCallback {
        void Wwwwwwwwwwwww(Object arg1);
    }

    private final int Ls;
    private HandlerThread Ui;
    private int Uj;
    private static final int Uk;
    private static final int Ul;
    private final int Um;
    private final String Un;
    private Handler.Callback mCallback;
    private Handler mHandler;
    private final Object mLock;

    public SelfDestructiveThread(String s, int v, int v1) {
        this.mLock = new Object();
        this.mCallback = new Handler.Callback() {
            final SelfDestructiveThread Uo;

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        };
        this.Un = s;
        this.Ls = v;
        this.Um = v1;
        this.Uj = 0;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, int v) throws InterruptedException {

        class androidx.core.provider.SelfDestructiveThread.3 implements Runnable {
            final SelfDestructiveThread Uo;
            final AtomicReference Ut;
            final ReentrantLock Uv;
            final AtomicBoolean Uw;
            final Condition Ux;
            final Callable val$callable;

            androidx.core.provider.SelfDestructiveThread.3(AtomicReference atomicReference0, Callable callable0, ReentrantLock reentrantLock0, AtomicBoolean atomicBoolean0, Condition condition0) {
                SelfDestructiveThread.this = selfDestructiveThread0;
                this.Ut = atomicReference0;
                this.val$callable = callable0;
                this.Uv = reentrantLock0;
                this.Uw = atomicBoolean0;
                this.Ux = condition0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, ReplyCallback selfDestructiveThread$ReplyCallback0) {

        class androidx.core.provider.SelfDestructiveThread.2 implements Runnable {
            final SelfDestructiveThread Uo;
            final Handler Uq;
            final ReplyCallback Ur;
            final Callable val$callable;

            androidx.core.provider.SelfDestructiveThread.2(Callable callable0, Handler handler0, ReplyCallback selfDestructiveThread$ReplyCallback0) {
                SelfDestructiveThread.this = selfDestructiveThread0;
                this.val$callable = callable0;
                this.Uq = handler0;
                this.Ur = selfDestructiveThread$ReplyCallback0;
                super();
            }

            @Override
            public void run() {

                class androidx.core.provider.SelfDestructiveThread.2.1 implements Runnable {
                    final androidx.core.provider.SelfDestructiveThread.2 Us;
                    final Object val$result;

                    androidx.core.provider.SelfDestructiveThread.2.1(Object object0) {
                        androidx.core.provider.SelfDestructiveThread.2.this = selfDestructiveThread$20;
                        this.val$result = object0;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    public int gM() {
    }

    void gN() {
    }

    public boolean isRunning() {
    }

    private void post(Runnable runnable0) {
        Object object0 = this.mLock;
        synchronized(object0) {
            if(this.Ui == null) {
                this.Ui = new HandlerThread(this.Un, this.Ls);
                this.Ui.start();
                this.mHandler = new Handler(this.Ui.getLooper(), this.mCallback);
                ++this.Uj;
            }
            this.mHandler.removeMessages(0);
            this.mHandler.sendMessage(this.mHandler.obtainMessage(1, runnable0));
            return;
        }
    }
}

