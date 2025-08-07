package com.dji.industry.pilot.flightbase.checklist.leds;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.widget.TabModeWidget.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.TabModeWidget;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import dji.common.flightcontroller.flightassistant.FillLightMode;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class TopAuxiliaryLightWidget extends RelativeLayout implements OnTabChangeListener, KeyView {
    private KeyPresenter dtQ;
    private DJIKey duy;
    private DJIKey dvA;
    private FillLightMode dvB;
    private boolean dvC;
    private Model dvD;
    FlightControllerRepository dvE;
    ImageView mAuxIv;
    private CompositeDisposable mCompositeDisposable;
    View mLineView;
    TabModeWidget mModeTab;
    TextView mTitle;

    public TopAuxiliaryLightWidget(Context context0) {
    }

    public TopAuxiliaryLightWidget(Context context0, AttributeSet attributeSet0) {
    }

    public TopAuxiliaryLightWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private void Oooooooooo(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void asD() {
    }

    private void asR() {
        if((ProductTypeUtils.Wwwwwwwww(this.dvD)) && !this.dvC) {
            this.setVisibility(0);
            return;
        }
        this.setVisibility(8);
    }

    private void initView() {
    }

    public static void lambda$--eOtZrQLyDfD72934s-e23pk5s(TopAuxiliaryLightWidget topAuxiliaryLightWidget0, Boolean boolean0) {
        topAuxiliaryLightWidget0.Kkkkkkkkk(boolean0);
    }

    public static void lambda$S2ut3osF_YiBX8VUHd7UQj7Be3k(TopAuxiliaryLightWidget topAuxiliaryLightWidget0, int v, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.TabModeWidget$OnTabChangeListener
    public void onTabChanged(int v, int v1) {
    }

    private void setCurrentTab(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dvA)) {
            this.dvB = (FillLightMode)object0;
            this.setCurrentTab(this.dvB.value());
            return;
        }
        if(dJIKey0.equals(this.duy)) {
            this.dvD = (Model)object0;
            this.asR();
        }
    }
}

