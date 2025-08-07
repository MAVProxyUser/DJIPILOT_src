package com.dji.industry.pilot.gdpr;

public class PrivacyDataDenyException extends Exception {
    private PrivacyDataType[] mDataType;

    public PrivacyDataDenyException(String s, PrivacyDataType[] arr_privacyDataType) {
    }

    public PrivacyDataDenyException(Throwable throwable0, PrivacyDataType[] arr_privacyDataType) {
    }

    public PrivacyDataDenyException(PrivacyDataType[] arr_privacyDataType) {
        this.mDataType = arr_privacyDataType;
    }

    public PrivacyDataType[] getDataType() {
    }
}

