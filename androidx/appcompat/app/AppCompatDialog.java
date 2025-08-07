package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.appcompat.view.ActionMode.Callback;
import androidx.appcompat.view.ActionMode;
import androidx.core.view.KeyEventDispatcher.Component;

public class AppCompatDialog extends Dialog implements AppCompatCallback {
    private AppCompatDelegate mDelegate;
    private final Component mKeyDispatcher;

    public AppCompatDialog(Context context0) {
    }

    public AppCompatDialog(Context context0, int v) {
    }

    protected AppCompatDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    @Override  // android.app.Dialog
    public void addContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.app.Dialog
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
    }

    @Override  // android.app.Dialog
    public View findViewById(int v) {
    }

    public AppCompatDelegate getDelegate() {
    }

    public ActionBar getSupportActionBar() {
    }

    private static int getThemeResId(Context context0, int v) {
    }

    @Override  // android.app.Dialog
    public void invalidateOptionsMenu() {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    protected void onStop() {
        super.onStop();
        this.getDelegate().onStop();
    }

    @Override  // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeFinished(ActionMode actionMode0) {
    }

    @Override  // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeStarted(ActionMode actionMode0) {
    }

    @Override  // androidx.appcompat.app.AppCompatCallback
    public ActionMode onWindowStartingSupportActionMode(Callback actionMode$Callback0) {
    }

    @Override  // android.app.Dialog
    public void setContentView(int v) {
    }

    @Override  // android.app.Dialog
    public void setContentView(View view0) {
        this.getDelegate().setContentView(view0);
    }

    @Override  // android.app.Dialog
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.app.Dialog
    public void setTitle(int v) {
    }

    @Override  // android.app.Dialog
    public void setTitle(CharSequence charSequence0) {
    }

    boolean superDispatchKeyEvent(KeyEvent keyEvent0) {
    }

    public boolean supportRequestWindowFeature(int v) {
    }

    class androidx.appcompat.app.AppCompatDialog.1 implements Component {
        final AppCompatDialog bM;

        androidx.appcompat.app.AppCompatDialog.1(AppCompatDialog appCompatDialog0) {
        }

        @Override  // androidx.core.view.KeyEventDispatcher$Component
        public boolean superDispatchKeyEvent(KeyEvent keyEvent0) {
        }
    }

}

