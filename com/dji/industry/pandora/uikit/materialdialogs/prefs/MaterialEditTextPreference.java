package com.dji.industry.pandora.uikit.materialdialogs.prefs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.preference.EditTextPreference;
import android.preference.Preference.BaseSavedState;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;
import com.dji.industry.pandora.R.attr;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.SingleButtonCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils;

public class MaterialEditTextPreference extends EditTextPreference {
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

        final class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialEditTextPreference.SavedState.1 implements Parcelable.Creator {
            public SavedState Wwwwwww(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.Wwwwwww(parcel0);
            }

            public SavedState[] iu(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private MaterialDialog ciy;
    private int color;
    private EditText editText;

    public MaterialEditTextPreference(Context context0) {
    }

    public MaterialEditTextPreference(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.color = 0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0);
    }

    public MaterialEditTextPreference(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MaterialEditTextPreference(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.color = 0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
        PrefUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, this, attributeSet0);
        int v = Build.VERSION.SDK_INT < 21 ? 0 : DialogUtils.Wwww(context0, 0x1010435);
        int v1 = DialogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attr.colorAccent, v);
        this.color = DialogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attr.md_widget_color, v1);
        this.editText = new AppCompatEditText(context0, attributeSet0);
        this.editText.setId(0x1020003);
        this.editText.setEnabled(true);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
    }

    @Override  // android.preference.DialogPreference
    public Dialog getDialog() {
        return this.ciy;
    }

    @Override  // android.preference.EditTextPreference
    public EditText getEditText() {
    }

    @Override  // android.preference.DialogPreference
    public void onActivityDestroy() {
    }

    @Override  // android.preference.EditTextPreference
    protected void onAddEditTextToDialogView(View view0, EditText editText0) {
    }

    @Override  // android.preference.EditTextPreference
    protected void onBindDialogView(View view0) {
    }

    @Override  // android.preference.EditTextPreference
    protected void onDialogClosed(boolean z) {
    }

    @Override  // android.preference.DialogPreference
    public void onDismiss(DialogInterface dialogInterface0) {
    }

    @Override  // android.preference.EditTextPreference
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.preference.EditTextPreference
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.preference.EditTextPreference
    protected void showDialog(Bundle bundle0) {

        class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialEditTextPreference.1 implements SingleButtonCallback {
            final MaterialEditTextPreference cmn;

            com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialEditTextPreference.1(MaterialEditTextPreference materialEditTextPreference0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
            }
        }

    }

    class com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialEditTextPreference.2 {
        static final int[] cjd;

        static {
            com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialEditTextPreference.2.cjd = new int[DialogAction.values().length];
            try {
                com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialEditTextPreference.2.cjd[DialogAction.NEUTRAL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pandora.uikit.materialdialogs.prefs.MaterialEditTextPreference.2.cjd[DialogAction.NEGATIVE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

