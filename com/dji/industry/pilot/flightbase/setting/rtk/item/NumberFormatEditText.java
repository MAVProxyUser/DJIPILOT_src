package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.R.styleable;

public class NumberFormatEditText extends AppCompatEditText {
    public interface OnValueChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormatEditText arg1, double arg2);
    }

    private boolean etT;
    private int etV;
    private int etX;
    private double euo;
    private double eup;
    private double euq;
    private OnValueChangedListener eur;
    private boolean eus;

    public NumberFormatEditText(Context context0) {
    }

    public NumberFormatEditText(Context context0, AttributeSet attributeSet0) {
    }

    public NumberFormatEditText(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Tr() {

        class com.dji.industry.pilot.flightbase.setting.rtk.item.NumberFormatEditText.1 implements TextWatcher {
            final NumberFormatEditText eut;

            com.dji.industry.pilot.flightbase.setting.rtk.item.NumberFormatEditText.1(NumberFormatEditText numberFormatEditText0) {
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

    private void Wwwwwwwwwwwwww(View view0, boolean z) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormatEditText numberFormatEditText0) {
    }

    static OnValueChangedListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormatEditText numberFormatEditText0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormatEditText numberFormatEditText0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormatEditText numberFormatEditText0) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormatEditText numberFormatEditText0) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormatEditText numberFormatEditText0) {
        return numberFormatEditText0.eup;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, styleable.NumberFormatEditText, v, 0);
        if(typedArray0.hasValue(5)) {
            this.euo = ConvertUtil.QQO(typedArray0.getFloat(5, 0.0f));
        }
        if(typedArray0.hasValue(4)) {
            this.etX = typedArray0.getColor(4, AndUtil.jb(0x7F0600EE));  // color:dic_color_c8_white
            this.setTextColor(this.etX);
        }
        if(typedArray0.hasValue(3)) {
            this.eup = ConvertUtil.QQO(typedArray0.getFloat(3, 1.401298E-45f));
        }
        if(typedArray0.hasValue(2)) {
            this.euq = ConvertUtil.QQO(typedArray0.getFloat(2, 3.402823E+38f));
        }
        if(typedArray0.hasValue(0)) {
            this.etV = typedArray0.getInteger(0, 0);
        }
        if(typedArray0.hasValue(1)) {
            this.etT = typedArray0.getBoolean(1, false);
        }
        typedArray0.recycle();
        this.setGravity(17);
        this.setLines(1);
        this.setSaveEnabled(false);
        this.Tr();
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormatEditText numberFormatEditText0, boolean z) {
    }

    private void aMZ() {
    }

    private boolean aNa() {
        if(this.getText() != null && !TextUtils.isEmpty(this.getText().toString())) {
            try {
                this.euo = (double)Double.valueOf(this.getText().toString());
                return false;
            }
            catch(NumberFormatException unused_ex) {
                return true;
            }
        }
        return true;
    }

    public int getAccuracy() {
    }

    public double getMaxValue() {
    }

    public double getMinValue() {
    }

    public double getValue() {
        return this.euo;
    }

    public boolean getValueSymbol() {
    }

    public static void lambda$Ts2upIJr2SYDvnYS2iLBtNOZrcw(NumberFormatEditText numberFormatEditText0, View view0, boolean z) {
    }

    public static boolean lambda$hVXv3YPARLDr3nUJOl3g0S-A23c(NumberFormatEditText numberFormatEditText0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    public void setAccuracy(int v) {
        if(v != this.etV) {
            this.etV = v;
        }
    }

    public void setCannotExceedRange(boolean z) {
    }

    private void setEditText(boolean z) {
    }

    public void setMaxValue(double f) {
    }

    public void setMinValue(double f) {
    }

    public void setOnValueChangedListener(OnValueChangedListener numberFormatEditText$OnValueChangedListener0) {
    }

    public void setValue(double f) {
    }

    public void setValueSymbol(boolean z) {
    }
}

