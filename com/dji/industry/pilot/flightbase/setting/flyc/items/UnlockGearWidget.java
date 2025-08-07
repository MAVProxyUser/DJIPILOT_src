package com.dji.industry.pilot.flightbase.setting.flyc.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.reporter.Reporter;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class UnlockGearWidget extends SwitcherCell implements OnCheckedChangedListener, KeyView {
    private Model dFC;
    private DJIKey dTY;
    private DJIKey dUO;
    private KeyPresenter dtQ;
    private CompositeDisposable mCompositeDisposable;
    private boolean oQ;

    public UnlockGearWidget(Context context0) {
    }

    public UnlockGearWidget(Context context0, AttributeSet attributeSet0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            this.aDS();
            return;
        }
        Reporter.getInstance().Wwwwwwwwwww("DPilot_droneset_flyc_gear_protect", "edit_result", String.valueOf((z ? 2 : 1)));
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnlockGearWidget unlockGearWidget0, boolean z) {
    }

    private void aBb() {
        if(ProductTypeUtils.Kkkkkkkkkkkkkkkkkkkkkkk(this.dFC)) {
            this.setVisibility(0);
            return;
        }
        this.setVisibility(8);
    }

    public void aDS() {
    }

    private void initialize() {
    }

    public static void lambda$XjN85MIZfnIMFGvnTu9W2YsuJj8(UnlockGearWidget unlockGearWidget0, boolean z, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {

        class com.dji.industry.pilot.flightbase.setting.flyc.items.UnlockGearWidget.1 implements OnClickListener {
            final UnlockGearWidget dUQ;

            com.dji.industry.pilot.flightbase.setting.flyc.items.UnlockGearWidget.1(UnlockGearWidget unlockGearWidget0) {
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

    private void setGearHideEnable(boolean z) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dUO, Boolean.valueOf(z)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.UnlockGearWidget.XjN85MIZfnIMFGvnTu9W2YsuJj8(this, z)));
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

