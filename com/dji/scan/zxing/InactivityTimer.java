package com.dji.scan.zxing;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

public final class InactivityTimer {
    final class PowerStatusReceiver extends BroadcastReceiver {
        final InactivityTimer hmG;

        private PowerStatusReceiver() {
        }

        PowerStatusReceiver(InactivityTimer inactivityTimer0, com.dji.scan.zxing.InactivityTimer.1 inactivityTimer$10) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {

            class com.dji.scan.zxing.InactivityTimer.PowerStatusReceiver.1 implements Runnable {
                final boolean hmH;
                final PowerStatusReceiver hmI;

                com.dji.scan.zxing.InactivityTimer.PowerStatusReceiver.1(PowerStatusReceiver inactivityTimer$PowerStatusReceiver0, boolean z) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    private static final String TAG;
    private final Context context;
    private Handler handler;
    private static final long hmB;
    private final BroadcastReceiver hmC;
    private boolean hmD;
    private Runnable hmE;
    private boolean hmF;

    static {
    }

    public InactivityTimer(Context context0, Runnable runnable0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InactivityTimer inactivityTimer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InactivityTimer inactivityTimer0, boolean z) {
    }

    public void cancel() {
        this.cbH();
        this.cbF();
    }

    public void cbE() {
    }

    private void cbF() {
    }

    private void cbG() {
    }

    private void cbH() {
    }

    private void mT(boolean z) {
    }

    public void start() {
    }

    class com.dji.scan.zxing.InactivityTimer.1 {
    }

}

