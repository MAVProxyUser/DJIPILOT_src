package com.dji.industry.pilot.flightrecord;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

public class StickCirclePgbView extends View {
    private int dje;
    private Drawable eCA;
    private Drawable eCB;
    private Drawable eCC;
    private Drawable eCD;
    private Drawable eCE;
    private Drawable eCF;
    private int eCG;
    private int eCH;
    private int eCI;
    private int eCJ;
    private int eCK;
    private int eCL;
    private int eCM;
    private int eCN;
    private final RectF eCO;
    private int mBgColor;
    private boolean mIsJoystick;
    private final Paint mPaint;

    public StickCirclePgbView(Context context0, AttributeSet attributeSet0) {
    }

    public void o(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.setWillNotDraw(false);
        if(this.isInEditMode()) {
            return;
        }
        Resources resources0 = this.getResources();
        this.mBgColor = resources0.getColor(0x7F060051);  // color:black_half
        this.eCI = resources0.getColor(0x7F060389);  // color:white
        this.eCJ = resources0.getColor(0x7F060394);  // color:white_half
        this.eCA = resources0.getDrawable(0x7F08079B);  // drawable:rc_cele_pgb_bg
        this.eCB = resources0.getDrawable(0x7F08079B);  // drawable:rc_cele_pgb_bg
        this.eCC = resources0.getDrawable(0x7F08079D);  // drawable:rccele_left_pgb
        this.eCD = resources0.getDrawable(0x7F08079E);  // drawable:rccele_right_pgb
        this.eCE = resources0.getDrawable(0x7F08079F);  // drawable:rccele_top_pgb
        this.eCF = resources0.getDrawable(0x7F08079C);  // drawable:rccele_bottom_pgb
        this.dje = resources0.getDimensionPixelSize(0x7F070458);  // dimen:fpv_rccele_circle
        this.eCL = resources0.getDimensionPixelSize(0x7F07045B);  // dimen:fpv_rccele_interval
        this.eCM = resources0.getDimensionPixelSize(0x7F07045A);  // dimen:fpv_rccele_height
        this.eCK = this.eCM;
        this.eCN = this.eCM / 2;
        this.mPaint.setAntiAlias(true);
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    private void p(int v, int v1) {
    }

    public void setIsJoystick(boolean z) {
        this.mIsJoystick = z;
    }
}

