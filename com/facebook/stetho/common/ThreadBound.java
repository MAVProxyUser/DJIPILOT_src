package com.facebook.stetho.common;

public interface ThreadBound {
    boolean checkThreadAccess();

    Object postAndWait(UncheckedCallable arg1);

    void postAndWait(Runnable arg1);

    void postDelayed(Runnable arg1, long arg2);

    void removeCallbacks(Runnable arg1);

    void verifyThreadAccess();
}

