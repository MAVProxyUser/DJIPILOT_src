package com.dji.industry.pilot.domain.event;

public class DataUpgradeEvent {
    private String content;
    private int djm;
    private int djn;
    private boolean djo;
    private boolean djp;
    private boolean djq;
    private boolean djr;
    private boolean djs;
    private String title;

    public DataUpgradeEvent(String s, String s1, int v, int v1, boolean z, boolean z1) {
    }

    public DataUpgradeEvent(String s, String s1, int v, int v1, boolean z, boolean z1, boolean z2) {
    }

    public DataUpgradeEvent(String s, String s1, int v, int v1, boolean z, boolean z1, boolean z2, boolean z3) {
        this.djr = true;
        this.djs = true;
        this.title = s;
        this.content = s1;
        this.djm = v;
        this.djn = v1;
        this.djo = z;
        this.djp = z1;
        this.djq = z2;
        this.djr = z3;
    }

    public int anJ() {
        return this.djm;
    }

    public int anK() {
    }

    public boolean anL() {
    }

    public boolean anM() {
    }

    public boolean anN() {
        return this.djq;
    }

    public boolean anO() {
        return this.djs;
    }

    public void ch(boolean z) {
        this.djo = z;
    }

    public void ci(boolean z) {
    }

    public void cj(boolean z) {
        this.djq = z;
    }

    public void ck(boolean z) {
        this.djr = z;
    }

    public void cl(boolean z) {
    }

    public String getContent() {
    }

    public String getTitle() {
    }

    public boolean isSupport() {
        return this.djr;
    }

    public void lS(int v) {
    }

    public void lT(int v) {
    }

    public void setContent(String s) {
    }

    public void setTitle(String s) {
        this.title = s;
    }
}

