package com.dji.industry.pandora.uikit.widget.cell;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View.OnFocusChangeListener;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.dji.industry.pandora.R.color;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;

public class EditorCell extends DividerConstraintLayout {
    public interface OnValueChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell arg1, int arg2, int arg3);
    }

    protected EditText cpu;
    protected TextView cpv;
    protected TextView cpw;
    private String cpx;
    private OnValueChangedListener cpy;
    private boolean cpz;
    protected TextView mTitle;
    private int max;
    private int min;

    public EditorCell(Context context0) {
    }

    public EditorCell(Context context0, AttributeSet attributeSet0) {
    }

    public EditorCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void Tr() {

        class com.dji.industry.pandora.uikit.widget.cell.EditorCell.1 implements TextWatcher {
            final EditorCell cpA;

            com.dji.industry.pandora.uikit.widget.cell.EditorCell.1(EditorCell editorCell0) {
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
                int v;
                if(editable0 != null && !"".equals(editable0.toString()) && (EditorCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cpA) != -1 || EditorCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cpA) != -1)) {
                    try {
                        v = Integer.parseInt(editable0.toString());
                    }
                    catch(NumberFormatException unused_ex) {
                        v = EditorCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cpA) - 1;
                    }
                    if(v >= EditorCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cpA) && v <= EditorCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cpA)) {
                        this.cpA.cpu.setTextColor(this.cpA.getResources().getColor(color.dic_color_c10_sea_blue));
                        return;
                    }
                    this.cpA.cpu.setTextColor(this.cpA.getResources().getColor(color.dic_color_c13_red));
                }
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        }


        class com.dji.industry.pandora.uikit.widget.cell.EditorCell.2 implements View.OnFocusChangeListener {
            final EditorCell cpA;

            com.dji.industry.pandora.uikit.widget.cell.EditorCell.2(EditorCell editorCell0) {
            }

            @Override  // android.view.View$OnFocusChangeListener
            public void onFocusChange(View view0, boolean z) {
            }
        }

    }

    public boolean Ts() {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell editorCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell editorCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell editorCell0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell editorCell0) {
        return editorCell0.cpx;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell editorCell0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    public int getValue() {
        try {
            return Integer.parseInt(this.cpu.getText().toString());
        }
        catch(Exception unused_ex) {
            return 0;
        }
    }

    public static boolean lambda$b1NS1cAUHfl-b2Z24RjINneJk7A(EditorCell editorCell0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    public void setEnable(boolean z) {
    }

    public void setFocusChangeValueCallBack(boolean z) {
    }

    public void setMaxValue(int v) {
    }

    public void setMinValue(int v) {
        this.min = v;
    }

    public void setOnValueChangedListener(OnValueChangedListener editorCell$OnValueChangedListener0) {
    }

    public void setTips(String s) {
    }

    public void setValue(int v) {
    }
}

