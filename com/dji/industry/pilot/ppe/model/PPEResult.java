package com.dji.industry.pilot.ppe.model;

import java.util.ArrayList;

public class PPEResult {
    private double direction;
    private double distanceAll;
    private double farmArea;
    private double obsArea;
    private int shotNum;
    private double sprayArea;
    private double stepH;
    private double stepW;
    private ArrayList waypointList;

    public PPEResult(PPEResult pPEResult0) {
    }

    public PPEResult(ArrayList arrayList0, double f, double f1, double f2, double f3, int v, double f4, double f5, double f6) {
        this.waypointList = arrayList0;
        this.farmArea = f;
        this.obsArea = f1;
        this.sprayArea = f2;
        this.distanceAll = f3;
        this.shotNum = v;
        this.stepH = f4;
        this.stepW = f5;
        this.direction = f6;
    }

    public double getDirection() {
    }

    public double getDistanceAll() {
        return this.distanceAll;
    }

    public double getFarmArea() {
        return this.farmArea;
    }

    public double getObsArea() {
        return this.obsArea;
    }

    public int getShotNum() {
    }

    public double getSprayArea() {
    }

    public double getStepH() {
    }

    public double getStepW() {
    }

    public ArrayList getWaypointList() {
        return this.waypointList;
    }

    @Override
    public String toString() {
        return "PPEResult{waypointList=" + this.waypointList + ", farmArea=" + this.farmArea + ", obsArea=" + this.obsArea + ", sprayArea=" + this.sprayArea + ", distanceAll=" + this.distanceAll + ", shotNum=" + this.shotNum + ", stepH=" + this.stepH + ", stepW=" + this.stepW + ", direction=" + this.direction + '}';
    }
}

