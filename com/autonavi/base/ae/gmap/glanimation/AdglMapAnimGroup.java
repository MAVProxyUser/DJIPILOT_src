package com.autonavi.base.ae.gmap.glanimation;

import android.os.SystemClock;
import com.autonavi.base.ae.gmap.GLMapState;

public class AdglMapAnimGroup extends AbstractAdglAnimation {
    public static final int CAMERA_MAX_DEGREE;
    public static final int CAMERA_MIN_DEGREE;
    public static final int MAXMAPLEVEL;
    public static final int MINMAPLEVEL;
    int endZoomDuration;
    boolean hasCheckParams;
    boolean hasMidZoom;
    int midZoomDuration;
    AbstractAdglAnimationParam2V moveParam;
    public boolean needMove;
    boolean needRotateCamera;
    boolean needRotateMap;
    boolean needZoom;
    AbstractAdglAnimationParam1V rotateCameraParam;
    AbstractAdglAnimationParam1V rotateMapParam;
    int startZoomDuration;
    AbstractAdglAnimationParam1V zoomEndParam;
    AbstractAdglAnimationParam1V zoomStartParam;

    public AdglMapAnimGroup(int v) {
    }

    public static boolean checkLevel(float f) {
        return ((f >= 3.0f)) && ((f <= 20.0f));
    }

    public void commitAnimation(Object object0) {
    }

    @Override  // com.autonavi.base.ae.gmap.glanimation.AbstractAdglAnimation
    public void doAnimation(Object object0) {
        float f1;
        if(((GLMapState)object0) == null) {
            return;
        }
        if(!this.hasCheckParams) {
            this.commitAnimation(object0);
        }
        if(this.isOver) {
            return;
        }
        this.offsetTime = SystemClock.uptimeMillis() - this.startTime;
        if(((float)this.duration) == 0.0f) {
            this.isOver = true;
            return;
        }
        float f = ((float)this.offsetTime) / ((float)this.duration);
        if((f > 1.0f)) {
            this.isOver = true;
            f = 1.0f;
        }
        else if((f < 0.0f)) {
            this.isOver = true;
            return;
        }
        if(this.needZoom) {
            ((GLMapState)object0).getMapZoomer();
            if(this.hasMidZoom) {
                if(this.offsetTime <= ((long)this.startZoomDuration)) {
                    this.zoomStartParam.setNormalizedTime(((float)this.offsetTime) / ((float)this.startZoomDuration));
                    f1 = this.zoomStartParam.getCurValue();
                }
                else if(this.offsetTime <= ((long)(this.startZoomDuration + this.midZoomDuration))) {
                    f1 = this.zoomStartParam.getToValue();
                }
                else {
                    this.zoomEndParam.setNormalizedTime(((float)(this.offsetTime - ((long)this.startZoomDuration) - ((long)this.midZoomDuration))) / ((float)this.endZoomDuration));
                    f1 = this.zoomEndParam.getCurValue();
                }
                if(this.isOver) {
                    f1 = this.zoomEndParam.getToValue();
                }
            }
            else {
                this.zoomStartParam.setNormalizedTime(f);
                f1 = this.zoomStartParam.getCurValue();
            }
            ((GLMapState)object0).setMapZoomer(f1);
        }
        AbstractAdglAnimationParam2V abstractAdglAnimationParam2V0 = this.moveParam;
        if(abstractAdglAnimationParam2V0 != null && (this.needMove)) {
            abstractAdglAnimationParam2V0.setNormalizedTime(f);
            int v = (int)this.moveParam.getFromXValue();
            int v1 = (int)this.moveParam.getFromYValue();
            int v2 = (int)this.moveParam.getToXValue();
            int v3 = (int)this.moveParam.getToYValue();
            float f2 = this.moveParam.getCurMult();
            ((GLMapState)object0).setMapGeoCenter(((double)(v + ((int)(((float)(v2 - v)) * f2)))), ((double)(v1 + ((int)(((float)(v3 - v1)) * f2)))));
        }
        AbstractAdglAnimationParam1V abstractAdglAnimationParam1V0 = this.rotateMapParam;
        if(abstractAdglAnimationParam1V0 != null && (this.needRotateMap)) {
            abstractAdglAnimationParam1V0.setNormalizedTime(f);
            ((GLMapState)object0).setMapAngle(((float)(((int)this.rotateMapParam.getCurValue()))));
        }
        AbstractAdglAnimationParam1V abstractAdglAnimationParam1V1 = this.rotateCameraParam;
        if(abstractAdglAnimationParam1V1 != null && (this.needRotateCamera)) {
            abstractAdglAnimationParam1V1.setNormalizedTime(f);
            ((GLMapState)object0).setCameraDegree(((float)(((int)this.rotateCameraParam.getCurValue()))));
        }
    }

    private void initZoomEndParam(float f, float f1, int v) {
    }

    private void initZoomStartParam(float f, int v) {
    }

    @Override  // com.autonavi.base.ae.gmap.glanimation.AbstractAdglAnimation
    public boolean isValid() {
    }

    public void reset() {
        this.isOver = false;
        this.hasCheckParams = false;
        this.needZoom = false;
        this.needMove = false;
        this.moveParam = null;
        this.needRotateMap = false;
        this.rotateMapParam = null;
        this.hasMidZoom = false;
        this.duration = 0;
        AbstractAdglAnimationParam1V abstractAdglAnimationParam1V0 = this.rotateMapParam;
        if(abstractAdglAnimationParam1V0 != null) {
            abstractAdglAnimationParam1V0.reset();
        }
        AbstractAdglAnimationParam2V abstractAdglAnimationParam2V0 = this.moveParam;
        if(abstractAdglAnimationParam2V0 != null) {
            abstractAdglAnimationParam2V0.reset();
        }
        AbstractAdglAnimationParam1V abstractAdglAnimationParam1V1 = this.zoomStartParam;
        if(abstractAdglAnimationParam1V1 != null) {
            abstractAdglAnimationParam1V1.reset();
        }
        AbstractAdglAnimationParam1V abstractAdglAnimationParam1V2 = this.zoomEndParam;
        if(abstractAdglAnimationParam1V2 != null) {
            abstractAdglAnimationParam1V2.reset();
        }
        AbstractAdglAnimationParam1V abstractAdglAnimationParam1V3 = this.rotateCameraParam;
        if(abstractAdglAnimationParam1V3 != null) {
            abstractAdglAnimationParam1V3.reset();
        }
    }

    public void setDuration(int v) {
        this.duration = v;
    }

    public void setToCameraDegree(float f, int v) {
    }

    public void setToMapAngle(float f, int v) {
    }

    public void setToMapCenterGeo(int v, int v1, int v2) {
    }

    public void setToMapLevel(float f, float f1, int v) {
        this.needZoom = true;
        this.midZoomDuration = 0;
        this.hasMidZoom = false;
        if(v > 0 && v < this.duration) {
            this.midZoomDuration = v;
        }
        if((AdglMapAnimGroup.checkLevel(f)) && (AdglMapAnimGroup.checkLevel(f1))) {
            this.hasMidZoom = true;
            this.initZoomStartParam(f1, 0);
            this.initZoomEndParam(f1, f, 0);
            return;
        }
        if(AdglMapAnimGroup.checkLevel(f)) {
            this.hasMidZoom = false;
            this.initZoomStartParam(f, 0);
            return;
        }
        if(AdglMapAnimGroup.checkLevel(f1)) {
            this.hasMidZoom = false;
            this.initZoomStartParam(f1, 0);
            return;
        }
        this.needZoom = false;
    }

    public void setToMapLevel(float f, int v) {
    }

    public boolean typeEqueal(AdglMapAnimGroup adglMapAnimGroup0) {
    }
}

