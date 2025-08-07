package com.dji.industry.pilot.flightbase.setting.perception.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.flightassistant.FillLightMode;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class FlashLightModeView extends SpinnerCell implements OnItemSelectedListener, KeyView {
    private DJIKey dRB;
    private DJIKey dRC;
    private FillLightMode dRD;
    private FillLightMode dRE;
    private DJIKey dTY;
    private Model dqS;
    private KeyPresenter drg;
    private static final int ehL;
    private static final int ehM;
    private int ehN;
    private CompositeDisposable mCompositeDisposable;

    public FlashLightModeView(Context context0) {
        this(context0, null);
    }

    public FlashLightModeView(Context context0, AttributeSet attributeSet0) {
    }

    public FlashLightModeView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public FlashLightModeView(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0);
        this.init();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FillLightMode fillLightMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FillLightMode fillLightMode0) {
    }

    private void aGu() {
    }

    private void aIV() {
    }

    protected void init() {
    }

    public static void lambda$Mo9ftzZcDmqqwltNOOCo9w0L40g(FlashLightModeView flashLightModeView0, int v, Boolean boolean0) {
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

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if((dJIKey0.equals(this.dRB)) || (dJIKey0.equals(this.dRC))) {
            this.aGu();
        }
        else if(dJIKey0.equals(this.dTY)) {
            this.aIV();
            this.aGu();
            return;
        }
    }
}

