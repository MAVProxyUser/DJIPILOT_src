package com.dji.industry.pilot.domain.model;

public class DownloadingModel implements Cloneable {
    private long dmf;
    private long dmg;
    private long dmh;
    private boolean dmi;
    private String error;
    private int id;
    private int speed;
    private boolean success;

    public void QQOOOOOO(long v) {
    }

    public void QQOOOOOOO(long v) {
    }

    public void QQOOOOOOOO(long v) {
    }

    public int app() {
    }

    public long apq() {
    }

    public long apr() {
    }

    public boolean aps() {
    }

    public DownloadingModel apt() {
    }

    public void cB(boolean z) {
        this.success = z;
    }

    public void cC(boolean z) {
    }

    public void cS(String s) {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return this.apt();
    }

    public String getError() {
    }

    public int getId() {
    }

    public float getProgress() {
        return this.dmf == 0L ? 0.0f : ((float)this.dmg) * 1.0f / ((float)this.dmf);
    }

    public long getTotal() {
    }

    public boolean isSuccess() {
    }

    public void setId(int v) {
        this.id = v;
    }

    public void setSpeed(int v) {
        this.speed = v;
    }
}

