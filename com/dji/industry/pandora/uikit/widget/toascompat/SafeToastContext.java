package com.dji.industry.pandora.uikit.widget.toascompat;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager;
import android.widget.Toast;

final class SafeToastContext extends ContextWrapper {
    final class ApplicationContextWrapper extends ContextWrapper {
        final SafeToastContext cqH;

        private ApplicationContextWrapper(Context context0) {
            super(context0);
        }

        ApplicationContextWrapper(SafeToastContext safeToastContext0, Context context0, com.dji.industry.pandora.uikit.widget.toascompat.SafeToastContext.1 safeToastContext$10) {
        }

        @Override  // android.content.ContextWrapper
        public Object getSystemService(String s) {
        }
    }

    final class WindowManagerWrapper implements WindowManager {
        private static final String TAG;
        final SafeToastContext cqH;
        private final WindowManager cqI;

        private WindowManagerWrapper(SafeToastContext safeToastContext0, WindowManager windowManager0) {
        }

        WindowManagerWrapper(SafeToastContext safeToastContext0, WindowManager windowManager0, com.dji.industry.pandora.uikit.widget.toascompat.SafeToastContext.1 safeToastContext$10) {
        }

        @Override  // android.view.ViewManager
        public void addView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        @Override  // android.view.WindowManager
        public Display getDefaultDisplay() {
            return this.cqI.getDefaultDisplay();
        }

        @Override  // android.view.ViewManager
        public void removeView(View view0) {
        }

        @Override  // android.view.WindowManager
        public void removeViewImmediate(View view0) {
        }

        @Override  // android.view.ViewManager
        public void updateViewLayout(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
            this.cqI.updateViewLayout(view0, viewGroup$LayoutParams0);
        }
    }

    private Toast cqF;
    private BadTokenListener cqG;

    SafeToastContext(Context context0, Toast toast0) {
    }

    static Toast Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SafeToastContext safeToastContext0) {
    }

    static BadTokenListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SafeToastContext safeToastContext0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BadTokenListener badTokenListener0) {
    }

    @Override  // android.content.ContextWrapper
    public Context getApplicationContext() {
    }

    class com.dji.industry.pandora.uikit.widget.toascompat.SafeToastContext.1 {
    }

}

