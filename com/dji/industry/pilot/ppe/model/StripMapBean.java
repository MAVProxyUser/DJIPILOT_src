package com.dji.industry.pilot.ppe.model;

import java.util.List;

public class StripMapBean {
    public static class AreaBean {
        private float areaSize;
        private DjiLatLng centerPoint;
        private List pathPoints;
        private List polygonPoints;
        private int startPointIndex;
        private List startPoints;
        private float totalLength;
        private float totalWorkLength;

        @Override
        public boolean equals(Object object0) {
        }

        public float getAreaSize() {
            return this.areaSize;
        }

        public DjiLatLng getCenterPoint() {
            return this.centerPoint;
        }

        public List getPathPoints() {
            return this.pathPoints;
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

        @Override
        public int hashCode() {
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

    private int cutLength;
    private int leftExtend;
    private List linePoints;
    private List mapAreas;
    private int rightExtend;
    private int selectArea;
    private float shotLength;

    @Override
    public boolean equals(Object object0) {
    }

    public int getCutLength() {
        return this.cutLength;
    }

    public int getLeftExtend() {
    }

    public List getLinePoints() {
    }

    public List getMapAreas() {
        return this.mapAreas;
    }

    public int getRightExtend() {
    }

    public int getSelectArea() {
    }

    public AreaBean getSelectAreaBean() {
    }

    public AreaBean getSelectOrDefaultArea() {
        return this.selectArea < 0 || this.selectArea >= this.mapAreas.size() ? ((AreaBean)this.mapAreas.get(0)) : ((AreaBean)this.mapAreas.get(this.selectArea));
    }

    public float getShotLength() {
    }

    @Override
    public int hashCode() {
    }

    public void setCutLength(int v) {
    }

    public void setLeftExtend(int v) {
    }

    public void setLinePoints(List list0) {
    }

    public void setMapAreas(List list0) {
    }

    public void setRightExtend(int v) {
    }

    public void setSelectArea(int v) {
    }

    public void setShotLength(float f) {
    }
}

