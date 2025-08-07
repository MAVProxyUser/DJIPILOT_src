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
import com.dji.industry.pandora.uikit.widget.ToastBox;
import dji.common.util.LocationUtils;
import java.util.Locale;

public class SimpleTimeFormatGPSEditView2 extends FrameLayout implements TextWatcher, View.OnFocusChangeListener, TextView.OnEditorActionListener {
    public interface OnValueChangedListener {
        void onValueChanged(double arg1, double arg2);
    }

    private EditText fYY;
    private OnValueChangedListener fZa;
    EditText mEtTFLatitudeDegree;
    EditText mEtTFLatitudeMin;
    EditText mEtTFLongitudeDegree;
    EditText mEtTFLongitudeMin;
    private double mLat;
    private double mLng;

    public SimpleTimeFormatGPSEditView2(Context context0) {
    }

    public SimpleTimeFormatGPSEditView2(Context context0, AttributeSet attributeSet0) {
    }

    public SimpleTimeFormatGPSEditView2(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwww(double f, double f1) {
        this.setLatitude(f);
        this.setLongitude(f1);
    }

    private float[] Wwwwwwww(double f) {
        return new float[]{((float)(((int)f))), ((float)Math.abs(f - ((double)(((int)f))))) * 60.0f};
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
        this.mEtTFLongitudeDegree.addTextChangedListener(this);
        this.mEtTFLongitudeDegree.setOnEditorActionListener(this);
        this.mEtTFLongitudeDegree.setOnFocusChangeListener(this);
        this.mEtTFLongitudeMin.addTextChangedListener(this);
        this.mEtTFLongitudeMin.setOnEditorActionListener(this);
        this.mEtTFLongitudeMin.setOnFocusChangeListener(this);
        this.mEtTFLongitudeMin.setFilters(new InputFilter[]{this.uA(4)});
        this.mEtTFLatitudeDegree.addTextChangedListener(this);
        this.mEtTFLatitudeDegree.setOnEditorActionListener(this);
        this.mEtTFLatitudeDegree.setOnFocusChangeListener(this);
        this.mEtTFLatitudeMin.addTextChangedListener(this);
        this.mEtTFLatitudeMin.setOnEditorActionListener(this);
        this.mEtTFLatitudeMin.setOnFocusChangeListener(this);
        this.mEtTFLatitudeMin.setFilters(new InputFilter[]{this.uA(4)});
    }

    public void destroy() {
    }

    private double getInputLatitude() {
    }

    private double getInputLongitude() {
    }

    private void jV(boolean z) {
        if(z) {
            float[] arr_f = this.Wwwwwwww(this.mLat);
            this.mEtTFLatitudeDegree.setText(String.format(Locale.US, "%d", ((int)arr_f[0])));
            this.mEtTFLatitudeMin.setText(String.format(Locale.US, "%.4f", ((float)arr_f[1])));
            this.mEtTFLatitudeDegree.setTextColor(this.getResources().getColor(0x7F06007D));  // color:colorAccent
            this.mEtTFLatitudeMin.setTextColor(this.getResources().getColor(0x7F06007D));  // color:colorAccent
            return;
        }
        float[] arr_f1 = this.Wwwwwwww(this.mLng);
        this.mEtTFLongitudeDegree.setText(String.format(Locale.US, "%d", ((int)arr_f1[0])));
        this.mEtTFLongitudeMin.setText(String.format(Locale.US, "%.4f", ((float)arr_f1[1])));
        this.mEtTFLongitudeDegree.setTextColor(this.getResources().getColor(0x7F06007D));  // color:colorAccent
        this.mEtTFLongitudeMin.setTextColor(this.getResources().getColor(0x7F06007D));  // color:colorAccent
    }

    public static CharSequence lambda$hlono8Ija4-IDon7AK2KxMw1KZg(int v, CharSequence charSequence0, int v1, int v2, Spanned spanned0, int v3, int v4) {
    }

    @Override  // android.widget.TextView$OnEditorActionListener
    public boolean onEditorAction(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    @Override  // android.view.View$OnFocusChangeListener
    public void onFocusChange(View view0, boolean z) {
        if(z) {
            this.fYY = (EditText)view0;
        }
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    public void setEnable(boolean z) {
    }

    public void setLatitude(double f) {
        if(LocationUtils.validateLatitude(f)) {
            ToastBox.dh("Invalid Latitude");
            return;
        }
        this.mLat = f;
        this.jV(true);
    }

    public void setLongitude(double f) {
    }

    public void setOnValueChangedListener(OnValueChangedListener simpleTimeFormatGPSEditView2$OnValueChangedListener0) {
    }

    private InputFilter uA(int v) {
    }
}

