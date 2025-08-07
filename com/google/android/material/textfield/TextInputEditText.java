package com.google.android.material.textfield;

import android.content.Context;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.material.R.attr;

public class TextInputEditText extends AppCompatEditText {
    public TextInputEditText(Context context0) {
    }

    public TextInputEditText(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, attr.editTextStyle);
    }

    public TextInputEditText(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayout0 = this.getTextInputLayout();
        return textInputLayout0 == null || !textInputLayout0.isProvidingHint() ? super.getHint() : textInputLayout0.getHint();
    }

    private CharSequence getHintFromLayout() {
    }

    private TextInputLayout getTextInputLayout() {
    }

    @Override  // androidx.appcompat.widget.AppCompatEditText
    public InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
    }
}

