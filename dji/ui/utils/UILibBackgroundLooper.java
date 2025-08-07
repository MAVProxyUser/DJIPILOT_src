package dji.ui.utils;

import android.os.HandlerThread;
import android.os.Looper;

public class UILibBackgroundLooper {
    static class LazyHolder {
        private static final UILibBackgroundLooper mTd;

        static {
            LazyHolder.mTd = new UILibBackgroundLooper(null);
        }

        static UILibBackgroundLooper ecq() {
        }
    }

    private HandlerThread handlerThread;
    private static final String mTc;

    private UILibBackgroundLooper() {
    }

    UILibBackgroundLooper(dji.ui.utils.UILibBackgroundLooper.1 uILibBackgroundLooper$10) {
    }

    private static UILibBackgroundLooper ecp() {
    }

    public static Looper getLooper() {
    }

    class dji.ui.utils.UILibBackgroundLooper.1 {
    }

}

