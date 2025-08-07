package com.google.android.vending.licensing;

import java.security.PublicKey;

class LicenseValidator {
    private static final int ERROR_CONTACTING_SERVER;
    private static final int ERROR_INVALID_PACKAGE_NAME;
    private static final int ERROR_NON_MATCHING_UID;
    private static final int ERROR_NOT_MARKET_MANAGED;
    private static final int ERROR_OVER_QUOTA;
    private static final int ERROR_SERVER_FAILURE;
    private static final int LICENSED;
    private static final int LICENSED_OLD_KEY;
    private static final int NOT_LICENSED;
    private static final String SIGNATURE_ALGORITHM;
    private static final String TAG;
    private final LicenseCheckerCallback mCallback;
    private final DeviceLimiter mDeviceLimiter;
    private final int mNonce;
    private final String mPackageName;
    private final Policy mPolicy;
    private final String mVersionCode;

    LicenseValidator(Policy policy0, DeviceLimiter deviceLimiter0, LicenseCheckerCallback licenseCheckerCallback0, int v, String s, String s1) {
        this.mPolicy = policy0;
        this.mDeviceLimiter = deviceLimiter0;
        this.mCallback = licenseCheckerCallback0;
        this.mNonce = v;
        this.mPackageName = s;
        this.mVersionCode = s1;
    }

    public LicenseCheckerCallback getCallback() {
        return this.mCallback;
    }

    public int getNonce() {
        return this.mNonce;
    }

    public String getPackageName() {
    }

    private void handleApplicationError(int v) {
    }

    private void handleInvalidResponse() {
    }

    private void handleResponse(int v, ResponseData responseData0) {
    }

    public void verify(PublicKey publicKey0, int v, String s, String s1) {
    }
}

