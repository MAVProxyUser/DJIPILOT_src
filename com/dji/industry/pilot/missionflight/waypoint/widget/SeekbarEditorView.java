package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class SeekbarEditorView extends RelativeLayout {
    private float afV;
    private float cpQ;
    private float cpR;
    EditText editor;
    private float fUv;
    private float fUw;
    private PublishSubject fWp;
    private float fYR;
    private float fYS;
    private boolean fYT;
    private DecimalFormatSymbols fYU;
    private boolean fYV;
    private DecimalFormat mDecimalFormat;
    TextView maxView;
    TextView minView;
    SeekBar seekBar;

    public SeekbarEditorView(Context context0) {
    }

    public SeekbarEditorView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.fUv = -1.0f;
        this.fUw = -1.0f;
        this.fYR = 1.0f;
        this.fYS = 1.0f;
        this.fYT = false;
        this.fYU = new DecimalFormatSymbols(Locale.US);
        this.fWp = PublishSubject.ekT();
        this.init();
    }

    public SeekbarEditorView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Www(View view0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekbarEditorView seekbarEditorView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekbarEditorView seekbarEditorView0) {
    }

    static DecimalFormat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekbarEditorView seekbarEditorView0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekbarEditorView seekbarEditorView0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekbarEditorView seekbarEditorView0) {
        return seekbarEditorView0.fYS;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekbarEditorView seekbarEditorView0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekbarEditorView seekbarEditorView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekbarEditorView seekbarEditorView0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, int v, boolean z) {
    }

    private void bwF() {
    }

    private void bwG() {
    }

    private void bwH() {
    }

    public Observable getValueObservable() {
    }

    private void init() {

        class com.dji.industry.pilot.missionflight.waypoint.widget.SeekbarEditorView.1 implements TextWatcher {
            final SeekbarEditorView fYW;

            com.dji.industry.pilot.missionflight.waypoint.widget.SeekbarEditorView.1(SeekbarEditorView seekbarEditorView0) {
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


        class com.dji.industry.pilot.missionflight.waypoint.widget.SeekbarEditorView.2 implements SeekBar.OnSeekBarChangeListener {
            final SeekbarEditorView fYW;

            com.dji.industry.pilot.missionflight.waypoint.widget.SeekbarEditorView.2() {
                SeekbarEditorView.this = seekbarEditorView0;
                super();
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar0) {
            }
        }

    }

    public void jY(boolean z) {
    }

    private Float kz(String s) {
    }

    public static boolean lambda$W7Ng3J1obnMLQyOmvz6ARTuGRxQ(SeekbarEditorView seekbarEditorView0, View view0, MotionEvent motionEvent0) {
    }

    public static void lambda$e7ZPIHv4sFdQ4w1l5YmK9z3H5Bk(SeekbarEditorView seekbarEditorView0, View view0, boolean z) {
    }

    public static boolean lambda$yD61o8Gps6SKKtbMWcoNDdjJuV0(SeekbarEditorView seekbarEditorView0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    public void setEditable(boolean z) {
    }

    public void setValue(float f) {
    }

    private void uy(int v) {
    }

    public String uz(int v) {
        StringBuilder stringBuilder0 = new StringBuilder("0");
        if(v > 0) {
            stringBuilder0.append(".");
            for(int v1 = 0; v1 < v; ++v1) {
                stringBuilder0.append("#");
            }
        }
        return stringBuilder0.toString();
    }
}

