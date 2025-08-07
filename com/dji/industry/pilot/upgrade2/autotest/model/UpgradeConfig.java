package com.dji.industry.pilot.upgrade2.autotest.model;

import java.util.List;

public class UpgradeConfig {
    public static final String TYPE_DATABASE;
    public static final String TYPE_FIRMWARE;
    public boolean clearCache;
    public List componentList;
    public boolean enable;
    public String name;
    public boolean onlyDownload;
    public boolean onlyTransmission;
    public boolean rebootSystem;
    public String upgradeType;

    @Override
    public String toString() {
    }
}

