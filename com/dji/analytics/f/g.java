package com.dji.analytics.f;

import android.content.Context;
import android.content.SharedPreferences;

public class g {
    private static g bQd;
    private final SharedPreferences bQe;

    private g(Context context0) {
    }

    public static g JO() {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwww(String s, boolean z) {
    }

    public static void a(Context context0) {
    }

    public void a(String s, String s1) {
    }

    public void a(String s, boolean z) {
    }

    public void a(boolean z) {
    }

    public boolean a(String s) {
    }

    public String b() {
        if(this.bQe.contains("com.dji.analytics.uuid")) {
            this.a("com.dji.analytics.dji_yh_d", this.b("com.dji.analytics.uuid"));
            this.c("com.dji.analytics.uuid");
        }
        return this.b("com.dji.analytics.dji_yh_d");
    }

    public String b(String s) {
    }

    public void b(boolean z) {
    }

    public void c(String s) {
        this.bQe.edit().remove(s).apply();
    }

    public boolean c() {
    }

    public void d(String s) {
    }

    public boolean d() {
    }
}

