package com.dji.industry.pilot.upgrade2.autotest.model;

import dji.upgrade.component.firmware.model.ComponentType;
import java.util.Map;

public class ComponentConfig {
    public static final String TYPE_AC;
    public static final String TYPE_ADAPTERS;
    public static final String TYPE_BT;
    public static final String TYPE_CAMERA;
    public static final String TYPE_DATABASE;
    public static final String TYPE_GIMBAL;
    public static final String TYPE_RC;
    public String componentType;
    public String dbPath;
    public String downVersion;
    public Map mDownCheckVersions;
    public Map mUpCheckVersions;
    public String upVersion;

    public ComponentType getComponentType() {
    }

    public String getDownVersion() {
    }

    public String getUpVersion() {
    }

    @Override
    public String toString() {
    }
}

