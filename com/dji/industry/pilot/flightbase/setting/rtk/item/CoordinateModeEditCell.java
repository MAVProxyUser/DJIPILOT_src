package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.dji.industry.pandora.uikit.widget.SpinnerWidget;
import com.dji.industry.pilot.R.styleable;
import java.util.ArrayList;

public class CoordinateModeEditCell extends DividerConstraintLayout implements AdapterView.OnItemSelectedListener, OnValueChangedListener {
    public interface OnEditValueChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, int arg2, double arg3, double arg4, double arg5);
    }

    private boolean etT;
    protected NumberFormatEditText etZ;
    protected NumberFormatEditText eua;
    protected SpinnerWidget eub;
    private OnEditValueChangedListener euc;
    private double eud;
    private double eue;
    protected NumberFormatEditText euf;
    private double eug;
    private double euh;
    protected TextView mTitleTv;

    public CoordinateModeEditCell(Context context0) {
    }

    public CoordinateModeEditCell(Context context0, AttributeSet attributeSet0) {
    }

    public CoordinateModeEditCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
        LayoutInflater.from(context0).inflate(0x7F0D02D7, this, true);  // layout:setting_ui_rtk_adv_gps_mode_item2
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, styleable.CoordinateModeEditCell, v, 0);
        this.mTitleTv = (TextView)this.findViewById(0x7F0A0F8D);  // id:title_tv
        this.etZ = (NumberFormatEditText)this.findViewById(0x7F0A02E6);  // id:coordinate_degree_edit
        this.eua = (NumberFormatEditText)this.findViewById(0x7F0A02EA);  // id:coordinate_minute_edit
        this.euf = (NumberFormatEditText)this.findViewById(0x7F0A02EC);  // id:coordinate_second_edit
        this.eub = (SpinnerWidget)this.findViewById(0x7F0A02ED);  // id:coordinate_spinner
        if(typedArray0.hasValue(23)) {
            this.mTitleTv.setText(typedArray0.getString(23));
        }
        if(typedArray0.hasValue(24)) {
            this.mTitleTv.setTextColor(typedArray0.getColor(24, this.getResources().getColor(0x7F0600EE)));  // color:dic_color_c8_white
        }
        if(typedArray0.hasValue(25)) {
            this.mTitleTv.setTextSize(0, typedArray0.getDimension(25, 14.0f));
        }
        if(typedArray0.hasValue(16)) {
            this.euf.setAccuracy(typedArray0.getInt(16, 0));
        }
        if(typedArray0.hasValue(16)) {
            this.eua.setAccuracy(typedArray0.getInt(9, 0));
        }
        if(typedArray0.hasValue(16)) {
            this.etZ.setAccuracy(typedArray0.getInt(1, 0));
        }
        if(typedArray0.hasValue(18)) {
            this.eug = (double)typedArray0.getFloat(18, 0.0f);
            this.euf.setMaxValue(this.eug);
        }
        if(typedArray0.hasValue(11)) {
            this.eud = (double)typedArray0.getFloat(11, 0.0f);
            this.eua.setMaxValue(this.eud);
        }
        if(typedArray0.hasValue(3)) {
            this.etZ.setMaxValue(((double)typedArray0.getFloat(3, 0.0f)));
        }
        if(typedArray0.hasValue(19)) {
            this.euh = (double)typedArray0.getFloat(19, 0.0f);
            this.euf.setMinValue(this.euh);
        }
        if(typedArray0.hasValue(12)) {
            this.eue = (double)typedArray0.getFloat(12, 0.0f);
            this.eua.setMinValue(this.eue);
        }
        if(typedArray0.hasValue(4)) {
            this.etZ.setMinValue(((double)typedArray0.getFloat(4, 0.0f)));
        }
        if(typedArray0.hasValue(21)) {
            this.euf.setTextColor(typedArray0.getColor(21, this.getResources().getColor(0x7F0600EE)));  // color:dic_color_c8_white
        }
        if(typedArray0.hasValue(14)) {
            this.eua.setTextColor(typedArray0.getColor(14, this.getResources().getColor(0x7F0600EE)));  // color:dic_color_c8_white
        }
        if(typedArray0.hasValue(6)) {
            this.etZ.setTextColor(typedArray0.getColor(6, this.getResources().getColor(0x7F0600EE)));  // color:dic_color_c8_white
        }
        if(typedArray0.hasValue(22)) {
            this.euf.setTextSize(0, typedArray0.getDimension(22, 14.0f));
        }
        if(typedArray0.hasValue(15)) {
            this.eua.setTextSize(0, typedArray0.getDimension(22, 14.0f));
        }
        if(typedArray0.hasValue(7)) {
            this.etZ.setTextSize(0, typedArray0.getDimension(22, 14.0f));
        }
        if(typedArray0.hasValue(17)) {
            this.euf.setCannotExceedRange(typedArray0.getBoolean(17, false));
        }
        if(typedArray0.hasValue(10)) {
            this.eua.setCannotExceedRange(typedArray0.getBoolean(10, false));
        }
        if(typedArray0.hasValue(2)) {
            this.etZ.setCannotExceedRange(typedArray0.getBoolean(2, false));
        }
        if(typedArray0.hasValue(0)) {
            this.etT = typedArray0.getBoolean(0, false);
        }
        if(typedArray0.hasValue(8)) {
            CharSequence[] arr_charSequence = typedArray0.getTextArray(8);
            if(arr_charSequence != null && arr_charSequence.length > 0) {
                ArrayList arrayList0 = new ArrayList(arr_charSequence.length);
                for(int v1 = 0; v1 < arr_charSequence.length; ++v1) {
                    arrayList0.add(arr_charSequence[v1].toString());
                }
                this.eub.setEntries(arrayList0);
            }
        }
        typedArray0.recycle();
        this.etZ.setOnValueChangedListener(this);
        this.eua.setOnValueChangedListener(this);
        this.euf.setOnValueChangedListener(this);
        this.eub.setOnItemSelectedListener(this);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.item.NumberFormatEditText$OnValueChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormatEditText numberFormatEditText0, double f) {
    }

    public void aMU() {
    }

    public boolean aMV() {
    }

    public int getAccuracy() {
    }

    public int getDegreeValue() {
    }

    public int getMinuteValue() {
    }

    public float getSecondValue() {
    }

    public int getSpinnerPosition() {
    }

    public boolean getValueSymbol() {
        return this.etZ.getValueSymbol();
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView0) {
    }

    public void setDegreeValue(double f) {
        this.etZ.setValue(f);
    }

    public void setMinuteValue(double f) {
    }

    public void setOnEditValueChangedListener(OnEditValueChangedListener coordinateModeEditCell$OnEditValueChangedListener0) {
    }

    public void setSecondValue(double f) {
    }

    public void setSelectSpinner(int v) {
    }

    public void setSpinnerVisibility(boolean z) {
    }

    public void setValueSymbol(boolean z) {
    }
}

