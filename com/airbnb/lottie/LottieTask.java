package com.airbnb.lottie;

import android.os.Handler;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

public class LottieTask {
    class LottieFutureTask extends FutureTask {
        final LottieTask bes;

        LottieFutureTask(LottieTask lottieTask0, Callable callable0) {
        }

        @Override
        protected void done() {
            if(this.isCancelled()) {
                return;
            }
            try {
                LottieResult lottieResult0 = (LottieResult)this.get();
                LottieTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bes, lottieResult0);
            }
            catch(ExecutionException | InterruptedException interruptedException0) {
                LottieResult lottieResult1 = new LottieResult(interruptedException0);
                LottieTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bes, lottieResult1);
            }
        }
    }

    public static Executor beo;
    private final Set bep;
    private final Set beq;
    private volatile LottieResult ber;
    private final Handler handler;

    static {
    }

    public LottieTask(Callable callable0) {
    }

    LottieTask(Callable callable0, boolean z) {
    }

    private void Kkkk(Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
    }

    public LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieListener lottieListener0) {
        synchronized(this) {
            this.beq.remove(lottieListener0);
        }
        return this;
    }

    public LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieListener lottieListener0) {
        synchronized(this) {
            if(this.ber != null && this.ber.getException() != null) {
                lottieListener0.onResult(this.ber.getException());
            }
            this.beq.add(lottieListener0);
        }
        return this;
    }

    public LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieListener lottieListener0) {
    }

    static LottieResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieTask lottieTask0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieResult lottieResult0) {
        if(this.ber == null) {
            this.ber = lottieResult0;
            this.up();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieTask lottieTask0, LottieResult lottieResult0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieTask lottieTask0, Object object0) {
        lottieTask0.Kkkk(object0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieTask lottieTask0, Throwable throwable0) {
    }

    public LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieListener lottieListener0) {
    }

    private void up() {
        com.airbnb.lottie.LottieTask.1 lottieTask$10 = new Runnable() {
            final LottieTask bes;

            @Override
            public void run() {
            }
        };
        this.handler.post(lottieTask$10);
    }
}

