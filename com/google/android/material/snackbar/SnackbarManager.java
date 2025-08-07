package com.google.android.material.snackbar;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

class SnackbarManager {
    interface Callback {
        void dismiss(int arg1);

        void show();
    }

    static class SnackbarRecord {
        final WeakReference callback;
        int duration;
        boolean paused;

        SnackbarRecord(int v, Callback snackbarManager$Callback0) {
        }

        boolean isSnackbar(Callback snackbarManager$Callback0) {
            return snackbarManager$Callback0 != null && this.callback.get() == snackbarManager$Callback0;
        }
    }

    private static final int LONG_DURATION_MS;
    static final int MSG_TIMEOUT;
    private static final int SHORT_DURATION_MS;
    private SnackbarRecord currentSnackbar;
    private final Handler handler;
    private final Object lock;
    private SnackbarRecord nextSnackbar;
    private static SnackbarManager snackbarManager;

    private SnackbarManager() {
        this.lock = new Object();
        this.handler = new Handler(Looper.getMainLooper(), new Handler.Callback() {
            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        });
    }

    private boolean cancelSnackbarLocked(SnackbarRecord snackbarManager$SnackbarRecord0, int v) {
        Callback snackbarManager$Callback0 = (Callback)snackbarManager$SnackbarRecord0.callback.get();
        if(snackbarManager$Callback0 != null) {
            this.handler.removeCallbacksAndMessages(snackbarManager$SnackbarRecord0);
            snackbarManager$Callback0.dismiss(v);
            return true;
        }
        return false;
    }

    public void dismiss(Callback snackbarManager$Callback0, int v) {
    }

    static SnackbarManager getInstance() {
    }

    void handleTimeout(SnackbarRecord snackbarManager$SnackbarRecord0) {
    }

    public boolean isCurrent(Callback snackbarManager$Callback0) {
    }

    public boolean isCurrentOrNext(Callback snackbarManager$Callback0) {
    }

    private boolean isCurrentSnackbarLocked(Callback snackbarManager$Callback0) {
    }

    private boolean isNextSnackbarLocked(Callback snackbarManager$Callback0) {
    }

    public void onDismissed(Callback snackbarManager$Callback0) {
    }

    public void onShown(Callback snackbarManager$Callback0) {
        Object object0 = this.lock;
        synchronized(object0) {
            if(this.isCurrentSnackbarLocked(snackbarManager$Callback0)) {
                this.scheduleTimeoutLocked(this.currentSnackbar);
            }
            return;
        }
    }

    public void pauseTimeout(Callback snackbarManager$Callback0) {
    }

    public void restoreTimeoutIfPaused(Callback snackbarManager$Callback0) {
    }

    private void scheduleTimeoutLocked(SnackbarRecord snackbarManager$SnackbarRecord0) {
        if(snackbarManager$SnackbarRecord0.duration == -2) {
            return;
        }
        int v = 2750;
        if(snackbarManager$SnackbarRecord0.duration > 0) {
            v = snackbarManager$SnackbarRecord0.duration;
        }
        else if(snackbarManager$SnackbarRecord0.duration == -1) {
            v = 1500;
        }
        this.handler.removeCallbacksAndMessages(snackbarManager$SnackbarRecord0);
        Message message0 = Message.obtain(this.handler, 0, snackbarManager$SnackbarRecord0);
        this.handler.sendMessageDelayed(message0, ((long)v));
    }

    public void show(int v, Callback snackbarManager$Callback0) {
        Object object0 = this.lock;
        synchronized(object0) {
            if(this.isCurrentSnackbarLocked(snackbarManager$Callback0)) {
                this.currentSnackbar.duration = v;
                this.handler.removeCallbacksAndMessages(this.currentSnackbar);
                this.scheduleTimeoutLocked(this.currentSnackbar);
                return;
            }
            if(this.isNextSnackbarLocked(snackbarManager$Callback0)) {
                this.nextSnackbar.duration = v;
            }
            else {
                this.nextSnackbar = new SnackbarRecord(v, snackbarManager$Callback0);
            }
            if(this.currentSnackbar != null && (this.cancelSnackbarLocked(this.currentSnackbar, 4))) {
                return;
            }
            this.currentSnackbar = null;
            this.showNextSnackbarLocked();
            return;
        }
    }

    private void showNextSnackbarLocked() {
    }
}

