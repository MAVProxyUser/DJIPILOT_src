package com.dji.industry.pilot.flightbase.setting.flyc.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class NoviceModeWidget extends SwitcherCell implements OnCheckedChangedListener, KeyView {
    private DJIKey dUJ;
    private DJIKey dUK;
    private boolean dUL;
    private boolean dUM;
    private KeyPresenter dtQ;
    private CompositeDisposable mCompositeDisposable;

    public NoviceModeWidget(Context context0) {
    }

    public NoviceModeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public NoviceModeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Ss(Boolean boolean0) throws Exception {
    }

    private void initialize() {
        this.mCompositeDisposable = new CompositeDisposable();
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dUJ = FlightControllerKey.create("AreMotorsOn");
        this.dUK = FlightControllerKey.create("NoviceModeEnabled");
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dUJ);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dUK);
        this.setOnCheckedChangedListener(this);
    }

    public static void lambda$8RZaRDZdCcIX_mrNhnl3GUZ8gUo(NoviceModeWidget noviceModeWidget0, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
        if(this.dUM == z) {
            return;
        }
        if((z) && (this.dUL)) {
            CommonAlertDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("", this.getContext(), new OnClickListener() {
                final NoviceModeWidget dUN;

                @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                public void aB(boolean z) {
                }

                @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                public void aC(boolean z) {
                }
            }).setCancelable(false);
            return;
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dUK, Boolean.valueOf(z)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.NoviceModeWidget.8RZaRDZdCcIX_mrNhnl3GUZ8gUo(this)));
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

