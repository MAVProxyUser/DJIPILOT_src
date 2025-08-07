package com.dji.industry.pilot.flightbase.setting.hd.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.reporter.Reporter;
import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.LightbridgeFrequencyBand;
import dji.common.airlink.OcuSyncFrequencyBand;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class FrequencyTabSelectCell extends TabSelectCell implements OnTabChangeListener, KeyView {
    private static final String TAG;
    private DJIKey dLx;
    private boolean dYt;
    private OcuSyncFrequencyBand dZA;
    private OcuSyncFrequencyBand[] dZB;
    private ChannelSelectionMode dZC;
    private String dZD;
    private String[] dZE;
    private Disposable dZF;
    private boolean dZG;
    private DJIKey dZu;
    private DJIKey dZv;
    private DJIKey dZw;
    private DJIKey dZx;
    private LightbridgeFrequencyBand dZy;
    private LightbridgeFrequencyBand[] dZz;
    private Model dqS;
    private KeyPresenter drg;
    private CompositeDisposable mCompositeDisposable;

    public FrequencyTabSelectCell(Context context0) {
        this(context0, null);
    }

    public FrequencyTabSelectCell(Context context0, AttributeSet attributeSet0) {
    }

    public FrequencyTabSelectCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, LightbridgeFrequencyBand lightbridgeFrequencyBand0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, OcuSyncFrequencyBand ocuSyncFrequencyBand0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeFrequencyBand lightbridgeFrequencyBand0) {
        String s;
        switch(com.dji.industry.pilot.flightbase.setting.hd.items.FrequencyTabSelectCell.1.dZI[lightbridgeFrequencyBand0.ordinal()]) {
            case 1: {
                s = "2";
                Reporter.getInstance().Wwwwwwwwwww("DPilot_droneset_frequency", "edit_result", s);
                return;
            }
            case 2: {
                s = "4";
                Reporter.getInstance().Wwwwwwwwwww("DPilot_droneset_frequency", "edit_result", s);
                return;
            }
            default: {
                s = "1";
                Reporter.getInstance().Wwwwwwwwwww("DPilot_droneset_frequency", "edit_result", s);
                return;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncFrequencyBand ocuSyncFrequencyBand0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncFrequencyBand[] arr_ocuSyncFrequencyBand) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncFrequencyBand ocuSyncFrequencyBand0, boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabSelectCell$OnTabChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabSelectCell tabSelectCell0, int v, int v1) {
    }

    private void aGs() {
    }

    private void aGt() {
        if(("JP".equalsIgnoreCase(this.dZD)) && this.dZy == LightbridgeFrequencyBand.FREQUENCY_BAND_5_DOT_7_GHZ) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dZu, LightbridgeFrequencyBand.FREQUENCY_BAND_2_DOT_4_GHZ).onErrorReturnItem(Boolean.valueOf(false)).subscribe());
        }
    }

    private void aGu() {
    }

    private void aGv() {
    }

    private void aGx() {
    }

    private void init() {
    }

    public static void lambda$FQd21A0EyjLsaV0pmHr1b197wSU(FrequencyTabSelectCell frequencyTabSelectCell0, int v, LightbridgeFrequencyBand lightbridgeFrequencyBand0, Boolean boolean0) {
    }

    public static void lambda$gsUlNxBxntNflClq4qwkg44bjNk(FrequencyTabSelectCell frequencyTabSelectCell0) {
    }

    public static void lambda$iCHnqPKJJHMClWqlMhIodV5VNXg(FrequencyTabSelectCell frequencyTabSelectCell0, int v, OcuSyncFrequencyBand ocuSyncFrequencyBand0, Boolean boolean0) {
        frequencyTabSelectCell0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ocuSyncFrequencyBand0, boolean0);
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

    class com.dji.industry.pilot.flightbase.setting.hd.items.FrequencyTabSelectCell.1 {
        static final int[] dZH;
        static final int[] dZI;

        static {
        }
    }

}

