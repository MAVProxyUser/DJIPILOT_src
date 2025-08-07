package com.dji.mobileinfra;

import android.os.SystemClock;

public class TimeStorage {
    private SharedPreferenceCache hgl;
    private static final String hgq;
    private static final String hgr;
    private volatile TimeFreeze hgs;

    public TimeStorage(SharedPreferenceCache sharedPreferenceCache0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeFreeze timeFreeze0) {
        this.hgs = timeFreeze0;
        SharedPreferenceCache sharedPreferenceCache0 = this.hgl;
        sharedPreferenceCache0.put("com.dji.mobileinfra.grandserializer.cached_deviced_uptime", timeFreeze0.bYK());
        sharedPreferenceCache0.put("com.dji.mobileinfra.grandserializer.cached_ntp_time", timeFreeze0.getTimestamp());
    }

    public TimeFreeze bYM() {
    }

    public TimeFreeze bYN() {
        SharedPreferenceCache sharedPreferenceCache0 = this.hgl;
        if((sharedPreferenceCache0.contains("com.dji.mobileinfra.grandserializer.cached_deviced_uptime")) && (sharedPreferenceCache0.contains("com.dji.mobileinfra.grandserializer.cached_ntp_time"))) {
            long v = sharedPreferenceCache0.get("com.dji.mobileinfra.grandserializer.cached_ntp_time", 0L);
            long v1 = sharedPreferenceCache0.get("com.dji.mobileinfra.grandserializer.cached_deviced_uptime", 0L);
            if(Math.abs(v1 - v - (SystemClock.elapsedRealtime() - System.currentTimeMillis())) < 1000L) {
                this.hgs = new TimeFreeze(v, v1);
            }
            return this.hgs;
        }
        return null;
    }
}

