package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.MeasureSpec;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView;
import butterknife.ButterKnife;
import com.dji.industry.pandora.thread.StaticHandler.StaticHoler;
import com.dji.industry.pandora.uikit.layout.DraggableLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.camera.ZoomRelativeFov;
import dji.keysdk.DJIKey;

public class CenterTargetView extends DraggableLayout implements StaticHoler, KeyView {
    private KeyPresenter drg;
    private int dwT;
    private DJIKey eXA;
    private float eXB;
    private float eXC;
    private PointF eXD;
    private ZoomRelativeFov eXE;
    protected ImageView mImgBg;

    public CenterTargetView(Context context0) {
    }

    public CenterTargetView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.dwT = -1;
        this.eXB = -1.0f;
        this.eXC = -1.0f;
        LayoutInflater.from(context0).inflate(0x7F0D0089, this, true);  // layout:camera_center_target_view
        ButterKnife.bind(this);
    }

    private int aV(View view0) {
    }

    private int aW(View view0) {
        int v = view0.getHeight();
        if(view0.getHeight() == 0) {
            view0.measure(View.MeasureSpec.makeMeasureSpec(0x3FFFFFFF, 0x80000000), View.MeasureSpec.makeMeasureSpec(0x3FFFFFFF, 0x80000000));
            return view0.getMeasuredHeight();
        }
        return v;
    }

    private void asD() {
    }

    private void bcL() {
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)this.mImgBg.getLayoutParams();
        frameLayout$LayoutParams0.setMargins(((int)this.eXB) - this.mImgBg.getWidth() / 2, ((int)this.eXC) - this.mImgBg.getHeight() / 2, 0, 0);
        this.mImgBg.setLayoutParams(frameLayout$LayoutParams0);
    }

    @Override  // com.dji.industry.pandora.thread.StaticHandler$StaticHoler
    public boolean isFinished() {
    }

    public static void lambda$o5yvfamHZKl4uiOxdy1tZvRuPSg(CenterTargetView centerTargetView0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DraggableLayout
    public void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    public void r(int v, int v1) {
    }

    public void setImgBg(Drawable drawable0) {
        if(drawable0 == null) {
            return;
        }
        this.mImgBg.setBackground(drawable0);
    }

    public void setKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.eXA)) {
            this.eXE = (ZoomRelativeFov)object0;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

