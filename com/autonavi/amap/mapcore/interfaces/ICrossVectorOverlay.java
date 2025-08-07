package com.autonavi.amap.mapcore.interfaces;

import com.amap.api.maps.model.CrossOverlay.GenerateCrossImageListener;
import com.autonavi.ae.gmap.gloverlay.AVectorCrossAttr;

public interface ICrossVectorOverlay {
    void remove();

    void setAttribute(AVectorCrossAttr arg1);

    int setData(byte[] arg1);

    void setGenerateCrossImageListener(GenerateCrossImageListener arg1);

    void setImageMode(boolean arg1);

    void setVisible(boolean arg1);
}

