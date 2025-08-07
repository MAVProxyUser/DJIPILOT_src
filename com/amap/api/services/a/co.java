package com.amap.api.services.a;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;

public class co {
    private String a;

    public co(String s) {
    }

    private void a(SharedPreferences.Editor sharedPreferences$Editor0) {
    }

    public String a(Context context0, String s) {
    }

    public void a(Context context0, String s, String s1) {
        if(context0 != null && !TextUtils.isEmpty(s) && !TextUtils.isEmpty(s1)) {
            try {
                SharedPreferences.Editor sharedPreferences$Editor0 = context0.getSharedPreferences(this.a, 0).edit();
                sharedPreferences$Editor0.putString(s, bq.g(be.a(context0, bq.a(s1))));
                this.a(sharedPreferences$Editor0);
            }
            catch(Throwable unused_ex) {
            }
        }
    }

    public void a(Context context0, String s, boolean z) {
    }

    public boolean b(Context context0, String s, boolean z) {
        return Boolean.parseBoolean(this.a(context0, s));
    }
}

