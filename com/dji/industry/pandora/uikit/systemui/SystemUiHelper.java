package com.dji.industry.pandora.uikit.systemui;

import android.app.Activity;
import android.os.Handler;
import android.view.View;

public final class SystemUiHelper {
    class HideRunnable implements Runnable {
        final SystemUiHelper cmM;

        private HideRunnable(SystemUiHelper systemUiHelper0) {
        }

        HideRunnable(SystemUiHelper systemUiHelper0, com.dji.industry.pandora.uikit.systemui.SystemUiHelper.1 systemUiHelper$10) {
        }

        @Override
        public void run() {
        }
    }

    public interface OnVisibilityChangeListener {
        void as(boolean arg1);
    }

    static abstract class SystemUiHelperImpl {
        final int cmN;
        final OnVisibilityChangeListener cmO;
        final Activity mActivity;
        final int mFlags;
        boolean mIsShowing;

        SystemUiHelperImpl(Activity activity0, int v, int v1, OnVisibilityChangeListener systemUiHelper$OnVisibilityChangeListener0) {
        }

        void at(boolean z) {
        }

        abstract void hide();

        boolean isShowing() {
        }

        abstract void show();
    }

    static class SystemUiHelperImplBase extends SystemUiHelperImpl {
        SystemUiHelperImplBase(Activity activity0, int v, int v1, OnVisibilityChangeListener systemUiHelper$OnVisibilityChangeListener0) {
            super(activity0, v, v1, systemUiHelper$OnVisibilityChangeListener0);
            if((this.mFlags & 1) != 0) {
                this.mActivity.getWindow().addFlags(0x300);
            }
        }

        @Override  // com.dji.industry.pandora.uikit.systemui.SystemUiHelper$SystemUiHelperImpl
        void hide() {
        }

        @Override  // com.dji.industry.pandora.uikit.systemui.SystemUiHelper$SystemUiHelperImpl
        void show() {
        }
    }

    private static final String LOG_TAG;
    public static final int cmF;
    public static final int cmG;
    public static final int cmH;
    public static final int cmI;
    public static final int cmJ;
    public static final int cmK;
    private final SystemUiHelperImpl cmL;
    private final Handler mHandler;
    private final Runnable ue;

    static {
    }

    public SystemUiHelper(Activity activity0, int v, int v1) {
        this(activity0, v, v1, null);
    }

    public SystemUiHelper(Activity activity0, int v, int v1, OnVisibilityChangeListener systemUiHelper$OnVisibilityChangeListener0) {
    }

    public static void D(View view0) {
    }

    public void Illlllllllllllllllllllllll(long v) {
    }

    private void SH() {
    }

    public void hide() {
        this.SH();
        this.cmL.hide();
    }

    public boolean isShowing() {
    }

    public void show() {
    }

    public void toggle() {
    }

    class com.dji.industry.pandora.uikit.systemui.SystemUiHelper.1 {
    }

}

