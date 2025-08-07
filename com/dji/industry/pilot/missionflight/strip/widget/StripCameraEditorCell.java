package com.dji.industry.pilot.missionflight.strip.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;

public class StripCameraEditorCell extends DividerLinearLayout {
    public interface OnValueChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell arg1, float arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell arg1, String arg2);
    }

    private static final String TAG;
    private EditText cpu;
    private TextView cpv;
    private String cpx;
    private int dPb;
    private String etU;
    private int etV;
    private int fIt;
    private boolean fIu;
    public static final int fIw;
    private OnValueChangedListener fLk;
    private TextView mTitle;

    public StripCameraEditorCell(Context context0) {
    }

    public StripCameraEditorCell(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public StripCameraEditorCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    public StripCameraEditorCell(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Tr() {

        class com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell.1 implements TextWatcher {
            final StripCameraEditorCell fLl;

            com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell.1(StripCameraEditorCell stripCameraEditorCell0) {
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

    static EditText Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0) {
        return stripCameraEditorCell0.cpu;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0) {
        return stripCameraEditorCell0.fIu;
    }

    private void bqR() {
    }

    private float j(float f) {
    }

    public static void lambda$6kSpkKC1b0VQdhWKDlHVRkMHvy8(StripCameraEditorCell stripCameraEditorCell0, View view0, boolean z) {
    }

    public static boolean lambda$vKdMkVMU-nWsk-e31MS6AhcBm1I(StripCameraEditorCell stripCameraEditorCell0, TextView textView0, int v, KeyEvent keyEvent0) {
        return stripCameraEditorCell0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(textView0, v, keyEvent0);
    }

    private void setEditorValue(float f) {
    }

    public void setOnValueChangedListener(OnValueChangedListener stripCameraEditorCell$OnValueChangedListener0) {
    }

    public void setText(String s) {
    }

    public void setValue(float f) {
    }

    public void td(int v) {
    }
}

