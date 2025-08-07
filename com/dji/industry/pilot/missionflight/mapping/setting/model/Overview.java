package com.dji.industry.pilot.missionflight.mapping.setting.model;

public class Overview {
    private int distance;
    private boolean fHd;
    private boolean fHe;
    private int fHf;
    private int fHg;
    private int photoCount;
    private int time;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
        this.fHd = overview0.fHd;
        this.fHe = overview0.fHe;
        this.distance = overview0.distance;
        this.photoCount = overview0.photoCount;
        this.fHf = overview0.fHf;
        this.fHg = overview0.fHg;
        this.time = overview0.time;
    }

    public int bqE() {
        return this.fHf;
    }

    public int bqF() {
        return this.fHg;
    }

    public int getDistance() {
    }

    public int getPhotoCount() {
    }

    public int getTime() {
        return this.time;
    }

    public void init() {
    }

    public boolean isClearable() {
    }

    public boolean isRemovable() {
        return this.fHd;
    }

    public void jj(boolean z) {
    }

    public void jk(boolean z) {
    }

    public void sX(int v) {
    }

    public void sY(int v) {
    }

    public void sZ(int v) {
    }

    public void setDistance(int v) {
        this.distance = v;
    }

    public void setTime(int v) {
    }
}

