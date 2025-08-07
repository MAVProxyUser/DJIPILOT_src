package com.dji.industry.pilot.ppe.model;

import java.util.List;

public class StripPPEArea {
    private int code;
    private List pathPoints;
    private List pathTotalLength;
    private List pathTotalWorkLength;
    private float shotDistance;
    private List startPointIndexes;
    private List startPoints;

    public StripPPEArea(int v, List list0, List list1, List list2, List list3, List list4, float f) {
        this.code = v;
        this.pathPoints = list0;
        this.pathTotalLength = list1;
        this.pathTotalWorkLength = list2;
        this.startPoints = list3;
        this.startPointIndexes = list4;
        this.shotDistance = f;
    }

    public int getCode() {
    }

    public List getPathPoints() {
    }

    public List getPathTotalLength() {
    }

    public List getPathTotalWorkLength() {
    }

    public float getShotDistance() {
    }

    public List getStartPointIndexes() {
        return this.startPointIndexes;
    }

    public List getStartPoints() {
    }

    public void setCode(int v) {
    }

    public void setPathPoints(List list0) {
    }

    public void setPathTotalLength(List list0) {
    }

    public void setPathTotalWorkLength(List list0) {
    }

    public void setShotDistance(float f) {
        this.shotDistance = f;
    }

    public void setStartPointIndexes(List list0) {
    }

    public void setStartPoints(List list0) {
        this.startPoints = list0;
    }
}

