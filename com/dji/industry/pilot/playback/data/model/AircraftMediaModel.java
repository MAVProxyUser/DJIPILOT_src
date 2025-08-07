package com.dji.industry.pilot.playback.data.model;

public class AircraftMediaModel {
    private String cameraName;
    private long createTime;
    private long mediaId;
    private int mediaIndex;
    private String originPath;

    public String getCameraName() {
    }

    public long getCreateTime() {
    }

    public long getMediaId() {
        return this.mediaId;
    }

    public int getMediaIndex() {
    }

    public String getOriginPath() {
    }

    public boolean isOriginFileExist() {
    }

    public void setCameraName(String s) {
        this.cameraName = s;
    }

    public void setCreateTime(long v) {
    }

    public void setMediaId(long v) {
    }

    public void setMediaIndex(int v) {
    }

    public void setOriginPath(String s) {
    }

    @Override
    public String toString() {
        return "AircraftMediaModel{mediaId=" + this.mediaId + ", createTime=" + this.createTime + ", mediaIndex=" + this.mediaIndex + ", cameraName=\'" + this.cameraName + '\'' + ", originPath=\'" + this.originPath + '\'' + '}';
    }
}

