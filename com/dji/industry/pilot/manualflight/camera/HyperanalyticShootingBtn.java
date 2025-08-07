package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.playback.data.model.album.Album;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.SuperResolutionStatus;
import dji.common.camera.SuperResolutionState;
import dji.keysdk.DJIKey;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class HyperanalyticShootingBtn extends ImageView implements KeyView {
    private static final String TAG;
    private DJIKey cBR;
    private boolean dDS;
    private KeyPresenter drg;
    private int dwT;
    private DJIKey eXJ;
    private DJIKey eXL;
    private SuperResolutionState eXW;
    private static final int[] eYm;
    private DJIKey eYn;
    private DJIKey eYo;
    private DJIKey eYp;
    private int eYq;
    private boolean eYr;
    private SuperResolutionStatus eYs;
    private SuperResolutionState eYt;
    private FlatCameraMode eYu;
    private SimpleDialog eYv;
    private SimpleDialog eYw;
    private SimpleDialog eim;
    protected CompositeDisposable mCompositeDisposable;

    static {
    }

    public HyperanalyticShootingBtn(Context context0) {
    }

    public HyperanalyticShootingBtn(Context context0, AttributeSet attributeSet0) {
    }

    public HyperanalyticShootingBtn(Context context0, AttributeSet attributeSet0, int v) {
    }

    public HyperanalyticShootingBtn(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private static void Illlllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private void Illllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.eYr = true;
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eYo, new Object[0]).retry(3L).observeOn(AndroidSchedulers.eiu()).subscribe());
    }

    private void Illlllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Illllllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Illlllllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SuperResolutionStatus settingsDefinitions$SuperResolutionStatus0) {
    }

    private void aLl() {
        this.setSelected(this.dDS);
    }

    private void asD() {
    }

    private static void bp(Boolean boolean0) throws Exception {
    }

    private void hD(boolean z) {
        if(this.eYw != null && this.eYt != null && this.eYw != null) {
            boolean z1 = true;
            if(this.eYs.value() <= HyperanalyticShootingBtn.eYm.length - 1 && !this.eYw.isShowing()) {
                if((z) || this.eYs != SuperResolutionStatus.FINISH || this.eYt.getProgress() != 100) {
                    z1 = false;
                }
                this.hE(z1);
                TextView textView0 = (TextView)this.eYw.getCustomView().findViewById(0x7F0A0590);  // id:hyperanalytic_abnormal_tv
                TextView textView1 = (TextView)this.eYw.getCustomView().findViewById(0x7F0A0599);  // id:hyperanalytic_progress_tv
                TextView textView2 = (TextView)this.eYw.getCustomView().findViewById(0x7F0A0593);  // id:hyperanalytic_count_tv
                if(z1) {
                    textView0.setVisibility(8);
                }
                else {
                    textView0.setVisibility(0);
                    textView0.setText((z ? 0x7F11104A : HyperanalyticShootingBtn.eYm[this.eYs.value()]));  // string:hyperanalytic_exception_user "High-Res Grid shooting stopped"
                }
                int v = this.eYt.getCaptureColNum() * this.eYt.getCaptureRowNum();
                textView1.setText(this.eYt.getProgress() + "%");
                textView2.setText(this.eYt.getZoomCapturedCount() + "/" + v);
                if(this.eYr) {
                    this.eYr = false;
                }
                if(!this.eYw.isShowing()) {
                    this.eYw.show();
                }
            }
        }
    }

    private void hE(boolean z) {
        this.eYw.setTitle((z ? 0x7F111054 : 0x7F111056));  // string:hyperanalytic_shooting_success "High-Res Grid photo successfully"
    }

    private void init() {
    }

    public static void lambda$CX3RsW3Ey0CQ8mqS2QJ-VdMOFDA(HyperanalyticShootingBtn hyperanalyticShootingBtn0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        hyperanalyticShootingBtn0.Illlllllllllllllllll(materialDialog0, dialogAction0);
    }

    public static void lambda$Dz81pI7-AxPUr4phVx9TYvTldiA(Boolean boolean0) {
    }

    public static void lambda$FP18W4irZ41nMfp73TVqLQUYNFo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$TviKH13-N7Mi1c4SI8RlejpmAog(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$aCXEzCRpE1zs9632na1zASFygQo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$aFmIA_S0a5c7_Akw6WEuQu4Pnmo(HyperanalyticShootingBtn hyperanalyticShootingBtn0, Album album0) {
    }

    public static void lambda$ygbX5UTEkceI2AuUzi8ssCT7nxU(HyperanalyticShootingBtn hyperanalyticShootingBtn0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // android.view.View
    public boolean performClick() {
    }

    public void setCurrentMaxIndex(int v) {
    }

    public void setKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.eXL)) {
            this.dDS = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.eXJ)) {
            this.eYu = (FlatCameraMode)object0;
            return;
        }
        if(dJIKey0.equals(this.cBR)) {
            this.eXW = (SuperResolutionState)object0;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

