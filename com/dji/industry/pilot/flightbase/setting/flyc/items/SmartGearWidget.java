package com.dji.industry.pilot.flightbase.setting.flyc.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.ProductKey;
import io.reactivex.disposables.CompositeDisposable;

public class SmartGearWidget extends SwitcherCell implements OnCheckedChangedListener, KeyView {
    private Model dFC;
    private DJIKey dTY;
    private DJIKey dUO;
    private KeyPresenter dtQ;
    private CompositeDisposable mCompositeDisposable;
    private boolean oQ;

    public SmartGearWidget(Context context0) {
    }

    public SmartGearWidget(Context context0, AttributeSet attributeSet0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartGearWidget smartGearWidget0, boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartGearWidget smartGearWidget0) {
    }

    private void aBb() {
    }

    private void initialize() {
        this.mCompositeDisposable = new CompositeDisposable();
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dTY = ProductKey.create("ModelName");
        this.dUO = FlightControllerKey.create("LandingGearAutomaticMovementEnabled");
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTY);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dUO);
        this.setOnCheckedChangedListener(this);
    }

    public static void lambda$4tZqaMQpDGXiURGIahS-_tJJt_s(SmartGearWidget smartGearWidget0, boolean z, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {

        class com.dji.industry.pilot.flightbase.setting.flyc.items.SmartGearWidget.1 implements OnClickListener {
            final SmartGearWidget dUP;

            com.dji.industry.pilot.flightbase.setting.flyc.items.SmartGearWidget.1(SmartGearWidget smartGearWidget0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void setAutomaticMovementEnabled(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dTY)) {
            this.dFC = (Model)object0;
            return;
        }
        if(dJIKey0.equals(this.dUO)) {
            this.oQ = ((Boolean)object0).booleanValue();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

