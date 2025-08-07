package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.event.SimpleEvent;

public class CameraWM246UserGuideView extends ConstraintLayout {
    interface OnUserGuideListener {
        void bcD();

        void onDismiss();

        void onFinish();

        boolean qG(int arg1);
    }

    private int dwT;
    private boolean eXr;
    private boolean eXs;
    private boolean eXt;
    private OnUserGuideListener eXw;
    private ConstraintLayout eXx;
    private Long eXy;
    private int euL;
    ConstraintLayout m245GuideStep1;
    ConstraintLayout m246GuideStep0;
    ConstraintLayout m246GuideStep1;
    Button mGuideConfirmButton;
    TextView mTvZoomAdjustment;
    TextView mTvZoomBarClick;
    View mViewSectorBottomWM246;
    View mViewSectorCenterWM246;
    View mViewSectorLeftWM246;
    View mViewSectorRightWM246;
    View mViewSectorTopWM246;

    public CameraWM246UserGuideView(Context context0) {
        this(context0, null);
    }

    public CameraWM246UserGuideView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public CameraWM246UserGuideView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutParams constraintLayout$LayoutParams0) {
    }

    private void aS(View view0) {
        this.bcF();
    }

    private void aT(View view0) {
    }

    private void aU(View view0) {
    }

    private void bcF() {
    }

    private void bcG() {
    }

    private void bcJ() {
        if(this.euL != 3) {
            return;
        }
        this.mTvZoomAdjustment.setVisibility(8);
        ToastBox.iT(0x7F110291);  // string:camera_wm246_user_guide_finish "Tutorial Complete"
        this.eXw.onFinish();
        this.euL = 4;
        this.eXy = (long)0L;
    }

    private void bcK() {
    }

    private void initialize(Context context0) {
    }

    public static void lambda$1-ZKa2FJfTZtpbvM86KOhx-B4gc(CameraWM246UserGuideView cameraWM246UserGuideView0, View view0) {
    }

    public static void lambda$6diAIaynUAVmuABnon5M2Gbfu3A(CameraWM246UserGuideView cameraWM246UserGuideView0, LayoutParams constraintLayout$LayoutParams0) {
    }

    public static void lambda$UYhgrcKRSpN4UqM84exyppv-jko(CameraWM246UserGuideView cameraWM246UserGuideView0, View view0) {
    }

    public static void lambda$W9MKpGQRRRqxc5UDf2SaRHc5oLs(CameraWM246UserGuideView cameraWM246UserGuideView0, View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onSetZoomMultiEvent(SimpleEvent simpleEvent0) {
    }

    public void setIsSliderCanShow(boolean z) {
    }

    public void setIsSupportZoom(boolean z) {
    }

    public void setIsThroneWM245(boolean z) {
    }

    public void setKeyIndex(int v) {
    }

    public void setOnUserGuideListener(OnUserGuideListener cameraWM246UserGuideView$OnUserGuideListener0) {
    }
}

