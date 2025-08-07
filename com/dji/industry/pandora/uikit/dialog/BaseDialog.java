package com.dji.industry.pandora.uikit.dialog;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnShowListener;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.Window;
import io.reactivex.android.schedulers.AndroidSchedulers;

public class BaseDialog extends Dialog {
    private DialogInterface.OnDismissListener Ssssssss;
    private static boolean cga;
    private DialogInterface.OnShowListener cgb;
    private Application.ActivityLifecycleCallbacks cgc;
    public static int flag;

    static {
    }

    public BaseDialog(Context context0) {
    }

    public BaseDialog(Context context0, int v) {
        super(context0, v);
        this.initListeners();
    }

    protected BaseDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    private void O0000(Context context0) {

        class com.dji.industry.pandora.uikit.dialog.BaseDialog.1 implements Application.ActivityLifecycleCallbacks {
            final Application cgd;
            final BaseDialog cge;
            final Context val$context;

            com.dji.industry.pandora.uikit.dialog.BaseDialog.1(BaseDialog baseDialog0, Context context0, Application application0) {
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

    private void O00000(Context context0) {
    }

    private Application O000000(Context context0) {
    }

    protected void QB() {
    }

    public int QC() {
    }

    public int QD() {
        return -2;
    }

    public int QE() {
    }

    private boolean QF() {
    }

    public static boolean QG() {
        return BaseDialog.cga;
    }

    private void QH() {
    }

    protected void Qz() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Window window0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
        this.O0000(this.getBaseContext());
        DialogInterface.OnShowListener dialogInterface$OnShowListener0 = this.cgb;
        if(dialogInterface$OnShowListener0 != null) {
            dialogInterface$OnShowListener0.onShow(dialogInterface0);
        }
    }

    public static void X(boolean z) {
    }

    @Override  // android.app.Dialog
    public void dismiss() {
        try {
            if(Looper.getMainLooper() != Looper.myLooper()) {
                AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.BaseDialog.UPSfYjf2OBNCZSB76gIwnRwqhy8(this));
                return;
            }
            super.dismiss();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    private Context getBaseContext() {
        Context context0 = this.getContext();
        return (context0 instanceof ContextThemeWrapper) ? ((ContextThemeWrapper)context0).getBaseContext() : context0;
    }

    private void initListeners() {
    }

    public static void lambda$PVGlkTqvJYdCPa4JIZ-FdDHUbIA(BaseDialog baseDialog0, DialogInterface dialogInterface0) {
    }

    public static void lambda$PywNEmSvbh41hVZHYD5qSsRkHhY(BaseDialog baseDialog0, DialogInterface dialogInterface0) {
        baseDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dialogInterface0);
    }

    public static void lambda$UPSfYjf2OBNCZSB76gIwnRwqhy8(BaseDialog baseDialog0) {
    }

    @Override  // android.app.Dialog
    protected void onStart() {
    }

    @Override  // android.app.Dialog
    public void setContentView(int v) {
    }

    @Override  // android.app.Dialog
    public void setContentView(View view0) {
    }

    @Override  // android.app.Dialog
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
    }

    @Override  // android.app.Dialog
    public void setOnShowListener(DialogInterface.OnShowListener dialogInterface$OnShowListener0) {
    }

    @Override  // android.app.Dialog
    public void show() {
    }
}

