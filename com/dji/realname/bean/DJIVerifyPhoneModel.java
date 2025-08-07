package com.dji.realname.bean;

import com.dji.realname.controller.DJIVerifyPhoneManager.SnPhoneStatus;
import dji.midware.data.config.P3.ProductType;

public class DJIVerifyPhoneModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CAACStatus extends Enum {
        private static final CAACStatus[] $VALUES;
        public static final enum CAACStatus NeedRegister;
        public static final enum CAACStatus NotNeedRegister;
        public static final enum CAACStatus RegisterOK;
        public static final enum CAACStatus ServerError;
        public static final enum CAACStatus Unknown;
        int data;

        static {
        }

        private CAACStatus(String s, int v, int v1) {
        }

        public static CAACStatus find(int v) {
        }

        public static CAACStatus valueOf(String s) {
        }

        public static CAACStatus[] values() {
        }
    }

    public CAACStatus caacStatus;
    public long checkTime;
    public String comboSn;
    public boolean isFinishCAACRealName;
    public boolean isFinishRealName;
    public ProductType productType;
    public String qrCodeUrl;
    public String sn;
    public SnPhoneStatus status;
    public String uas;
    public String verifyPhone;
    public String verifyPhoneArea;

}

