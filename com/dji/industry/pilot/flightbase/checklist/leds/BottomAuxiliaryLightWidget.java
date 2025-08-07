package com.dji.industry.pilot.flightbase.checklist.leds;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.TabModeWidget.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.TabModeWidget;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import dji.common.flightcontroller.flightassistant.FillLightMode;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.ProductKey;
import io.reactivex.disposables.CompositeDisposable;

public class BottomAuxiliaryLightWidget extends RelativeLayout implements OnTabChangeListener, KeyView {
    private KeyPresenter dtQ;
    private DJIKey duy;
    private DJIKey dvA;
    private FillLightMode dvB;
    private boolean dvC;
    private Model dvD;
    FlightControllerRepository dvE;
    ImageView mAuxIv;
    private CompositeDisposable mCompositeDisposable;
    TabModeWidget mModeTab;
    TextView mTitle;

    public BottomAuxiliaryLightWidget(Context context0) {
        this(context0, null);
    }

    public BottomAuxiliaryLightWidget(Context context0, AttributeSet attributeSet0) {
    }

    public BottomAuxiliaryLightWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkk(Boolean boolean0) throws Exception {
        this.dvC = boolean0.booleanValue();
        this.asR();
    }

    private void Oooooooooo(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            ToastBox.iT(0x7F1100F7);  // string:app_operator_fail "Failed to operate, please try again."
            this.setCurrentTab(v);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.setCurrentTab(v);
    }

    private void Zzz(int v, int v1) {
    }

    private void asD() {
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dvA = FlightControllerKey.createFlightAssistantKey("BottomAuxiliaryLightMode");
        this.duy = ProductKey.create("ModelName");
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

    public static void lambda$6pxdRQHfKXkZ-XOwCLFiKzhiRL8(BottomAuxiliaryLightWidget bottomAuxiliaryLightWidget0, int v, int v1, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        bottomAuxiliaryLightWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, materialDialog0, dialogAction0);
    }

    public static void lambda$FJ2yX6HEIC2PEEbPu5jHdUxsjwk(BottomAuxiliaryLightWidget bottomAuxiliaryLightWidget0, Boolean boolean0) {
    }

    public static void lambda$oIdqiVioJrkYhNKg4Ltj3AduIT0(BottomAuxiliaryLightWidget bottomAuxiliaryLightWidget0, int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$tUJDD_tLnixJzPiM7zhGaB-dmSg(BottomAuxiliaryLightWidget bottomAuxiliaryLightWidget0, int v, Boolean boolean0) {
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

