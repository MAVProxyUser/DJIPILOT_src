package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.dji.industry.pandora.uikit.widget.SpinnerWidget;

public class CoordinateModeDmEditCell extends DividerConstraintLayout implements AdapterView.OnItemSelectedListener, OnValueChangedListener {
    private boolean etT;
    protected NumberFormatEditText etZ;
    protected NumberFormatEditText eua;
    protected SpinnerWidget eub;
    private OnEditValueChangedListener euc;
    private double eud;
    private double eue;
    protected TextView mTitleTv;

    public CoordinateModeDmEditCell(Context context0) {
        this(context0, null, 0);
    }

    public CoordinateModeDmEditCell(Context context0, AttributeSet attributeSet0) {
    }

    public CoordinateModeDmEditCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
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
        return (int)this.eua.getValue();
    }

    public int getSpinnerPosition() {
        return this.eub.getSelectedItemPosition();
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
    }

    public void setMinuteValue(double f) {
        this.eua.setValue(f);
    }

    public void setOnEditValueChangedListener(OnEditValueChangedListener coordinateModeEditCell$OnEditValueChangedListener0) {
    }

    public void setSelectSpinner(int v) {
    }

    public void setSpinnerVisibility(boolean z) {
    }

    public void setValueSymbol(boolean z) {
        this.etZ.setValueSymbol(z);
    }
}

