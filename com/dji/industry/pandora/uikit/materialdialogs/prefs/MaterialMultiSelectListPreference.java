package com.dji.industry.pandora.uikit.materialdialogs.prefs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.preference.MultiSelectListPreference;
import android.preference.Preference.BaseSavedState;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.ListCallbackMultiChoice;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.SingleButtonCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import java.util.ArrayList;
import java.util.HashSet;

public class MaterialMultiSelectListPreference extends MultiSelectListPreference {
    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        boolean cml;
        Bundle cmm;

        static {
        }

        SavedState(Parcel parcel0) {
        }

        SavedState(Parcelable parcelable0) {
        }

        @Override  // android.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialMultiSelectListPreference.SavedState.1 implements Parcelable.Creator {
            com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialMultiSelectListPreference.SavedState.1() {
                super();
            }

            public SavedState Wwwww(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            public SavedState[] iw(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private MaterialDialog cmp;
    private Context context;

    public MaterialMultiSelectListPreference(Context context0) {
    }

    public MaterialMultiSelectListPreference(Context context0, AttributeSet attributeSet0) {
    }

    public MaterialMultiSelectListPreference(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MaterialMultiSelectListPreference(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialMultiSelectListPreference materialMultiSelectListPreference0, Object object0) {
    }

    @Override  // android.preference.DialogPreference
    public Dialog getDialog() {
    }

    @Override  // android.preference.DialogPreference
    public void onActivityDestroy() {
    }

    @Override  // android.preference.DialogPreference
    public void onDismiss(DialogInterface dialogInterface0) {
    }

    @Override  // android.preference.DialogPreference
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.preference.MultiSelectListPreference
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.preference.MultiSelectListPreference
    public void setEntries(CharSequence[] arr_charSequence) {
    }

    @Override  // android.preference.DialogPreference
    protected void showDialog(Bundle bundle0) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.getValues()) {
            String s = (String)object0;
            if(this.findIndexOfValue(s) < 0) {
                continue;
            }
            arrayList0.add(Integer.valueOf(this.findIndexOfValue(s)));
        }
        Builder materialDialog$Builder0 = new Builder(this.context).Illllllllllllllllllllllllllll(this.getDialogTitle()).Kkkkkkkkkkkk(this.getDialogIcon()).Kkkkk(this.getNegativeButtonText()).Kkk(this.getPositiveButtonText()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleButtonCallback() {
            final MaterialMultiSelectListPreference cmq;

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
                switch(com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialMultiSelectListPreference.3.cjd[dialogAction0.ordinal()]) {
                    case 1: {
                        this.cmq.onClick(materialDialog0, -3);
                        return;
                    }
                    case 2: {
                        this.cmq.onClick(materialDialog0, -2);
                        return;
                    }
                    default: {
                        this.cmq.onClick(materialDialog0, -1);
                        return;
                    }
                }
            }
        }).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getEntries());
        com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialMultiSelectListPreference.1 materialMultiSelectListPreference$10 = new ListCallbackMultiChoice() {
            final MaterialMultiSelectListPreference cmq;

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$ListCallbackMultiChoice
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, Integer[] arr_integer, CharSequence[] arr_charSequence) {
                this.cmq.onClick(null, -1);
                materialDialog0.dismiss();
                HashSet hashSet0 = new HashSet();
                for(int v = 0; v < arr_integer.length; ++v) {
                    hashSet0.add(this.cmq.getEntryValues()[((int)arr_integer[v])].toString());
                }
                if(MaterialMultiSelectListPreference.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cmq, hashSet0)) {
                    this.cmq.setValues(hashSet0);
                }
                return true;
            }
        };
        Builder materialDialog$Builder1 = materialDialog$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Integer[])arrayList0.toArray(new Integer[arrayList0.size()])), materialMultiSelectListPreference$10).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        View view0 = this.onCreateDialogView();
        if(view0 == null) {
            materialDialog$Builder1.Kk(this.getDialogMessage());
        }
        else {
            this.onBindDialogView(view0);
            materialDialog$Builder1.Wwwwwwwwwwwwwww(view0, false);
        }
        PrefUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this);
        this.cmp = materialDialog$Builder1.Rb();
        if(bundle0 != null) {
            this.cmp.onRestoreInstanceState(bundle0);
        }
        this.cmp.show();
    }

    class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialMultiSelectListPreference.3 {
        static final int[] cjd;

        static {
        }
    }

}

