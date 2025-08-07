package com.dji.industry.pandora.uikit.materialdialogs.prefs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.preference.ListPreference;
import android.preference.Preference.BaseSavedState;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.ListCallbackSingleChoice;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.SingleButtonCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;

public class MaterialListPreference extends ListPreference {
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
            super(parcelable0);
        }

        @Override  // android.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialListPreference.SavedState.1 implements Parcelable.Creator {
            public SavedState Wwwwww(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            public SavedState[] iv(int v) {
                return new SavedState[v];
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private MaterialDialog ciy;
    private Context context;

    public MaterialListPreference(Context context0) {
    }

    public MaterialListPreference(Context context0, AttributeSet attributeSet0) {
    }

    public MaterialListPreference(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MaterialListPreference(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
        this.context = context0;
        PrefUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, this, attributeSet0);
        if(Build.VERSION.SDK_INT <= 10) {
            this.setWidgetLayoutResource(0);
        }
    }

    @Override  // android.preference.DialogPreference
    public Dialog getDialog() {
        return this.ciy;
    }

    public RecyclerView getRecyclerView() {
    }

    @Override  // android.preference.DialogPreference
    public void onActivityDestroy() {
    }

    @Override  // android.preference.DialogPreference
    public void onDismiss(DialogInterface dialogInterface0) {
    }

    @Override  // android.preference.ListPreference
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.preference.ListPreference
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.preference.ListPreference
    public void setEntries(CharSequence[] arr_charSequence) {
    }

    @Override  // android.preference.DialogPreference
    protected void showDialog(Bundle bundle0) {

        class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialListPreference.1 implements ListCallbackSingleChoice {
            final MaterialListPreference cmo;

            com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialListPreference.1(MaterialListPreference materialListPreference0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$ListCallbackSingleChoice
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, View view0, int v, CharSequence charSequence0) {
            }
        }


        class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialListPreference.2 implements SingleButtonCallback {
            final MaterialListPreference cmo;

            com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialListPreference.2(MaterialListPreference materialListPreference0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
                switch(com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialListPreference.3.cjd[dialogAction0.ordinal()]) {
                    case 1: {
                        this.cmo.onClick(materialDialog0, -3);
                        return;
                    }
                    case 2: {
                        this.cmo.onClick(materialDialog0, -2);
                        return;
                    }
                    default: {
                        this.cmo.onClick(materialDialog0, -1);
                        return;
                    }
                }
            }
        }

    }

    class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialListPreference.3 {
        static final int[] cjd;

        static {
        }
    }

}

