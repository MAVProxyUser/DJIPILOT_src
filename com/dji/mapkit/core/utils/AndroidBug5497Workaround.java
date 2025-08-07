package com.dji.mapkit.core.utils;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.FrameLayout.LayoutParams;

public class AndroidBug5497Workaround {
    private int cmy;
    private FrameLayout.LayoutParams cmz;
    private View gWv;

    private AndroidBug5497Workaround(Activity activity0) {

        class com.dji.mapkit.core.utils.AndroidBug5497Workaround.1 implements ViewTreeObserver.OnGlobalLayoutListener {
            final AndroidBug5497Workaround gWw;

            com.dji.mapkit.core.utils.AndroidBug5497Workaround.1(AndroidBug5497Workaround androidBug5497Workaround0) {
            }

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
            }
        }

    }

    private void SF() {
    }

    private int SG() {
    }

    public static void Wwwww(Activity activity0) {
        new AndroidBug5497Workaround(activity0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidBug5497Workaround androidBug5497Workaround0) {
    }
}

