package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.Align;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import java.util.Locale;

public class ScrollableAttributeDashBoard extends View {
    protected static final Rect cnk;
    private final boolean foA;
    private final int foB;
    private final int foC;
    private final int foD;
    private final int foE;
    protected final int foF;
    protected final int foG;
    protected final int foH;
    protected final int foI;
    private final int foJ;
    protected final int foK;
    private final int foL;
    private final int foM;
    private Drawable foN;
    private Drawable foO;
    private float foP;
    private float foQ;
    private static final int foR;
    private static final int foS;
    private final Object foc;
    private static final Path foe;
    private static final Float fof;
    private static final int fog;
    private static final int foh;
    private static final int foi;
    private static final int foj;
    private static final int fok;
    private final String fol;
    private String fom;
    protected final float fon;
    private final int foo;
    private final int fop;
    private final int foq;
    private final int for;
    private final float fot;
    private final float fou;
    private final int fow;
    private float fox;
    protected int foy;
    protected int foz;
    private final Handler.Callback mCallback;
    private Handler mHandler;
    protected Paint mPaint;

    static {
    }

    public ScrollableAttributeDashBoard(Context context0) {
    }

    public ScrollableAttributeDashBoard(Context context0, AttributeSet attributeSet0) {
    }

    public ScrollableAttributeDashBoard(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected float Mmmmm(float f) {
    }

    private void Wwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwww(Canvas canvas0) {
        int v = this.getWidth();
        int v1 = this.getHeight();
        float f = ((float)(this.foG - this.foK)) / 2.0f;
        float f1 = ((float)this.foC) / ((float)this.foy);
        float f2 = this.fox / this.fon;
        canvas0.save();
        canvas0.translate(0.0f, (f2 - ((float)(((int)f2)))) * f1 + ((float)v1) / 2.0f);
        this.mPaint.setColor(this.getResources().getColor(0x7F0602B2));  // color:pfd_main_color
        this.mPaint.setStrokeWidth(((float)this.getResources().getDimensionPixelSize(0x7F0709F2)) / 2.0f);  // dimen:s_1_dp
        if(this.fow == 0) {
            canvas0.translate(((float)this.foF), 0.0f);
            for(int v2 = -this.foy / 2; v2 <= this.foy / 2; ++v2) {
                int v3 = ((int)f2) - v2;
                float f3 = ((float)v2) * f1;
                float f4 = ((float)v3) * this.fon;
                if(f4 <= this.fot && f4 >= this.fou) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, f, f3, f4);
                    if(v3 % 5 == 0) {
                        canvas0.drawLine(f, f3, f + ((float)this.foJ), f3, this.mPaint);
                        this.mPaint.setTextAlign(Paint.Align.LEFT);
                        this.mPaint.setTextSize(((float)this.foo));
                        String s = String.format(Locale.ENGLISH, "%02.0f", this.Mmmmm(f4));
                        this.mPaint.getTextBounds(s, 0, s.length(), ScrollableAttributeDashBoard.cnk);
                        Paint.FontMetricsInt paint$FontMetricsInt0 = this.mPaint.getFontMetricsInt();
                        canvas0.drawText(s, f * 2.0f + ((float)this.foJ), (f1 - ((float)paint$FontMetricsInt0.bottom) + ((float)paint$FontMetricsInt0.top)) / 2.0f - ((float)paint$FontMetricsInt0.top) + f3 - f1 / 2.0f, this.mPaint);
                    }
                    else {
                        canvas0.drawLine(f, f3, f + ((float)this.foK), f3, this.mPaint);
                    }
                }
            }
        }
        else {
            canvas0.translate(((float)(v - this.foF)), 0.0f);
            for(int v4 = -this.foy / 2; v4 <= this.foy / 2; ++v4) {
                int v5 = ((int)f2) - v4;
                float f5 = ((float)v4) * f1;
                float f6 = ((float)v5) * this.fon;
                if(f6 <= this.fot && f6 >= this.fou) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, ((int)f), f5, f6);
                    if(v5 % 5 == 0) {
                        canvas0.drawLine(-f, f5, -(((float)this.foJ) + f), f5, this.mPaint);
                        this.mPaint.setTextAlign(Paint.Align.LEFT);
                        this.mPaint.setTextSize(((float)this.foo));
                        String s1 = String.format(Locale.ENGLISH, "%02.0f", this.Mmmmm(f6));
                        this.mPaint.getTextBounds(s1, 0, s1.length(), ScrollableAttributeDashBoard.cnk);
                        Paint.FontMetricsInt paint$FontMetricsInt1 = this.mPaint.getFontMetricsInt();
                        float f7 = (f1 - ((float)paint$FontMetricsInt1.bottom) + ((float)paint$FontMetricsInt1.top)) / 2.0f - ((float)paint$FontMetricsInt1.top);
                        float f8 = (float)ScrollableAttributeDashBoard.cnk.width();
                        canvas0.drawText(s1, -(f * 2.0f + ((float)this.foJ) + f8), f7 + f5 - f1 / 2.0f, this.mPaint);
                    }
                    else {
                        canvas0.drawLine(-f, f5, -(((float)this.foK) + f), f5, this.mPaint);
                    }
                }
            }
        }
        canvas0.restore();
    }

    private void Wwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1) {
        int v2 = this.foO.getIntrinsicWidth() + v;
        int v3 = this.foO.getIntrinsicHeight() + v1;
        this.foO.setBounds(v, v1, v2, v3);
        this.foO.draw(canvas0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1, float f2) {
    }

    protected void ame() {
    }

    protected boolean bjm() {
    }

    protected String getAttributeUnit() {
    }

    protected float getCurrentValue() {
    }

    protected String getCurrentValueDisplayFormat() {
    }

    protected int getFrameworkHeight() {
    }

    protected int getMinHeight() {
    }

    protected int getMinWidth() {
    }

    public static boolean lambda$xiBWpHpFwxwqiCHJNWLP3tr4GXM(ScrollableAttributeDashBoard scrollableAttributeDashBoard0, Message message0) {
        return scrollableAttributeDashBoard0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(message0);
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    public void setAltitude(int v) {
        this.foQ = (float)v;
    }

    public void setCurrentValue(float f) {
    }

    public void setSpeed(int v) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard.1 {
        final ScrollableAttributeDashBoard foT;

        com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard.1(ScrollableAttributeDashBoard scrollableAttributeDashBoard0) {
        }

        @Subscribe(tags = {@Tag("tag_on_unit_changed")}, thread = EventThread.MAIN_THREAD)
        public void onEventUnitChanged(Integer integer0) {
            this.foT.ame();
        }
    }

}

