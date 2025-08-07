package com.dji.industry.pilot.data.model.upgrade;

import dji.upgrade.component.firmware.model.ComponentType;

public class UpgradeComponentItem {
    public static final String TYPE_AC;
    public static final String TYPE_ADAPTERS;
    public static final String TYPE_CAMERA;
    public static final String TYPE_GIMBAL;
    public static final String TYPE_RC;
    private String mComponentType;
    private int mUUID;
    private String mVersion;

    public ComponentType getComponentType() {
        if("rc".equals(this.mComponentType)) {
            return ComponentType.REMOTE_CONTROLLER;
        }
        if("ac".equals(this.mComponentType)) {
            return ComponentType.AIRCRAFT;
        }
        if("camera".equals(this.mComponentType)) {
            return ComponentType.CAMERA;
        }
        if("gimbal".equals(this.mComponentType)) {
            return ComponentType.GIMBAL;
        }
        return "adapters".equals(this.mComponentType) ? ComponentType.ADAPTERS : ComponentType.UNKNOWN;
    }

    public int getUUID() {
    }

    public String getVersion() {
    }

    public void setComponentType(ComponentType componentType0) {
        if(componentType0 == ComponentType.AIRCRAFT) {
            this.mComponentType = "ac";
            return;
        }
        if(componentType0 == ComponentType.REMOTE_CONTROLLER) {
            this.mComponentType = "rc";
            return;
        }
        if(componentType0 == ComponentType.CAMERA) {
            this.mComponentType = "camera";
            return;
        }
        if(componentType0 == ComponentType.GIMBAL) {
            this.mComponentType = "gimbal";
            return;
        }
        if(componentType0 == ComponentType.ADAPTERS) {
            this.mComponentType = "adapters";
        }
    }

    public void setUUID(int v) {
    }

    public void setVersion(String s) {
        this.mVersion = s;
    }

    @Override
    public String toString() {
        return "UpgradeComponentConfig{mComponentType=\'" + this.mComponentType + '\'' + ", mVersion=\'" + this.mVersion + '\'' + ", mUUID=" + this.mUUID + '}';
    }
}

