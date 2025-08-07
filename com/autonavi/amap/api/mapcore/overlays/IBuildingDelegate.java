package com.autonavi.amap.api.mapcore.overlays;

import com.amap.api.maps.model.BuildingOverlayOptions;
import java.util.List;

public interface IBuildingDelegate {
    void destroy();

    List getCustomOptions();

    BuildingOverlayOptions getDefaultOptions();

    String getId();

    float getZIndex();

    boolean isVisible();

    void setCustomOptions(List arg1);

    void setDefaultOptions(BuildingOverlayOptions arg1);

    void setVisible(boolean arg1);

    void setZIndex(float arg1);
}

