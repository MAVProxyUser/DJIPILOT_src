package com.dji.industry.pandora.uikit.widget.cell;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.dji.industry.pandora.utils.AndUtil;

public class EditorTextCell extends DividerConstraintLayout {
    public interface OnValueChangedListener {
        void onValueChanged(EditorTextCell arg1, String arg2);
    }

    private OnValueChangedListener cpB;
    protected EditText cpu;
    protected TextView cpv;
    protected TextView cpw;
    private String cpx;
    private boolean cpz;
    protected TextView mTitle;

    public EditorTextCell(Context context0) {
    }

    public EditorTextCell(Context context0, AttributeSet attributeSet0) {
    }

    public EditorTextCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void Tr() {

        class com.dji.industry.pandora.uikit.widget.cell.EditorTextCell.1 implements TextWatcher {
            final EditorTextCell cpC;

            com.dji.industry.pandora.uikit.widget.cell.EditorTextCell.1(EditorTextCell editorTextCell0) {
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

    }

    public boolean Ts() {
    }

    private void Wwwwwwwwwwwwww(View view0, boolean z) {
    }

    static OnValueChangedListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorTextCell editorTextCell0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorTextCell editorTextCell0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorTextCell editorTextCell0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
        if(v == 6) {
            AndUtil.L(textView0);
            OnValueChangedListener editorTextCell$OnValueChangedListener0 = this.cpB;
            if(editorTextCell$OnValueChangedListener0 != null) {
                editorTextCell$OnValueChangedListener0.onValueChanged(this, this.getText());
            }
            this.cpx = null;
        }
        return false;
    }

    public String getText() {
    }

    public static void lambda$FwLUJRSxo8bv587rgo-zLHAPCHU(EditorTextCell editorTextCell0, View view0, boolean z) {
    }

    public static boolean lambda$XoQlf_3mqc8N8iH1l-jYqG3oCkU(EditorTextCell editorTextCell0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    public void setEnable(boolean z) {
        this.cpu.setEnabled(z);
    }

    public void setFocusChangeValueCallBack(boolean z) {
    }

    public void setOnValueChangedListener(OnValueChangedListener editorTextCell$OnValueChangedListener0) {
    }

    public void setText(String s) {
    }

    public void setTips(String s) {
        this.cpw.setText(s);
    }
}

