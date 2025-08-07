package com.dji.industry.pilot.view.thermal.panel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ViewAnimator;
import butterknife.ButterKnife;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget;
import com.dji.industry.pilot.view.thermal.widget.ThermalPaletteListView;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;

public class ThermalSettingPanel extends FrameLayout implements KeyView {
    private Animation ceW;
    private KeyPresenter drg;
    private DJIKey duy;
    private Animation gKO;
    private Animation gKP;
    private Animation gKQ;
    private Animation gKR;
    private Animation gKS;
    private CameraIndex gKT;
    ViewGroup mContainer;
    ImageButton mIsothermBtn;
    IsothermSettingWidget mIsothermSettingWidget;
    ImageButton mPaletteBtn;
    ThermalPaletteListView mThermalPaletteListView;
    View mVerticalSplit;
    ViewAnimator mViewAnimator;

    public ThermalSettingPanel(Context context0) {
    }

    public ThermalSettingPanel(Context context0, AttributeSet attributeSet0) {
    }

    public ThermalSettingPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void au(View view0) {
    }

    private void bQm() {

        class com.dji.industry.pilot.view.thermal.panel.ThermalSettingPanel.1 implements Animation.AnimationListener {
            final ThermalSettingPanel gKU;

            com.dji.industry.pilot.view.thermal.panel.ThermalSettingPanel.1(ThermalSettingPanel thermalSettingPanel0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationEnd(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationRepeat(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationStart(Animation animation0) {
            }
        }

    }

    public void hide() {
    }

    public static void lambda$JN__aYrHuDzmF5lPno6XN26h190(ThermalSettingPanel thermalSettingPanel0, View view0) {
    }

    public void onClickBtn(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if(this.isInEditMode()) {
            return;
        }
        ButterKnife.bind(this);
        this.setVisibility(8);
        this.bQm();
        this.setOnClickListener(new -..Lambda.ThermalSettingPanel.JN__aYrHuDzmF5lPno6XN26h190(this));
        this.setClickable(true);
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.duy = ProductKey.create("ModelName");
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duy);
        this.drg.onStart();
        Model model0 = (Model)this.drg.getValue(this.duy);
        if(Model.MAVIC_2_ENTERPRISE_ADVANCED == model0) {
            this.mIsothermBtn.setVisibility(8);
            this.mPaletteBtn.setVisibility(8);
            this.mVerticalSplit.setVisibility(8);
            return;
        }
        this.mIsothermBtn.setVisibility(0);
        this.mPaletteBtn.setVisibility(0);
        this.mVerticalSplit.setVisibility(0);
        this.mIsothermBtn.setSelected(true);
        this.mViewAnimator.showNext();
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
    }

    public void setComponentIndex(CameraIndex cameraIndex0) {
    }

    public void show() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

