package com.dji.industry.pilot.gdpr;

import android.content.Context;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;

public abstract class BasePrivacyDataManager {
    private static final String TAG;
    private final int VERSION;
    private Context eCP;

    public void Lllllllllll(Context context0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyDataType privacyDataType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyDataType privacyDataType0, boolean z) {
    }

    public void aQA() {
    }

    public boolean aQB() {
    }

    public void aQC() {
        SharedPreferencesUtil.putInt("pref_key_ddpr_version", 2, true);
        SharedPreferencesUtil.putBoolean("pref_key_gdpr_initial_with_user", true, true);
    }

    public boolean aQD() {
    }

    public boolean aQE() {
    }

    public boolean aQF() {
    }

    public boolean aQG() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyDataType.DEVICE_ACCURATE_GPS);
    }

    public boolean aQH() {
    }

    public boolean aQI() {
    }

    public boolean aQJ() {
    }

    public boolean aQK() {
    }

    public Context aQL() {
    }

    public boolean ajw() {
        return SharedPreferencesUtil.getBoolean("pref_key_gdpr_initial", false, false);
    }

    public void gg(boolean z) {
    }

    public void gh(boolean z) {
    }

    public void gi(boolean z) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyDataType.MOBILE_ACCURATE_GPS, z);
    }

    public void gj(boolean z) {
    }

    public void gk(boolean z) {
    }

    public void gl(boolean z) {
    }

    public void gm(boolean z) {
    }

    public void gn(boolean z) {
    }

    public void reset() {
    }

    class com.dji.industry.pilot.gdpr.BasePrivacyDataManager.1 {
        static final int[] ezE;

        static {
        }
    }

}

