package com.dji.industry.pilot.flightbase.setting.hd.items.sdr;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.OcuSyncFrequencyBand;
import dji.keysdk.AirLinkKey;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class SdrBandWidthTextCell extends TextCell implements KeyView {
    private DJIKey dZu;
    private KeyPresenter drg;
    private DJIKey eaF;
    private DJIKey eaG;
    private ChannelSelectionMode eaL;
    private OcuSyncFrequencyBand eaM;
    private CompositeDisposable mCompositeDisposable;

    public SdrBandWidthTextCell(Context context0) {
    }

    public SdrBandWidthTextCell(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public SdrBandWidthTextCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void aCU() {
    }

    private void init() {
        if(ProductTypeUtils.Kkkkkk(GlobalParamsManager.getInstance().bNK())) {
            this.setVisibility(0);
        }
        else {
            this.setVisibility(8);
        }
        this.mCompositeDisposable = new CompositeDisposable();
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.eaF = AirLinkKey.createOcuSyncLinkKey("Bandwidth");
        this.dZu = AirLinkKey.createOcuSyncLinkKey("FrequencyBand");
        this.eaG = AirLinkKey.createOcuSyncLinkKey("ChannelSelectionMode");
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eaF);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eaG);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dZu);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStart();
        }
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

