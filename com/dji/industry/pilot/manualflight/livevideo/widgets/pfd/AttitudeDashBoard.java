package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.Align;
import android.util.AttributeSet;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.flightassistant.PerceptionInformation;
import dji.keysdk.DJIKey;

public class AttitudeDashBoard extends ScrollableAttributeDashBoard implements KeyView {
    private static final String TAG;
    private final DJIKey dEv;
    private final KeyPresenter drg;
    private final DJIKey dsl;
    private final DJIKey dsm;
    private final DJIKey dsr;
    private final DJIKey dst;
    private final DJIKey dsv;
    private final DJIKey dsw;
    private float dyv;
    private final DJIKey eSG;
    private float eZY;
    private final int fnA;
    private final int fnB;
    private final int fnC;
    private final int fnD;
    private final int fnE;
    private final int fnF;
    private final int fnG;
    private final int fnH;
    private final DJIKey fnI;
    private final DJIKey fnJ;
    private final DJIKey fnK;
    private final DJIKey fnL;
    private final DJIKey fnM;
    private final DJIKey fnN;
    private float fnO;
    private float fnP;
    private float fnQ;
    private float fnR;
    private float fnS;
    private float fnT;
    private int fnU;
    private boolean fnV;
    private boolean fnW;
    private boolean fnX;
    private float fnY;
    private static final String fnj;
    private static final String fnk;
    private static final int fnl;
    private static final int fnm;
    private static final int fnn;
    private static final int fno;
    private static final int fnp;
    private static final int fnq;
    private final int fnr;
    private final int fns;
    private final int fnt;
    private final int fnu;
    private final int fnv;
    private final int fnw;
    private final int fnx;
    private final int fny;
    private final int fnz;
    private int mLimitHeight;

    public AttitudeDashBoard(Context context0) {
    }

    public AttitudeDashBoard(Context context0, AttributeSet attributeSet0) {
    }

    public AttitudeDashBoard(Context context0, AttributeSet attributeSet0, int v) {
    }

    private float Mmmm(float f) {
        if((f <= 0.0f)) {
            return 0.0f;
        }
        if((f <= 2.0f)) {
            return f / 2.0f;
        }
        return f <= 5.0f ? (f + 1.0f) / 3.0f : ((float)(Math.log(f) * 1.0769 + 0.3045));
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected float Mmmmm(float f) {
    }

    private void Wwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, float f) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected String getAttributeUnit() {
    }

    private int getAvoidanceHeight() {
        this.mPaint.setTextSize(((float)this.fns));
        this.mPaint.setTextAlign(Paint.Align.LEFT);
        this.mPaint.getTextBounds("0.1", 0, 3, AttitudeDashBoard.cnk);
        int v = AttitudeDashBoard.cnk.height() * 3 / 2;
        return this.fnr + this.fnu + v;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected String getCurrentValueDisplayFormat() {
        return "%05.1f";
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected int getMinHeight() {
    }

    private float getUpwardBarrierDistance() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.isInEditMode()) {
            return;
        }
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dsl);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dsm);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dsr);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dst);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dsv);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dsw);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dEv);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fnI);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eSG);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fnJ);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fnL);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fnK);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fnM);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fnN);
        this.drg.onStart();
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dsl)) {
            this.fnO = ((float)(((int)(((Integer)object0))))) * 1.0f / 1000.0f;
            return;
        }
        if(dJIKey0.equals(this.dsm)) {
            this.fnR = ((float)(((int)(((Integer)object0))))) * 1.0f / 1000.0f;
            return;
        }
        if(dJIKey0.equals(this.dsr)) {
            this.fnP = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.dst)) {
            this.fnS = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.dsv)) {
            this.fnQ = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.dsw)) {
            this.fnT = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.dEv)) {
            this.eZY = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.fnI)) {
            this.dyv = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.eSG)) {
            this.fnU = (int)(((Integer)object0));
            return;
        }
        if(dJIKey0.equals(this.fnJ)) {
            this.mLimitHeight = (int)(((Integer)object0));
            return;
        }
        if(dJIKey0.equals(this.fnL)) {
            this.fnW = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.fnK)) {
            this.fnV = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.fnM)) {
            this.fnX = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.fnN)) {
            this.fnY = ((float)((PerceptionInformation)object0).getUpwardObstacleDistance()) * 1.0f / 1000.0f;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.fnI)) {
            this.setCurrentValue(this.dyv);
            return;
        }
        this.ame();
    }
}

