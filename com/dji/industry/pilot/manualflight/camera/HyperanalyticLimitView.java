package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;

public class HyperanalyticLimitView extends View implements KeyView {
    private KeyPresenter dtQ;
    private int dwT;
    private DJIKey eXJ;
    private PorterDuffXfermode eXO;
    private FlatCameraMode eXP;
    private float eXQ;
    private float eXR;
    private float eXS;
    private float eXT;
    private Paint ekI;
    private Paint mPaint;

    public HyperanalyticLimitView(Context context0) {
    }

    public HyperanalyticLimitView(Context context0, AttributeSet attributeSet0) {
    }

    public HyperanalyticLimitView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public HyperanalyticLimitView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public void aEz() {
    }

    private void asD() {
    }

    private void init() {
        this.ekI = new Paint();
        this.ekI.setColor(this.getResources().getColor(0x7F06017B));  // color:hyperanalytic_limit_bg
        this.mPaint = new Paint();
        this.eXO = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
        try {
            RxBus.aWN().unregister(this);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        KeyPresenter keyPresenter0 = this.dtQ;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Subscribe(tags = {@Tag("tag_set_hyperanalytic_limit")}, thread = EventThread.MAIN_THREAD)
    public void onEventHyperanalyticRectF(SimpleEvent simpleEvent0) {
        if(!CommonUtil.isGD610SlaveCamera(this.dwT)) {
            this.setVisibility(8);
            return;
        }
        this.setVisibility(0);
        RectF rectF0 = (RectF)simpleEvent0.getValue();
        this.eXQ = rectF0.left;
        this.eXR = rectF0.top;
        this.eXS = rectF0.right;
        this.eXT = rectF0.bottom;
        this.postInvalidate();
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

