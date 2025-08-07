package com.dji.active.model;

import java.util.List;

public class DJIActiveSnModel {
    public static class DJISnModel {
        public int activeType;
        public byte[] data;
        public int deviceIndex;
        public int deviceType;
        public int enabled;
        public int moduleType;
        public int productType;
        public String sn;
        public long timestamp;

        @Override
        public String toString() {
        }
    }

    public static final int ACTIVE_TYPE_EAGLE;
    public static final int ACTIVE_TYPE_NORMAL;
    public static final int ACTIVE_TYPE_PAYLOAD;
    public static final int ENABLE_STATE_NOT_CHECK;
    public static final int ENABLE_STATE_NOT_EXIST;
    public static final int ENABLE_STATE_REPEAT_SUCCESS;
    public static final int ENABLE_STATE_SUCCESS;
    public List item;
    public int status;
    public String status_msg;

}

