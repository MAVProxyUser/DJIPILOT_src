package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View.OnFocusChangeListener;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView.OnEditorActionListener;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pilot.utils.GpsUtils;
import java.util.Locale;

public class SimpleTimeFormatGPSEditView extends FrameLayout implements TextWatcher, View.OnFocusChangeListener, TextView.OnEditorActionListener {
    public interface OnValueChangedListener {
        void onValueChanged(double arg1, double arg2);
    }

    private EditText fYY;
    private OnValueChangedListener fYZ;
    ConstraintLayout mClTimeFormat;
    EditText mEtTFLatitudeDegree;
    EditText mEtTFLatitudeMin;
    EditText mEtTFLatitudeSecond;
    EditText mEtTFLongitudeDegree;
    EditText mEtTFLongitudeMin;
    EditText mEtTFLongitudeSecond;
    private double mLat;
    private double mLng;

    public SimpleTimeFormatGPSEditView(Context context0) {
    }

    public SimpleTimeFormatGPSEditView(Context context0, AttributeSet attributeSet0) {
    }

    public SimpleTimeFormatGPSEditView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwww(double f, double f1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, boolean z1) {
    }

    private static CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CharSequence charSequence0, int v1, int v2, Spanned spanned0, int v3, int v4) {
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    private void bwI() {
    }

    public void destroy() {
    }

    private double getInputLatitude() {
    }

    private double getInputLongitude() {
    }

    private void jV(boolean z) {
        if(z) {
            double[] arr_f = GpsUtils.Wwwwwww(this.mLat);
            this.mEtTFLatitudeDegree.setText(String.format(Locale.US, "%d", ((int)arr_f[0])));
            this.mEtTFLatitudeMin.setText(String.format(Locale.US, "%d", ((int)arr_f[1])));
            this.mEtTFLatitudeSecond.setText(String.format(Locale.US, "%.3f", ((double)arr_f[2])));
            this.mEtTFLatitudeDegree.setTextColor(this.getResources().getColor(0x7F06007D));  // color:colorAccent
            this.mEtTFLatitudeMin.setTextColor(this.getResources().getColor(0x7F06007D));  // color:colorAccent
            this.mEtTFLatitudeSecond.setTextColor(this.getResources().getColor(0x7F06007D));  // color:colorAccent
            return;
        }
        double[] arr_f1 = GpsUtils.Wwwwwww(this.mLng);
        this.mEtTFLongitudeDegree.setText(String.format(Locale.US, "%d", ((int)arr_f1[0])));
        this.mEtTFLongitudeMin.setText(String.format(Locale.US, "%d", ((int)arr_f1[1])));
        this.mEtTFLongitudeSecond.setText(String.format(Locale.US, "%.3f", ((double)arr_f1[2])));
        this.mEtTFLongitudeDegree.setTextColor(this.getResources().getColor(0x7F06007D));  // color:colorAccent
        this.mEtTFLongitudeMin.setTextColor(this.getResources().getColor(0x7F06007D));  // color:colorAccent
        this.mEtTFLongitudeSecond.setTextColor(this.getResources().getColor(0x7F06007D));  // color:colorAccent
    }

    public static CharSequence lambda$HyxgrOhNG1ND8ErVGh-RK-pAXRg(int v, CharSequence charSequence0, int v1, int v2, Spanned spanned0, int v3, int v4) {
    }

    @Override  // android.widget.TextView$OnEditorActionListener
    public boolean onEditorAction(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    @Override  // android.view.View$OnFocusChangeListener
    public void onFocusChange(View view0, boolean z) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    public void setEnable(boolean z) {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    public void setOnValueChangedListener(OnValueChangedListener simpleTimeFormatGPSEditView$OnValueChangedListener0) {
    }

    private InputFilter uA(int v) {
        return new -..Lambda.SimpleTimeFormatGPSEditView.HyxgrOhNG1ND8ErVGh-RK-pAXRg(v);
    }
}

