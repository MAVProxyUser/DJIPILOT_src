package com.dji.industry.pilot.ppe.model;

public class StripPPEInput {
    public static final int EDGE_EXTEND_MODE_AUTO;
    public static final int EDGE_EXTEND_MODE_MANUAL;
    public static final double FOCAL_LENGTH;
    private int cutDistance;
    private double dir;
    private float dsmSimpleRange;
    private int edgeExtendMode;
    private double edgeOffset;
    private double focalLength;
    private boolean hasCenterLine;
    private int leftExtandDistance;
    private float overlapH;
    private int overlapType;
    private float overlapW;
    private int rightExtandDistance;
    private double sensorH;
    private double sensorW;
    private double shotAngle;
    private int shotHeight;
    private float speed;
    private int taskModel;
    private float tiltOverlapH;
    private float tiltOverlapW;
    private int tiltShotHeight;
    private float tiltSpeed;

    public StripPPEInput() {
    }

    public StripPPEInput(int v, float f, float f1, float f2, double f3, double f4, double f5, double f6, double f7, int v1) {
        this.shotHeight = v;
        this.overlapW = f;
        this.overlapH = f1;
        this.speed = f2;
        this.dir = f3;
        this.edgeOffset = f4;
        this.shotAngle = f5;
        this.sensorW = f6;
        this.sensorH = f7;
        this.edgeExtendMode = v1;
    }

    public static StripPPEInput defaultInput() {
    }

    public int getCutDistance() {
    }

    public double getDir() {
    }

    public float getDsmSimpleRange() {
    }

    public int getEdgeExtendMode() {
        return this.edgeExtendMode;
    }

    public double getEdgeOffset() {
        return this.edgeOffset;
    }

    public double getFocalLength() {
    }

    public int getLeftExtandDistance() {
    }

    public float getOverlapH() {
    }

    public int getOverlapType() {
    }

    public float getOverlapW() {
    }

    public int getRightExtandDistance() {
    }

    public double getSensorH() {
    }

    public double getSensorW() {
    }

    public double getShotAngle() {
        return this.shotAngle;
    }

    public int getShotHeight() {
    }

    public float getSpeed() {
    }

    public int getTaskModel() {
    }

    public float getTiltOverlapH() {
    }

    public float getTiltOverlapW() {
    }

    public int getTiltShotHeight() {
    }

    public float getTiltSpeed() {
    }

    public boolean isHasCenterLine() {
    }

    public void setCutDistance(int v) {
        this.cutDistance = v;
    }

    public void setDir(int v) {
    }

    public void setDsmSimpleRange(float f) {
    }

    public void setEdgeExtendMode(int v) {
    }

    public void setEdgeOffset(double f) {
    }

    public void setFocalLength(double f) {
    }

    public void setHasCenterLine(boolean z) {
    }

    public void setLeftExtandDistance(int v) {
    }

    public void setOverlapH(float f) {
    }

    public void setOverlapType(int v) {
        this.overlapType = v;
    }

    public void setOverlapW(float f) {
    }

    public void setRightExtandDistance(int v) {
        this.rightExtandDistance = v;
    }

    public void setSensorH(double f) {
    }

    public void setSensorW(double f) {
    }

    public void setShotAngle(double f) {
        this.shotAngle = f;
    }

    public void setShotHeight(int v) {
    }

    public void setSpeed(float f) {
    }

    public void setTaskModel(int v) {
    }

    public void setTiltOverlapH(float f) {
    }

    public void setTiltOverlapW(float f) {
    }

    public void setTiltShotHeight(int v) {
    }

    public void setTiltSpeed(float f) {
    }
}

