package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.RCButtonEvent;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class XT2DisplayModeWidget extends DividerRelativeLayout implements View.OnClickListener, KeyView {
    private static final String TAG;
    private KeyPresenter drg;
    private DJIKey dvq;
    private CameraType dwG;
    private String eFQ;
    private Presenter eWD;
    private int fcY;
    private boolean feC;
    private DJIKey fsN;
    private DJIKey fsO;
    private DJIKey fsP;
    private boolean fsR;
    private boolean fsS;
    private int fsq;
    private int fsr;
    private static final String ftb;
    private DJIKey ftc;
    private PopupWindow ftd;
    private int ftv;
    ImageView mActiveBtn;
    private CompositeDisposable mCompositeDisposable;
    TextView mCurrentDisplayModeTv;
    CardView mXt2DisplayModeWrapper;

    public XT2DisplayModeWidget(Context context0) {
    }

    public XT2DisplayModeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public XT2DisplayModeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public XT2DisplayModeWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.ftv = -1;
        this.eFQ = "";
        this.initView();
    }

    private void QQOO(Integer integer0) throws Exception {
    }

    public void bgH() {
    }

    public void bgS() {
    }

    private boolean bjD() {
    }

    private void bjJ() {
    }

    private void bjK() {
    }

    private void bjL() {
        this.ftd = (CommonUtil.isDualLight245Camera(this.fcY)) && "01.01.0500".compareTo(this.eFQ) <= 0 || (CommonUtil.isWM247Camera(this.fcY)) ? new DisplayModeSelectionPopupWindow2(this.getContext(), this.eWD) : new DisplayModeSelectionPopupWindow(this.getContext(), this.eWD);
        this.ftd.setBackgroundDrawable(new ColorDrawable(0));
    }

    private void bjM() {
    }

    private void bjN() {
    }

    private boolean bjO() {
    }

    private void bjP() {
        this.mActiveBtn.setImageResource(0x7F080484);  // drawable:ic_mode_inactive
        this.mCurrentDisplayModeTv.setTextColor(this.fsr);
    }

    private void init() {
    }

    private void initView() {
    }

    public static void lambda$KqWSikqwwF1q9o6tX-d71V2ZbJ8(XT2DisplayModeWidget xT2DisplayModeWidget0) {
    }

    public static void lambda$vs3gwbR9YO3ucaTv2Nqo_9IqJsE(XT2DisplayModeWidget xT2DisplayModeWidget0, Integer integer0) {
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

    public void onEventProfessionalButton(Event professionalRC$Event0) {
    }

    public void onEventShowWM246Switch(SimpleEvent simpleEvent0) {
    }

    public void onEventXT2RCButton(RCButtonEvent rCButtonEvent0) {
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
    }

    private void rl(int v) {
    }

    private String rm(int v) {
        if(v == DisplayMode.VISUAL_ONLY.value()) {
            return "VISIBLE";
        }
        if(v == DisplayMode.PIP.value()) {
            return "PIP";
        }
        if(v == DisplayMode.MSX.value()) {
            return "MSX";
        }
        return v == DisplayMode.THERMAL_ONLY.value() ? "IR" : "VISIBLE";
    }

    public void setKeyIndex(int v) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
        this.eWD = liveVideoContract$Presenter0;
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2DisplayModeWidget.1 {
        static final int[] fdp;

        static {
        }
    }

}

