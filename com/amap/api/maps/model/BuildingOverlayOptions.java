package com.amap.api.maps.model;

import java.util.ArrayList;
import java.util.List;

public class BuildingOverlayOptions extends BaseOptions {
    private int buildingHeight;
    private int buildingHeightScale;
    private List buildingLatlngs;
    private int[] buildingLatlngsPoints;
    private int buildingSideColor;
    private int buildingTopColor;
    private boolean isVisible;
    private float zindex;

    public BuildingOverlayOptions() {
        this.buildingHeight = -1;
        this.buildingHeightScale = 1;
        this.buildingTopColor = 0xFF888888;
        this.buildingSideColor = 0xFF888888;
        this.isVisible = true;
        this.buildingLatlngs = new ArrayList();
    }

    public int getBuildingHeight() {
    }

    public int getBuildingHeightScale() {
    }

    public List getBuildingLatlngs() {
    }

    public int getBuildingSideColor() {
    }

    public int getBuildingTopColor() {
    }

    public int[] getPoints() {
    }

    public float getZIndex() {
    }

    public boolean isVisible() {
    }

    public BuildingOverlayOptions setBuildingHeight(int v) {
        this.buildingHeight = v;
        return this;
    }

    public BuildingOverlayOptions setBuildingHeightScale(int v) {
    }

    public BuildingOverlayOptions setBuildingLatlngs(List list0) {
    }

    public BuildingOverlayOptions setBuildingSideColor(int v) {
        this.buildingSideColor = v;
        return this;
    }

    public BuildingOverlayOptions setBuildingTopColor(int v) {
        this.buildingTopColor = v;
        return this;
    }

    public void setVisible(boolean z) {
    }

    public void setZIndex(float f) {
    }
}

