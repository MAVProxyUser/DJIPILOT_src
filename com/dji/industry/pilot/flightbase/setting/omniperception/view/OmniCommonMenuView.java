package com.dji.industry.pilot.flightbase.setting.omniperception.view;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract.Presenter;
import com.dji.industry.pilot.flightbase.setting.perception.items.FlashLightModeView;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import dji.common.flightcontroller.flightassistant.FillLightMode;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;

public class OmniCommonMenuView extends FrameLayout implements OnCheckedChangedListener, KeyView {
    private CompositeDisposable cCd;
    private DJIKey dLx;
    private Model dqS;
    private KeyPresenter drg;
    private Presenter edK;
    private boolean edV;
    private SimpleDialog edW;
    private volatile boolean edX;
    SwitcherCell mBackHomeAvoidSwitchCell;
    FlashLightModeView mBottomFlashLightModeView;
    SwitcherCell mPrecisionLandingSwitchCell;
    LinearLayout mPrecisionLandingView;
    FlashLightModeView mTopFlashLightModeView;
    TextView mVisualPositioningDetailContentTv;
    SwitcherCell mVisualPositioningSwitchCell;

    public OmniCommonMenuView(Context context0, AttributeSet attributeSet0, int v, Presenter omniPerceptionMenuContract$Presenter0) {
    }

    public OmniCommonMenuView(Context context0, AttributeSet attributeSet0, Presenter omniPerceptionMenuContract$Presenter0) {
    }

    public OmniCommonMenuView(Context context0, Presenter omniPerceptionMenuContract$Presenter0) {
    }

    private void Wwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
        this.edW = null;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FillLightMode fillLightMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter omniPerceptionMenuContract$Presenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FillLightMode fillLightMode0) {
    }

    private void X(View view0) throws Exception {
    }

    private void aHG() {
        if((this.edV) && (ProductTypeUtils.Kkkkkkk(this.dqS))) {
            this.mPrecisionLandingView.setVisibility(0);
            return;
        }
        this.mPrecisionLandingView.setVisibility(8);
    }

    private void ajs() {
    }

    private void aqe() {
    }

    private void eX(boolean z) {
    }

    private void eY(boolean z) {
    }

    private void eZ(boolean z) {
    }

    private void fa(boolean z) {
    }

    public static void lambda$12v-7xMyt4Lm_k68EC4c7JClgQ0(OmniCommonMenuView omniCommonMenuView0, DialogInterface dialogInterface0) {
    }

    public static void lambda$14fQcLwYyATfa3HVSlqZRQbTAkE(OmniCommonMenuView omniCommonMenuView0, View view0) {
    }

    public static void lambda$8tancswW3iiwOW8rcy3a9OmeLPY(OmniCommonMenuView omniCommonMenuView0, boolean z, Boolean boolean0) {
    }

    public static void lambda$GnQHT_qbLPoMTzD-S_4FYWSBHz8(OmniCommonMenuView omniCommonMenuView0, boolean z, Boolean boolean0) {
    }

    public static void lambda$NjcArlHnYBTXh9xRia42Ka3ySyw(OmniCommonMenuView omniCommonMenuView0, FillLightMode fillLightMode0) {
        omniCommonMenuView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fillLightMode0);
    }

    public static void lambda$Qgy4NN9mznXKUnnhaqf2o1JoVTw(OmniCommonMenuView omniCommonMenuView0, FillLightMode fillLightMode0) {
    }

    public static void lambda$WCb04G6HpMQHgctAzWTKyhBdByM(OmniCommonMenuView omniCommonMenuView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        omniCommonMenuView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(materialDialog0, dialogAction0);
    }

    public static void lambda$_7sRSNodOR14iGkD00F6H4sc6Go(OmniCommonMenuView omniCommonMenuView0, boolean z) {
    }

    public static void lambda$b_7MeotvJD9n6rUKMJZSMHb66sc(OmniCommonMenuView omniCommonMenuView0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$c0OdPUr6d87tyOd-uPOJ7Q7znFs(OmniCommonMenuView omniCommonMenuView0, boolean z, Boolean boolean0) {
    }

    public static void lambda$t_Es9x_y4I8sKFiJVeK0LDGK7s8(OmniCommonMenuView omniCommonMenuView0, SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        omniCommonMenuView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(switcherCell0, materialDialog0, dialogAction0);
    }

    public static void lambda$xjWDC-JqyuvwvGAfJXA6_yN1Q4s(OmniCommonMenuView omniCommonMenuView0, boolean z) {
    }

    public static void lambda$ysbmeRz_iNMKCZwnVP4UgAO0NTY(OmniCommonMenuView omniCommonMenuView0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void setDownwardVisionSystem(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

