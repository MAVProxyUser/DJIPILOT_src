package com.dji.active.model;

import java.util.ArrayList;

public class DJIActiveDeviceModel {
    public static class DJIDeviceModel {
        public String appVersion;
        public String deviceName;
        public int deviceType;
        public String email;
        public String firewareVersion;
        public String productType;
        public String registerPhone;
        public String sn;
        public int subProductType;
        public String uid;

        public DJIDeviceModel() {
            this.subProductType = 0;
        }
    }

    public ArrayList models;

}

