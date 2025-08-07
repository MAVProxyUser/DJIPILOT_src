package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.dji.industry.pilot.missionflight.waypoint.widget.LongClickButton;
import java.math.BigDecimal;

public class CoordinateModeButtonCell extends DividerConstraintLayout {
    public interface OnValueChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateModeButtonCell arg1, double arg2);
    }

    private String etO;
    private BigDecimal etP;
    private BigDecimal etQ;
    private BigDecimal etR;
    private BigDecimal etS;
    private boolean etT;
    private String etU;
    private int etV;
    private OnValueChangedListener etW;
    private int etX;
    private LongClickButton mDecreaseBtn;
    private EditText mEditText;
    private LongClickButton mIncreaseBtn;

    public CoordinateModeButtonCell(Context context0) {
    }

    public CoordinateModeButtonCell(Context context0, AttributeSet attributeSet0) {
    }

    public CoordinateModeButtonCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    public CoordinateModeButtonCell(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Tr() {
        this.mEditText.addTextChangedListener(new TextWatcher() {
            final CoordinateModeButtonCell etY;

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        });
        this.mEditText.setOnEditorActionListener(new -..Lambda.CoordinateModeButtonCell.Q6ZJ44clxWRt8kJKZw4LoapqBAk(this));
        this.mEditText.setOnFocusChangeListener(new -..Lambda.CoordinateModeButtonCell.4dLlYs6uvyhWyfimrn4XoihLE-Y(this));
    }

    private void Wwwwwwwwwwwwww(View view0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateModeButtonCell coordinateModeButtonCell0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateModeButtonCell coordinateModeButtonCell0) {
    }

    static EditText Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateModeButtonCell coordinateModeButtonCell0) {
        return coordinateModeButtonCell0.mEditText;
    }

    static BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateModeButtonCell coordinateModeButtonCell0) {
    }

    static BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateModeButtonCell coordinateModeButtonCell0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateModeButtonCell coordinateModeButtonCell0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateModeButtonCell coordinateModeButtonCell0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateModeButtonCell coordinateModeButtonCell0, String s) {
    }

    static BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateModeButtonCell coordinateModeButtonCell0, BigDecimal bigDecimal0) {
        coordinateModeButtonCell0.etP = bigDecimal0;
        return bigDecimal0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongClickButton longClickButton0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    private void aMO() {
    }

    private void aMP() {
    }

    private boolean aMQ() {
    }

    private void aMR() {
        boolean z = true;
        this.mDecreaseBtn.setEnabled(this.etP.subtract(this.etS).compareTo(this.etQ) >= 0);
        LongClickButton longClickButton0 = this.mIncreaseBtn;
        if(this.etP.add(this.etS).compareTo(this.etR) > 0) {
            z = false;
        }
        longClickButton0.setEnabled(z);
    }

    private void aMS() {
    }

    private void aMT() {
    }

    private void ar(View view0) {
    }

    private void as(View view0) {
    }

    public double getDoubleValue() {
    }

    public float getFloatValue() {
        return this.etP.floatValue();
    }

    public int getIntValue() {
    }

    public String getPlainStringValue() {
    }

    public static void lambda$4dLlYs6uvyhWyfimrn4XoihLE-Y(CoordinateModeButtonCell coordinateModeButtonCell0, View view0, boolean z) {
    }

    public static void lambda$EE7dlyC9D8U0D86VHASF9sexz3Y(CoordinateModeButtonCell coordinateModeButtonCell0, View view0) {
    }

    public static boolean lambda$Q6ZJ44clxWRt8kJKZw4LoapqBAk(CoordinateModeButtonCell coordinateModeButtonCell0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    public static void lambda$T_aPMt7vo-cvjvKmj-vEapNjgv8(CoordinateModeButtonCell coordinateModeButtonCell0) {
    }

    public static void lambda$WC-8O5ZaLtgEELfQ1FCIlMd0SYc(CoordinateModeButtonCell coordinateModeButtonCell0, View view0) {
    }

    public static void lambda$x_uyhliamMpMJjwHxEd6G39DLAY(CoordinateModeButtonCell coordinateModeButtonCell0) {
    }

    public void setCannotExceedRange(boolean z) {
    }

    private void setEditText(boolean z) {
    }

    public void setInputType(int v) {
    }

    public void setOnValueChangedListener(OnValueChangedListener coordinateModeButtonCell$OnValueChangedListener0) {
        this.etW = coordinateModeButtonCell$OnValueChangedListener0;
    }

    public void setStepValue(double f) {
    }

    public void setUnit(String s) {
    }

    public void setValue(double f) {
    }
}

