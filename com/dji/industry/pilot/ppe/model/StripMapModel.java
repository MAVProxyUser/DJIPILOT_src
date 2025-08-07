package com.dji.industry.pilot.ppe.model;

import java.util.List;

public class StripMapModel {
    public static class Area {
        private float areaSize;
        private DjiLatLng centerPoint;
        private List pathPoints;
        private List polygonPoints;
        private int startPointIndex;
        private List startPoints;
        private float totalLength;
        private float totalWorkLength;

        static List access$000(Area stripMapModel$Area0) {
        }

        static List access$100(Area stripMapModel$Area0) {
        }

        static DjiLatLng access$200(Area stripMapModel$Area0) {
        }

        static float access$300(Area stripMapModel$Area0) {
        }

        static float access$400(Area stripMapModel$Area0) {
        }

        static float access$500(Area stripMapModel$Area0) {
        }

        static List access$600(Area stripMapModel$Area0) {
        }

        public float getAreaSize() {
        }

        public DjiLatLng getCenterPoint() {
        }

        public List getPathPoints() {
        }

        public List getPolygonPoints() {
        }

        public int getStartPointIndex() {
        }

        public List getStartPoints() {
        }

        public float getTotalLength() {
        }

        public float getTotalWorkLength() {
        }

        public void setAreaSize(float f) {
        }

        public void setCenterPoint(DjiLatLng djiLatLng0) {
        }

        public void setPathPoints(List list0) {
        }

        public void setPolygonPoints(List list0) {
        }

        public void setStartPointIndex(int v) {
        }

        public void setStartPoints(List list0) {
        }

        public void setTotalLength(float f) {
            this.totalLength = f;
        }

        public void setTotalWorkLength(float f) {
        }
    }

    public static final int DRAW_MODE_AREA;
    public static final int DRAW_MODE_IDLE;
    public static final int DRAW_MODE_LINE;
    public static final int DRAW_MODE_PREVIEW;
    private int drawMode;
    private int focusAreaIndex;
    private List linePoints;
    private List mapAreas;
    private float shotDistance;

    public void addLinePoint(DjiLatLng djiLatLng0) {
        this.linePoints.add(djiLatLng0);
    }

    public void addLinePoint(List list0) {
    }

    public static StripMapModel from(StripMapBean stripMapBean0) {
    }

    public int getDrawMode() {
    }

    public Area getFocusArea() {
    }

    public int getFocusAreaIndex() {
        return this.focusAreaIndex;
    }

    public List getLinePoints() {
    }

    public List getMapAreas() {
    }

    public float getShotDistance() {
        return this.shotDistance;
    }

    @Override
    public int hashCode() {
    }

    public void removeLinePoint(int v) {
    }

    public void setDrawMode(int v) {
    }

    public void setFocusAreaIndex(int v) {
    }

    public void setMapAreas(List list0) {
        this.mapAreas = list0;
    }

    public void setShotDistance(float f) {
    }

    public StripMapBean toBean() {
    }

    public void updateLinePoint(int v, DjiLatLng djiLatLng0) {
    }
}

