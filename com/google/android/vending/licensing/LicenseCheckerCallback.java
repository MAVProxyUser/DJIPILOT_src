package com.google.android.vending.licensing;

public interface LicenseCheckerCallback {
    public static final int ERROR_CHECK_IN_PROGRESS;
    public static final int ERROR_INVALID_PACKAGE_NAME;
    public static final int ERROR_INVALID_PUBLIC_KEY;
    public static final int ERROR_MISSING_PERMISSION;
    public static final int ERROR_NON_MATCHING_UID;
    public static final int ERROR_NOT_MARKET_MANAGED;

    void allow(int arg1);

    void applicationError(int arg1);

    void dontAllow(int arg1);
}

