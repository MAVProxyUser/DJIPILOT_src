package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class HyperanalyticButton extends ImageView implements View.OnClickListener, KeyView {
    private DisplayMode cKM;
    private boolean dDS;
    private KeyPresenter drg;
    private DJIKey dvq;
    private int dwT;
    private Presenter eWD;
    private DJIKey eXJ;
    private FlatCameraMode eXP;
    private DJIKey eYz;
    private DJIKey eZk;
    private SimpleDialog eim;
    private DJIKey fcz;
    private boolean feB;
    private boolean feC;
    private boolean feD;
    private DJIKey feE;
    private DJIKey feF;
    protected CompositeDisposable mCompositeDisposable;

    public HyperanalyticButton(Context context0) {
    }

    public HyperanalyticButton(Context context0, AttributeSet attributeSet0) {
    }

    public HyperanalyticButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    public HyperanalyticButton(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private static void Illlllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private void Illllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void asD() {
    }

    private void atd() {
    }

    private void bH(Boolean boolean0) throws Exception {
    }

    private boolean beu() {
    }

    private void id(boolean z) {
    }

    private void init() {
    }

    public static void lambda$oeVdiz2wFP-cZJ-HIO3UhA-8dHs(HyperanalyticButton hyperanalyticButton0, Boolean boolean0) {
        hyperanalyticButton0.bH(boolean0);
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    private void setFlatMode(FlatCameraMode settingsDefinitions$FlatCameraMode0) {
    }

    public void setKeyIndex(int v) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.feE)) {
            this.feB = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.eXJ)) {
            this.eXP = (FlatCameraMode)object0;
            return;
        }
        if(dJIKey0.equals(this.feF)) {
            this.dDS = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.eZk)) {
            this.feC = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.eYz)) {
            this.feD = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.fcz)) {
            this.cKM = (DisplayMode)object0;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

