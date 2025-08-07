package com.amap.api.maps.model;

import android.graphics.Bitmap;
import com.autonavi.ae.gmap.gloverlay.AVectorCrossAttr;
import com.autonavi.amap.mapcore.interfaces.ICrossVectorOverlay;

public class CrossOverlay {
    public interface GenerateCrossImageListener {
        void onGenerateComplete(Bitmap arg1, int arg2);
    }

    ICrossVectorOverlay a;

    public CrossOverlay(CrossOverlayOptions crossOverlayOptions0, ICrossVectorOverlay iCrossVectorOverlay0) {
    }

    public void remove() {
    }

    public void setAttribute(AVectorCrossAttr aVectorCrossAttr0) {
        try {
            this.a.setAttribute(aVectorCrossAttr0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public int setData(byte[] arr_b) {
    }

    public void setGenerateCrossImageListener(GenerateCrossImageListener crossOverlay$GenerateCrossImageListener0) {
    }

    public void setImageMode(boolean z) {
    }

    public void setVisible(boolean z) {
    }
}

