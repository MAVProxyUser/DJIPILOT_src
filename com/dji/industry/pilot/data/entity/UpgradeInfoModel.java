package com.dji.industry.pilot.data.entity;

import com.dji.industry.pilot.domain.model.AppUpgrade;

public class UpgradeInfoModel {
    private String downloadUrl;
    private Long fileSize;
    private Integer force;
    private String log;
    private String md5;
    private Integer newVersionCode;
    private String newVersionName;
    private Boolean update;

    public AppUpgrade fromModel() {
    }

    public String getDownloadUrl() {
    }

    public Long getFileSize() {
    }

    public Integer getForce() {
    }

    public String getLog() {
        return this.log;
    }

    public String getMd5() {
    }

    public Integer getNewVersionCode() {
        return this.newVersionCode;
    }

    public String getNewVersionName() {
    }

    public Boolean getUpdate() {
    }

    public void setDownloadUrl(String s) {
    }

    public void setFileSize(Long long0) {
        this.fileSize = long0;
    }

    public void setForce(Integer integer0) {
    }

    public void setLog(String s) {
    }

    public void setMd5(String s) {
        this.md5 = s;
    }

    public void setNewVersionCode(Integer integer0) {
    }

    public void setNewVersionName(String s) {
        this.newVersionName = s;
    }

    public void setUpdate(Boolean boolean0) {
    }
}

