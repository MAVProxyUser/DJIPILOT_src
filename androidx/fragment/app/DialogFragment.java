package androidx.fragment.app;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;

public class DialogFragment extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    private static final String SAVED_BACK_STACK_ID;
    private static final String SAVED_CANCELABLE;
    private static final String SAVED_DIALOG_STATE_TAG;
    private static final String SAVED_SHOWS_DIALOG;
    private static final String SAVED_STYLE;
    private static final String SAVED_THEME;
    public static final int STYLE_NORMAL;
    public static final int STYLE_NO_FRAME;
    public static final int STYLE_NO_INPUT;
    public static final int STYLE_NO_TITLE;
    int mBackStackId;
    boolean mCancelable;
    Dialog mDialog;
    boolean mDismissed;
    boolean mShownByMe;
    boolean mShowsDialog;
    int mStyle;
    int mTheme;
    boolean mViewDestroyed;

    public void dismiss() {
    }

    public void dismissAllowingStateLoss() {
    }

    void dismissInternal(boolean z) {
    }

    public Dialog getDialog() {
    }

    public boolean getShowsDialog() {
    }

    public int getTheme() {
    }

    public boolean isCancelable() {
        return this.mCancelable;
    }

    @Override  // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onAttach(Context context0) {
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public void onCancel(DialogInterface dialogInterface0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    public Dialog onCreateDialog(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if(!this.mShownByMe && !this.mDismissed) {
            this.mDismissed = true;
        }
    }

    @Override  // android.content.DialogInterface$OnDismissListener
    public void onDismiss(DialogInterface dialogInterface0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle0) {
        super.onSaveInstanceState(bundle0);
        Dialog dialog0 = this.mDialog;
        if(dialog0 != null) {
            Bundle bundle1 = dialog0.onSaveInstanceState();
            if(bundle1 != null) {
                bundle0.putBundle("android:savedDialogState", bundle1);
            }
        }
        int v = this.mStyle;
        if(v != 0) {
            bundle0.putInt("android:style", v);
        }
        int v1 = this.mTheme;
        if(v1 != 0) {
            bundle0.putInt("android:theme", v1);
        }
        boolean z = this.mCancelable;
        if(!z) {
            bundle0.putBoolean("android:cancelable", z);
        }
        boolean z1 = this.mShowsDialog;
        if(!z1) {
            bundle0.putBoolean("android:showsDialog", z1);
        }
        int v2 = this.mBackStackId;
        if(v2 != -1) {
            bundle0.putInt("android:backStackId", v2);
        }
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog0 = this.mDialog;
        if(dialog0 != null) {
            this.mViewDestroyed = false;
            dialog0.show();
        }
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
    }

    public void setCancelable(boolean z) {
    }

    public void setShowsDialog(boolean z) {
    }

    public void setStyle(int v, int v1) {
    }

    public void setupDialog(Dialog dialog0, int v) {
        switch(v) {
            case 1: 
            case 2: {
                dialog0.requestWindowFeature(1);
                return;
            }
            case 3: {
                dialog0.getWindow().addFlags(24);
                dialog0.requestWindowFeature(1);
                return;
            }
            default: {
                return;
            }
        }
    }

    public int show(FragmentTransaction fragmentTransaction0, String s) {
    }

    public void show(FragmentManager fragmentManager0, String s) {
    }

    public void showNow(FragmentManager fragmentManager0, String s) {
        this.mDismissed = false;
        this.mShownByMe = true;
        FragmentTransaction fragmentTransaction0 = fragmentManager0.jY();
        fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, s);
        fragmentTransaction0.commitNow();
    }
}

