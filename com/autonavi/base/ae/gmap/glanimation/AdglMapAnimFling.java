package com.autonavi.base.ae.gmap.glanimation;

import android.os.SystemClock;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.base.ae.gmap.GLMapState;

public class AdglMapAnimFling extends AbstractAdglAnimation {
    private IPoint fromCenter;
    private boolean hasCheckParams;
    private int lastMoveX;
    private int lastMoveY;
    private AbstractAdglAnimationParam2V moveParam;
    private boolean needMove;
    private int screenCenterX;
    private int screenCenterY;
    private float velocityX;
    private float velocityY;

    public AdglMapAnimFling(int v, int v1, int v2) {
    }

    public void commitAnimation(Object object0) {
        if(((GLMapState)object0) == null) {
            return;
        }
        this.hasCheckParams = false;
        this.isOver = true;
        int v = (int)(this.velocityX * ((float)this.duration) / 2000.0f);
        int v1 = (int)(this.velocityY * ((float)this.duration) / 2000.0f);
        if(Math.abs(v) != 0 && Math.abs(v1) != 0) {
            if(this.fromCenter == null) {
                this.fromCenter = IPoint.obtain();
            }
            ((GLMapState)object0).getMapGeoCenter(this.fromCenter);
            this.isOver = false;
            this.moveParam.setFromValue(((double)this.screenCenterX), ((double)this.screenCenterY));
            this.moveParam.setToValue(((double)(this.screenCenterX - v)), ((double)(this.screenCenterY - v1)));
            this.needMove = this.moveParam.needToCaculate();
        }
        this.hasCheckParams = true;
        this.startTime = SystemClock.uptimeMillis();
    }

    public void commitAnimationold(Object object0) {
    }

    @Override  // com.autonavi.base.ae.gmap.glanimation.AbstractAdglAnimation
    public void doAnimation(Object object0) {
    }

    public void reset() {
    }

    public void setPositionAndVelocity(float f, float f1) {
        this.moveParam = null;
        this.velocityX = f;
        this.velocityY = f1;
        this.moveParam = new AbstractAdglAnimationParam2V();
        this.moveParam.setInterpolatorType(2, 1.2f);
        this.needMove = false;
        this.hasCheckParams = false;
    }
}

