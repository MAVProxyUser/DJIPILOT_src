package com.dji.mapkit.lbs.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;

public class ContextProcessor {
    private Context applicationContext;
    private WeakReference gYG;
    private WeakReference gYH;
    private WeakReference gYI;

    public ContextProcessor(Context context0) {
    }

    public ContextProcessor Kkkkkkkkkkkkkk(Activity activity0) {
    }

    public ContextProcessor Kkkkkkkkkkkkkkkkkkkkk(Fragment fragment0) {
        this.gYG = new WeakReference(null);
        this.gYH = new WeakReference(fragment0);
        return this;
    }

    public ContextProcessor Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
    }

    public Fragment bUK() {
    }

    public Activity getActivity() {
        if(this.gYG.get() != null) {
            return (Activity)this.gYG.get();
        }
        return this.gYH.get() != null && ((Fragment)this.gYH.get()).getActivity() != null ? ((Fragment)this.gYH.get()).getActivity() : null;
    }

    public Context getContext() {
    }

    public Dialog getDialog() {
    }
}

