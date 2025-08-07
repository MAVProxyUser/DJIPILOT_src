package com.dji.industry.pilot.data.entity;

import com.dji.industry.pilot.domain.model.UpgradeRequest;

public class UpgradeRequestModel {
    private String appKey;
    private String appStatus;
    private String language;
    private String packageName;
    private String platform;
    private String versionCode;
    private String versionName;

    public String getAppKey() {
    }

    public String getAppStatus() {
        return this.appStatus;
    }

    public String getLanguage() {
    }

    public String getPackageName() {
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getVersionCode() {
    }

    public String getVersionName() {
    }

    public void setAppKey(String s) {
    }

    public void setAppStatus(String s) {
    }

    public void setLanguage(String s) {
    }

    public void setPackageName(String s) {
        this.packageName = s;
    }

    public void setPlatform(String s) {
    }

    public void setVersionCode(String s) {
    }

    public void setVersionName(String s) {
    }

    public static UpgradeRequestModel toModel(UpgradeRequest upgradeRequest0) {
    }
}

