package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalMeasurementMode;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalProfile;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

public class ThermalMeteringButton extends FrameLayout implements View.OnClickListener, KeyView {
    private DisplayMode cKM;
    private PopupWindow cns;
    private KeyPresenter drg;
    private DJIKey dvq;
    private int dwT;
    private Presenter eWD;
    private CameraType fdf;
    private CameraType fdg;
    private int flY;
    private ImageView ftp;
    private ThermalProfile ftq;
    private ThermalMeasurementMode ftr;
    private CompositeDisposable mCompositeDisposable;
    ImageView mImageView;
    ImageView mStateView;

    public ThermalMeteringButton(Context context0) {
        this(context0, null);
    }

    public ThermalMeteringButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ThermalMeteringButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    public ThermalMeteringButton(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void QQOOO(Integer integer0) throws Exception {
    }

    private void SP() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeteringButton thermalMeteringButton0) {
    }

    static ThermalProfile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeteringButton thermalMeteringButton0, ThermalProfile cameraSetting$ThermalProfile0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeteringButton thermalMeteringButton0) {
        thermalMeteringButton0.bfJ();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeteringButton thermalMeteringButton0, ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {
    }

    protected void amQ() {
    }

    private void asD() {
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dvq = CameraKey.create("CameraType", this.dwT);
    }

    private void bfJ() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.ThermalMeteringButton.2 implements Consumer {
            final ThermalMeteringButton fts;

            com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.ThermalMeteringButton.2(ThermalMeteringButton thermalMeteringButton0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    public void bgH() {
        if(this.drg == null) {
            null.onStop();
        }
        this.setVisibility(8);
    }

    private void bgS() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.ThermalMeteringButton.1 implements Consumer {
            final ThermalMeteringButton fts;

            com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.ThermalMeteringButton.1() {
                ThermalMeteringButton.this = thermalMeteringButton0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalProfile cameraSetting$ThermalProfile0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ThermalProfile)object0));
            }
        }

    }

    private void bjG() {
    }

    private void bjH() {
    }

    private void bjI() {
        this.mStateView.setImageResource(0x7F080484);  // drawable:ic_mode_inactive
    }

    private int getTempUnitRes() {
    }

    public static void lambda$Y9AYI6MU_TUeeG6C32gvOmiN120(ThermalMeteringButton thermalMeteringButton0) {
    }

    public static void lambda$zac-eA9pMlhwJCp44fYKTAVaU9I(ThermalMeteringButton thermalMeteringButton0, Integer integer0) {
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

    public void onTempUnitChanged(Integer integer0) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setKeyIndex(int v) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.ThermalMeteringButton.3 {
        static final int[] ftt;

        static {
        }
    }

}

