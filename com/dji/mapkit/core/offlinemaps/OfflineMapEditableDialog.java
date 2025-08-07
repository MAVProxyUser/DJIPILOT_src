package com.dji.mapkit.core.offlinemaps;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

public class OfflineMapEditableDialog extends OfflineMapDialog {
    class EditTextWatcher implements TextWatcher {
        private EditText editText;
        final OfflineMapEditableDialog gVx;
        private int len;

        public EditTextWatcher(EditText editText0, int v) {
            this.editText = editText0;
            this.len = v;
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

    private EditText editText;
    private static final int gVw;

    public OfflineMapEditableDialog(Context context0) {
    }

    public OfflineMapEditableDialog(Context context0, int v) {
        super(context0, v);
    }

    public EditText bSK() {
    }

    public void mW(String s) {
        this.editText.setHint(s);
    }
}

