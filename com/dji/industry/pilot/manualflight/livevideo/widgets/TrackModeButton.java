package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import butterknife.ButterKnife;
import com.dji.industry.pilot.domain.model.Diagnostics.Builder;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class TrackModeButton extends RelativeLayout implements View.OnClickListener {
    private Presenter eWD;
    private static final int[] fgs;
    private static final int[] fgt;
    private DisplayMode fgu;
    private PopupWindow fgv;
    private OnTrackingModeSelectedListener fgw;
    private CompositeDisposable mCompositeDisposable;
    ImageView mTrackingModeBtn;
    ImageView mTrackingModeIb;

    static {
    }

    public TrackModeButton(Context context0) {
    }

    public TrackModeButton(Context context0, AttributeSet attributeSet0) {
    }

    private void QQOOOOOO(Integer integer0) throws Exception {
    }

    private void QQOOOOOOO(Integer integer0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMode leftActionBar$TrackingMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0, String s) {
        RxBus.aWN().post(new Builder(diagnostics$DiagnosticsType0).gv(s).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.NOTIFY).apo());
    }

    private void bhs() {
        if(this.fgu == DisplayMode.PIP) {
            this.setVisibility(8);
            this.setTrackingMode(TrackingMode.None);
            return;
        }
        this.setVisibility(0);
    }

    private void bht() {
    }

    private void bhu() {
    }

    private void bhv() {
    }

    private void bhw() {
        this.mTrackingModeBtn.setImageResource(0x7F080484);  // drawable:ic_mode_inactive
    }

    public void hide() {
    }

    public void initState() {
        if((this.eWD.aot()) && (this.eWD.bdb())) {
            Disposable disposable0 = this.eWD.bel().subscribe(new -..Lambda.TrackModeButton.lA3YDDqrdhjhMkdpffp1mbdNue4(this));
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            Disposable disposable1 = this.eWD.ben().subscribe(new -..Lambda.TrackModeButton.FEAgcFTtgOEbDXG6TCBpbKYaqDM(this));
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable1);
        }
        if(this.eWD.bdF()) {
            this.bht();
        }
    }

    private void initView() {
        LayoutInflater.from(this.getContext()).inflate(0x7F0D0350, this);  // layout:view_livevideo_xt_track_btn
        ButterKnife.bind(this);
        this.mTrackingModeIb.setOnClickListener(this);
    }

    public static void lambda$FEAgcFTtgOEbDXG6TCBpbKYaqDM(TrackModeButton trackModeButton0, Integer integer0) {
    }

    public static void lambda$bHjcwmpdOOhcGbss9HgnfxOoZlI(TrackModeButton trackModeButton0) {
    }

    public static void lambda$lA3YDDqrdhjhMkdpffp1mbdNue4(TrackModeButton trackModeButton0, Integer integer0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventHotSpotEnable(Boolean boolean0) {
    }

    public void setOnTrackingModeSelectedListener(OnTrackingModeSelectedListener leftActionBar$OnTrackingModeSelectedListener0) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
        this.eWD = liveVideoContract$Presenter0;
    }

    public void setTrackingMode(TrackingMode leftActionBar$TrackingMode0) {
        if(this.eWD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(leftActionBar$TrackingMode0)) {
            RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_tracking_mode", leftActionBar$TrackingMode0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(leftActionBar$TrackingMode0);
            OnTrackingModeSelectedListener leftActionBar$OnTrackingModeSelectedListener0 = this.fgw;
            if(leftActionBar$OnTrackingModeSelectedListener0 != null) {
                leftActionBar$OnTrackingModeSelectedListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(leftActionBar$TrackingMode0);
            }
        }
    }

    public void setTrackingModeBtnState(boolean z) {
    }
}

