package com.dji.mobileinfra.cloudcontrol;

import android.content.SharedPreferences;

class j implements Cache {
    private final String b;
    private final SharedPreferences hgM;

    j(SharedPreferences sharedPreferences0, String s) {
    }

    @Override  // com.dji.mobileinfra.cloudcontrol.Cache
    public String get() {
    }

    @Override  // com.dji.mobileinfra.cloudcontrol.Cache
    public void ot(String s) {
        this.hgM.edit().putString(this.b, s).apply();
    }
}

