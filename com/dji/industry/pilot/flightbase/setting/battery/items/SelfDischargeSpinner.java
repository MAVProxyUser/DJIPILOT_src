package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.battery.BatteryOverview;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class SelfDischargeSpinner extends SpinnerCell implements OnItemSelectedListener, KeyView {
    private DJIKey dND;
    private BatteryOverview[] dOa;
    private int dOz;
    private static final int dPf;
    private DJIKey dPg;
    private DJIKey dPh;
    private int dPi;
    private Model dqS;
    private KeyPresenter dtQ;
    private CompositeDisposable mCompositeDisposable;

    public SelfDischargeSpinner(Context context0) {
        this(context0, null);
    }

    public SelfDischargeSpinner(Context context0, AttributeSet attributeSet0) {
    }

    public SelfDischargeSpinner(Context context0, AttributeSet attributeSet0, int v) {
    }

    public SelfDischargeSpinner(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.init();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void aBa() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell
    public int getLayoutId() {
    }

    private void init() {
    }

    public static void lambda$A4LFfRXnTGqhGuse9TyFlAzPg1w(SelfDischargeSpinner selfDischargeSpinner0, int v, Boolean boolean0) {
    }

    private void nD(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public void setIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void updateView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

