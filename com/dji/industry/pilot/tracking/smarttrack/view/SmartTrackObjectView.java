package com.dji.industry.pilot.tracking.smarttrack.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.List;

public class SmartTrackObjectView extends View {
    public static class AutoTrackObject {
        public RectF gqN;
        public int index;

    }

    public interface SelectRecognizeListener {
        void onSelect(int arg1);
    }

    private final int aLb;
    private GestureDetector dDe;
    private Matrix gph;
    private final int gpp;
    private int gpq;
    private SelectRecognizeListener grm;
    private List grn;
    private TrackingObject gro;
    private RectF grp;
    private RectF grq;
    private Paint grr;
    private Drawable grs;
    private Drawable grt;
    private Drawable gru;
    private Drawable grv;
    private Drawable grw;
    private RectF grx;
    private RectF gry;

    public SmartTrackObjectView(Context context0) {
    }

    public SmartTrackObjectView(Context context0, AttributeSet attributeSet0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(Canvas canvas0) {
        TrackingObject trackingObject0 = this.gro;
        if(trackingObject0 != null) {
            this.grp.set(trackingObject0.gqN);
            this.gph.mapRect(this.grp);
            this.gpq += 10;
            if(this.gpq == 0xFA) {
                this.gpq = 0;
            }
            switch(this.gro.type) {
                case 1: {
                    this.gru.setAlpha(this.gpq % 0xFA);
                    this.gru.setBounds(((int)this.grp.left), ((int)this.grp.top), ((int)this.grp.right), ((int)this.grp.bottom));
                    this.gru.draw(canvas0);
                    return;
                }
                case 2: {
                    this.grw.setBounds(((int)this.grp.left), ((int)this.grp.top), ((int)this.grp.right), ((int)this.grp.bottom));
                    this.grw.draw(canvas0);
                    return;
                }
                case 3: {
                    break;
                }
                default: {
                    this.grt.setBounds(((int)this.grp.left), ((int)this.grp.top), ((int)this.grp.right), ((int)this.grp.bottom));
                    this.grt.draw(canvas0);
                    return;
                }
            }
            float f = this.grp.centerX() - ((float)this.grv.getIntrinsicWidth()) / 2.0f;
            float f1 = this.grp.centerY() - ((float)this.grv.getIntrinsicHeight()) / 2.0f;
            this.gru.setBounds(((int)f), ((int)f1), this.grv.getIntrinsicWidth() + ((int)f), this.grv.getIntrinsicHeight() + ((int)f1));
            this.gru.setAlpha(this.gpq % 0xFA);
            this.gru.draw(canvas0);
            return;
        }
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(Canvas canvas0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Canvas canvas0) {
    }

    static Matrix Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackObjectView smartTrackObjectView0) {
    }

    static RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackObjectView smartTrackObjectView0) {
    }

    static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackObjectView smartTrackObjectView0) {
    }

    static SelectRecognizeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackObjectView smartTrackObjectView0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackObjectView smartTrackObjectView0) {
    }

    public void cB(List list0) {
    }

    public RectF getTrackingViewRect() {
    }

    private void init() {

        class com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackObjectView.1 extends GestureDetector.SimpleOnGestureListener {
            final SmartTrackObjectView grz;

            com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackObjectView.1(SmartTrackObjectView smartTrackObjectView0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onDown(MotionEvent motionEvent0) {
            }
        }

    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(canvas0);
        this.Kkkkkkkkkkkkkkkkkkkkkkkkk(canvas0);
        this.Kkkkkkkkkkkkkkkkkkkkkkkk(canvas0);
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setHostViewRect(RectF rectF0) {
    }

    public void setListener(SelectRecognizeListener smartTrackObjectView$SelectRecognizeListener0) {
    }

    public void setManualTrackRect(RectF rectF0) {
    }

    public void setTrackingRect(TrackingObject trackingObject0) {
    }
}

