package uk.co.senab.photoview.scrollerproxy;

import android.content.Context;

public abstract class ScrollerProxy {
    public abstract boolean computeScrollOffset();

    public static ScrollerProxy dz(Context context0) {
    }

    public abstract void fling(int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10);

    public abstract void forceFinished(boolean arg1);

    public abstract int getCurrX();

    public abstract int getCurrY();

    public abstract boolean isFinished();
}

