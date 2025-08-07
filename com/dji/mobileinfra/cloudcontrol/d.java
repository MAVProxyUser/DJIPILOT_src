package com.dji.mobileinfra.cloudcontrol;

import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;

class d implements Cache {
    private final String c;
    private final Cache hgI;
    private final SharedPreferences hgM;

    d(SharedPreferences sharedPreferences0, Cache cache0, String s) {
    }

    @Override  // com.dji.mobileinfra.cloudcontrol.Cache
    public String get() {
        String s = this.hgM.getString(this.c + "-digest", "");
        String s1 = this.hgI.get();
        return (k.Illlllllllllllllllll(s)) || (k.Illlllllllllllllllll(s1)) || !k.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, f.a(s1)) ? "" : s1;
    }

    @Override  // com.dji.mobileinfra.cloudcontrol.Cache
    public void ot(String s) {
        SharedPreferences.Editor sharedPreferences$Editor0 = this.hgM.edit();
        String s1 = k.Illlllllllllllllllll(s) ? "" : f.a(s);
        if(sharedPreferences$Editor0.putString(this.c + "-digest", s1).commit()) {
            this.hgI.ot(s);
        }
    }
}

