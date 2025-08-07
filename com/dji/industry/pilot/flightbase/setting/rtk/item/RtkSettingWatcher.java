package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.text.Editable;
import android.text.TextWatcher;

class RtkSettingWatcher implements TextWatcher {
    public interface OnEditTextEmptyChangedListener {
        void fS(boolean arg1);
    }

    private boolean ewc;
    private OnEditTextEmptyChangedListener ewd;

    public RtkSettingWatcher(OnEditTextEmptyChangedListener rtkSettingWatcher$OnEditTextEmptyChangedListener0) {
        this.ewd = rtkSettingWatcher$OnEditTextEmptyChangedListener0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

