package com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.dialog;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.widget.ImageView;

public class ScreenShotDialog extends Dialog {
    private static final int frR;
    private ImageView frS;
    private View frT;

    public ScreenShotDialog(Context context0) {
    }

    public ScreenShotDialog(Context context0, int v) {
    }

    protected ScreenShotDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        super(context0, z, dialogInterface$OnCancelListener0);
        this.Uuuuuuuuuuu(context0);
    }

    public void Kkkkkkkkkkkkkkkkkkkkkk(Bitmap bitmap0) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.dialog.ScreenShotDialog.1 implements Animation.AnimationListener {
            final ScreenShotDialog frU;

            com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.dialog.ScreenShotDialog.1(ScreenShotDialog screenShotDialog0) {
            }

            private void bju() {
            }

            public static void lambda$ol96HPSQOxyISxoJ4EAzgTqpKGk(com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.dialog.ScreenShotDialog.1 screenShotDialog$10) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationEnd(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationRepeat(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationStart(Animation animation0) {
            }
        }

    }

    private void O0000(Context context0) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.dialog.ScreenShotDialog.2 implements Application.ActivityLifecycleCallbacks {
            final Application cgd;
            final ScreenShotDialog frU;
            final Context val$context;

            com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.dialog.ScreenShotDialog.2(ScreenShotDialog screenShotDialog0, Context context0, Application application0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity0, Bundle bundle0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity0) {
            }
        }

    }

    private boolean QF() {
    }

    private void Uuuuuuuuuuu(Context context0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Window window0) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotDialog screenShotDialog0) {
    }

    @Override  // android.app.Dialog
    protected void onStart() {
    }

    @Override  // android.app.Dialog
    public void show() {
    }
}

