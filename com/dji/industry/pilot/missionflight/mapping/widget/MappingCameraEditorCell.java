package com.dji.industry.pilot.missionflight.mapping.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import java.util.Locale;

public class MappingCameraEditorCell extends DividerLinearLayout {
    public interface OnValueChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell arg1, float arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell arg1, String arg2);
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
    private OnValueChangedListener fIv;
    public static final int fIw;
    private TextView mTitle;

    public MappingCameraEditorCell(Context context0) {
    }

    public MappingCameraEditorCell(Context context0, AttributeSet attributeSet0) {
    }

    public MappingCameraEditorCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MappingCameraEditorCell(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.etV = -1;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, v);
    }

    private void Tr() {
        this.cpu.addTextChangedListener(new TextWatcher() {
            final MappingCameraEditorCell fIx;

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
        this.cpu.setOnEditorActionListener(new -..Lambda.MappingCameraEditorCell.pogQe0JTiIlJmoeMhl7W0Hibaf4(this));
        this.cpu.setOnFocusChangeListener(new -..Lambda.MappingCameraEditorCell.BgZkQJIKVbl8JMIF9IasX49ouRc(this));
    }

    private void Wwwwwwwwwwwwww(View view0, boolean z) {
    }

    static EditText Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0) {
        return mappingCameraEditorCell0.etU;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0) {
    }

    private void bqR() {
    }

    private float j(float f) {
        try {
            return this.etV == 1 ? ((float)Float.valueOf(String.format(Locale.US, "%.1f", f))) : ((float)Float.valueOf(String.format(Locale.US, "%.2f", f)));
        }
        catch(NumberFormatException numberFormatException0) {
            LogUtil.saveLog("MappingCameraEditorCell", "filterValue " + numberFormatException0.getMessage());
            return (float)this.fIt;
        }
    }

    public static void lambda$BgZkQJIKVbl8JMIF9IasX49ouRc(MappingCameraEditorCell mappingCameraEditorCell0, View view0, boolean z) {
    }

    public static boolean lambda$pogQe0JTiIlJmoeMhl7W0Hibaf4(MappingCameraEditorCell mappingCameraEditorCell0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    private void setEditorValue(float f) {
    }

    public void setOnValueChangedListener(OnValueChangedListener mappingCameraEditorCell$OnValueChangedListener0) {
    }

    public void setText(String s) {
    }

    public void setValue(float f) {
    }

    public void td(int v) {
    }
}

