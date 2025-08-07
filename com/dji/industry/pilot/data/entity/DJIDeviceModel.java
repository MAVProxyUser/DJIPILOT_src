package com.dji.industry.pilot.data.entity;

import com.dji.industry.pilot.domain.model.DJIDevice;

public class DJIDeviceModel {
    private String deviceName;
    private String deviceSn;
    private String deviceType;

    public DJIDevice fromModel() {
    }

    public String getDeviceName() {
    }

    public String getDeviceSn() {
    }

    public String getDeviceType() {
    }

    public void setDeviceName(String s) {
    }

    public void setDeviceSn(String s) {
        this.deviceSn = s;
    }

    public void setDeviceType(String s) {
        this.deviceType = s;
    }

    public static DJIDeviceModel toModel(DJIDevice dJIDevice0) {
    }

    @Override
    public String toString() {
    }
}

