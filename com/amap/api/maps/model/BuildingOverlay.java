package com.amap.api.maps.model;

import android.text.TextUtils;
import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.autonavi.amap.api.mapcore.overlays.IBuildingDelegate;
import java.lang.ref.WeakReference;
import java.util.List;

public class BuildingOverlay extends BaseOverlay {
    public class BuildingOverlayTotalOptions extends BaseOptions {
        final BuildingOverlay a;
        public List allOptionList;
        public boolean isVisible;
        private final String type;
        private float zIndex;

        protected BuildingOverlayTotalOptions(BuildingOverlay buildingOverlay0) {
        }

        static float a(BuildingOverlayTotalOptions buildingOverlay$BuildingOverlayTotalOptions0) {
        }

        static float a(BuildingOverlayTotalOptions buildingOverlay$BuildingOverlayTotalOptions0, float f) {
            buildingOverlay$BuildingOverlayTotalOptions0.zIndex = f;
            return f;
        }
    }

    private BuildingOverlayTotalOptions buildingOverlayTotalOptions;
    private WeakReference glOverlayLayerRef;
    private BuildingOverlayOptions mDefaultOptions;
    private IBuildingDelegate mDelegate;
    private List optionList;

    public BuildingOverlay(IGlOverlayLayer iGlOverlayLayer0) {
    }

    public BuildingOverlay(IBuildingDelegate iBuildingDelegate0) {
    }

    private void a() {
        try {
            IGlOverlayLayer iGlOverlayLayer0 = (IGlOverlayLayer)this.glOverlayLayerRef.get();
            if(!TextUtils.isEmpty(this.overlayName) && iGlOverlayLayer0 != null) {
                iGlOverlayLayer0.updateOption(this.overlayName, this.buildingOverlayTotalOptions);
            }
        }
        catch(Throwable unused_ex) {
        }
    }

    private void a(boolean z) {
    }

    public void destroy() {
    }

    public List getCustomOptions() {
    }

    public BuildingOverlayOptions getDefaultOptions() {
    }

    public String getId() {
    }

    public float getZIndex() {
        IBuildingDelegate iBuildingDelegate0 = this.mDelegate;
        if(iBuildingDelegate0 != null) {
            return iBuildingDelegate0.getZIndex();
        }
        return this.buildingOverlayTotalOptions == null ? 0.0f : BuildingOverlayTotalOptions.a(this.buildingOverlayTotalOptions);
    }

    public boolean isVisible() {
    }

    public void setCustomOptions(List list0) {
    }

    public void setDefaultOptions(BuildingOverlayOptions buildingOverlayOptions0) {
    }

    public void setVisible(boolean z) {
    }

    public void setZIndex(float f) {
    }
}

