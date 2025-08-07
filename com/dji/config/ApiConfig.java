package com.dji.config;

public class ApiConfig {
    private static final String TAG;
    private static volatile ApiConfig bVb;
    private static volatile boolean bVc;
    private boolean bVd;
    private boolean bVe;
    private boolean bVf;
    private boolean bVg;

    static {
        ApiConfig.TAG = "ApiConfig";
        ApiConfig.bVc = false;
    }

    public void H(boolean z) {
    }

    public void I(boolean z) {
    }

    public void J(boolean z) {
    }

    public static ApiConfig Nb() {
        if(ApiConfig.bVb == null) {
            Class class0 = ApiConfig.class;
            synchronized(class0) {
                if(ApiConfig.bVb == null) {
                    ApiConfig.bVb = new ApiConfig();
                }
                return ApiConfig.bVb;
            }
        }
        return ApiConfig.bVb;
    }

    public boolean Nc() {
        return this.bVe;
    }

    public boolean Nd() {
    }

    public boolean Ne() {
    }

    public boolean isDebug() {
        return this.bVd;
    }

    public void setDebug(boolean z) {
    }
}

