package com.autonavi.base.ae.gmap.gloverlay;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build.VERSION;
import com.amap.api.mapcore.util.y.a;
import com.amap.api.mapcore.util.y;
import com.amap.api.maps.model.CrossOverlay.GenerateCrossImageListener;
import com.autonavi.ae.gmap.gloverlay.AVectorCrossAttr;
import com.autonavi.amap.mapcore.interfaces.IAMap;
import com.autonavi.amap.mapcore.interfaces.ICrossVectorOverlay;

public class CrossVectorOverlay extends BaseMapOverlay implements a, ICrossVectorOverlay {
    AVectorCrossAttr attr;
    private GenerateCrossImageListener imageListener;
    private boolean isImageMode;
    private y pluginTexture;

    public CrossVectorOverlay(int v, Context context0, IAMap iAMap0) {
    }

    static y access$000(CrossVectorOverlay crossVectorOverlay0) {
    }

    @Override  // com.autonavi.base.ae.gmap.gloverlay.BaseMapOverlay
    public void addItem(Object object0) {
    }

    public void addOverlayTexture(Bitmap bitmap0, int v, int v1) {
    }

    public int dipToPixel(Context context0, int v) {
    }

    private void drawVectorFailed(int v) {
    }

    @Override  // com.amap.api.mapcore.util.y$a
    public int getTextureID() {
        return ((GLCrossVector)this.mGLOverlay).getFBOTextureId();
    }

    @Override  // com.autonavi.base.ae.gmap.gloverlay.BaseMapOverlay
    protected void iniGLOverlay() {
    }

    private void initImageMode(int v, int v1) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICrossVectorOverlay
    public void remove() {
    }

    @Override  // com.autonavi.base.ae.gmap.gloverlay.BaseMapOverlay
    public void resumeMarker(Bitmap bitmap0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICrossVectorOverlay
    public void setAttribute(AVectorCrossAttr aVectorCrossAttr0) {
        this.attr = aVectorCrossAttr0;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICrossVectorOverlay
    public int setData(byte[] arr_b) {
        int v2;
        if(Build.VERSION.SDK_INT < 21) {
            return -1;
        }
        if(this.attr == null) {
            this.attr = new AVectorCrossAttr();
            AVectorCrossAttr aVectorCrossAttr0 = this.attr;
            aVectorCrossAttr0.stAreaRect = new Rect(0, 0, this.mMapView.getMapWidth(), this.mMapView.getMapHeight() * 4 / 11);
            AVectorCrossAttr aVectorCrossAttr1 = this.attr;
            aVectorCrossAttr1.stAreaColor = Color.argb(0xD9, 0x5F, 0x5F, 0x5F);
            AVectorCrossAttr aVectorCrossAttr2 = this.attr;
            aVectorCrossAttr2.fArrowBorderWidth = this.dipToPixel(this.mContext, 22);
            AVectorCrossAttr aVectorCrossAttr3 = this.attr;
            aVectorCrossAttr3.stArrowBorderColor = Color.argb(0, 0, 50, 20);
            AVectorCrossAttr aVectorCrossAttr4 = this.attr;
            aVectorCrossAttr4.fArrowLineWidth = this.dipToPixel(this.mContext, 18);
            AVectorCrossAttr aVectorCrossAttr5 = this.attr;
            aVectorCrossAttr5.stArrowLineColor = Color.argb(0xFF, 0xFF, 0xFD, 65);
            this.attr.dayMode = false;
        }
        if(arr_b != null && this.attr != null) {
            int v = this.mMapView.getMapWidth();
            int v1 = this.mMapView.getMapHeight();
            if((this.isImageMode) && this.imageListener != null) {
                this.initImageMode(v, v1);
            }
            v2 = ((GLCrossVector)this.mGLOverlay).addVectorItem(this.attr, arr_b, arr_b.length);
            ((GLCrossVector)this.mGLOverlay).setVisible(true);
            if((this.isImageMode) && this.imageListener != null) {
                this.mMapView.queueEvent(new Runnable(v, v1) {
                    final int val$mapHeight;
                    final int val$mapWidth;

                    @Override
                    public void run() {
                    }
                });
            }
        }
        else {
            v2 = -1;
        }
        if(v2 == -1) {
            this.drawVectorFailed(-1);
        }
        return v2;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICrossVectorOverlay
    public void setGenerateCrossImageListener(GenerateCrossImageListener crossOverlay$GenerateCrossImageListener0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICrossVectorOverlay
    public void setImageMode(boolean z) {
        this.isImageMode = z;
    }
}

