package com.dji.industry.pandora.uikit.materialdialogs.prefs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.preference.DialogPreference;
import android.preference.Preference.BaseSavedState;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.SingleButtonCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;

public class MaterialDialogPreference extends DialogPreference {
    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        boolean cml;
        Bundle cmm;

        static {
        }

        SavedState(Parcel parcel0) {
            super(parcel0);
            this.cml = parcel0.readInt() == 1;
            this.cmm = parcel0.readBundle();
        }

        SavedState(Parcelable parcelable0) {
        }

        @Override  // android.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(((int)this.cml));
            parcel0.writeBundle(this.cmm);
        }

        final class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialDialogPreference.SavedState.1 implements Parcelable.Creator {
            public SavedState Wwwwwwww(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.Wwwwwwww(parcel0);
            }

            public SavedState[] it(int v) {
                return new SavedState[v];
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private MaterialDialog ciy;
    private Context context;

    public MaterialDialogPreference(Context context0) {
        super(context0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, null);
    }

    public MaterialDialogPreference(Context context0, AttributeSet attributeSet0) {
    }

    public MaterialDialogPreference(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MaterialDialogPreference(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
        this.context = context0;
        PrefUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, this, attributeSet0);
    }

    @Override  // android.preference.DialogPreference
    public Dialog getDialog() {
    }

    @Override  // android.preference.DialogPreference
    public void onActivityDestroy() {
        super.onActivityDestroy();
        if(this.ciy != null && (this.ciy.isShowing())) {
            this.ciy.dismiss();
        }
    }

    @Override  // android.preference.DialogPreference
    public void onDismiss(DialogInterface dialogInterface0) {
        super.onDismiss(dialogInterface0);
        PrefUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this);
    }

    @Override  // android.preference.DialogPreference
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.preference.DialogPreference
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.preference.DialogPreference
    protected void showDialog(Bundle bundle0) {

        class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialDialogPreference.1 implements SingleButtonCallback {
            final MaterialDialogPreference cmk;

            com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialDialogPreference.1(MaterialDialogPreference materialDialogPreference0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
            }
        }

    }

    class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialDialogPreference.2 {
        static final int[] cjd;

        static {
        }
    }

}

