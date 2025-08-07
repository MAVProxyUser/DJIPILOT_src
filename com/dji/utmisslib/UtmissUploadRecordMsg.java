package com.dji.utmisslib;

import com.dji.utmisslib.jni.JNIProguardKeepTag;
import org.json.JSONObject;

public class UtmissUploadRecordMsg implements JNIProguardKeepTag {
    Boolean isMotorOn;
    String serialNumber;
    UploadStatus status;
    String timeStamp;

    public UtmissUploadRecordMsg() {
        this.serialNumber = "";
        this.status = UploadStatus.UNKNOWN;
        this.isMotorOn = Boolean.FALSE;
        this.timeStamp = "";
    }

    public UtmissUploadRecordMsg(String s, UploadStatus uploadStatus0, Boolean boolean0, String s1) {
    }

    public static UtmissUploadRecordMsg fromJson(String s) {
    }

    public Boolean getIsMotorOn() {
        return this.isMotorOn;
    }

    public String getSerialNumber() {
    }

    public UploadStatus getStatus() {
    }

    public String getTimeStamp() {
    }

    public void setIsMotorOn(Boolean boolean0) {
    }

    public void setSerialNumber(String s) {
    }

    public void setStatus(UploadStatus uploadStatus0) {
    }

    public void setTimeStamp(String s) {
    }

    public JSONObject toJson() {
    }

    @Override
    public String toString() {
        return this.toJson().toString();
    }
}

