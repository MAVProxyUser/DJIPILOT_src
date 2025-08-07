package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.widget.ImageView;
import com.dji.industry.pandora.thread.StaticHandler.StaticHoler;
import com.dji.industry.pandora.uikit.layout.DraggableLayout;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.camera.ZoomRelativeFov;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;

public class CenterTargetViewIr extends DraggableLayout implements StaticHoler, KeyView {
    private KeyPresenter drg;
    private int dwT;
    private DJIKey eXA;
    private float eXB;
    private float eXC;
    private PointF eXD;
    private ZoomRelativeFov eXE;
    protected ImageView mImgBg;

    public CenterTargetViewIr(Context context0) {
        this(context0, null);
    }

    public CenterTargetViewIr(Context context0, AttributeSet attributeSet0) {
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
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.eXA = CameraKey.create("ZoomBoxRelative", this.dwT);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eXA);
        this.drg.onStart();
    }

    private void bcL() {
    }

    @Override  // com.dji.industry.pandora.thread.StaticHandler$StaticHoler
    public boolean isFinished() {
    }

    public static void lambda$eHoUrbNOlNafOHF6kadYo9m-LJg(CenterTargetViewIr centerTargetViewIr0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.asD();
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DraggableLayout
    public void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        this.post(new -..Lambda.CenterTargetViewIr.eHoUrbNOlNafOHF6kadYo9m-LJg(this));
    }

    public void r(int v, int v1) {
    }

    public void setImgBg(Drawable drawable0) {
    }

    public void setKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

