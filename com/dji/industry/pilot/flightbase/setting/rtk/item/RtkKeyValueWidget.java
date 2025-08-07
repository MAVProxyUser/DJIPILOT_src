package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import java.util.Locale;

public class RtkKeyValueWidget extends DividerLinearLayout {
    public interface OnValueChangedListener {
        void onValueChanged(RtkKeyValueWidget arg1, double arg2, double arg3);
    }

    private int accuracy;
    private String cpx;
    private TextView eva;
    private EditText evb;
    private String evc;
    private String evd;
    private String eve;
    private int evf;
    private boolean evg;
    private OnValueChangedListener evh;
    public static final String evi;
    private int max;
    private int min;
    private int valueColor;

    public RtkKeyValueWidget(Context context0, AttributeSet attributeSet0) {
    }

    private void Wwwwwwwwww(View view0, boolean z) {
        if(!z) {
            String s = this.cpx;
            if(s != null) {
                this.evb.setText(s);
                this.cpx = null;
            }
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkKeyValueWidget rtkKeyValueWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    static EditText Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkKeyValueWidget rtkKeyValueWidget0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkKeyValueWidget rtkKeyValueWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkKeyValueWidget rtkKeyValueWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkKeyValueWidget rtkKeyValueWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkKeyValueWidget rtkKeyValueWidget0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkKeyValueWidget rtkKeyValueWidget0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkKeyValueWidget rtkKeyValueWidget0, String s) {
    }

    private void aNh() {
    }

    protected void aNi() {

        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkKeyValueWidget.1 implements TextWatcher {
            final RtkKeyValueWidget evj;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkKeyValueWidget.1(RtkKeyValueWidget rtkKeyValueWidget0) {
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                if(RtkKeyValueWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.evj) == null) {
                    RtkKeyValueWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.evj, charSequence0.toString());
                }
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        }

    }

    public double getValue() {
    }

    private void initView() {
    }

    public static void lambda$agIS-dwr0R-1Pky1yi4-68wFNIQ(RtkKeyValueWidget rtkKeyValueWidget0, View view0, boolean z) {
    }

    public static boolean lambda$z33CKPyTrZ20lRA9hVGpKNdgdLA(RtkKeyValueWidget rtkKeyValueWidget0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    public void setEditTextBackground(int v) {
    }

    public void setEditTextEnabled(boolean z) {
    }

    public void setOnValueChangedListener(OnValueChangedListener rtkKeyValueWidget$OnValueChangedListener0) {
    }

    public void setValue(double f) {
        if(f == 0.0) {
            this.evb.setText("N/A");
        }
        else {
            this.evb.setText(String.format(Locale.US, "%." + this.accuracy + "f", f));
        }
        this.cpx = null;
    }
}

