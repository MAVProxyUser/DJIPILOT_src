package com.dji.industry.pilot.domain.model;

public class LiveVideoInfo {
    public int audioBitRate;
    public int dmV;
    public int dmW;
    public boolean dmX;
    public int dmY;
    public int dmZ;
    public int fps;
    public int jitter;
    public int quality;
    public int rtt;
    public int videoBitRate;

    public int apW() {
    }

    public int apX() {
    }

    public boolean apY() {
    }

    public int apZ() {
    }

    public int aqa() {
        return this.audioBitRate;
    }

    public int aqb() {
    }

    public int aqc() {
        return this.dmW;
    }

    public void cZ(boolean z) {
    }

    public void dT(int v) {
    }

    public int getFps() {
    }

    public int getJitter() {
    }

    public int getQuality() {
    }

    public int getRtt() {
    }

    public void mg(int v) {
    }

    public void mh(int v) {
    }

    public void mi(int v) {
    }

    public void mj(int v) {
    }

    public void mk(int v) {
    }

    public void ml(int v) {
        this.dmW = v;
    }

    public void setFps(int v) {
    }

    public void setJitter(int v) {
    }

    public void setRtt(int v) {
    }

    @Override
    public String toString() {
        return "LiveVideoInfo{fps=" + this.fps + ", videoBitRate=" + this.videoBitRate + ", audioBitRate=" + this.audioBitRate + ", cacheListSize=" + this.dmV + ", videoBufferSize=" + this.dmW + ", isAudioMute=" + this.dmX + ", rtt=" + this.rtt + ", jitter=" + this.jitter + ", dropRate=" + this.dmY + ", trendline=" + this.dmZ + '}';
    }
}

