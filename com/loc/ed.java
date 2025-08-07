package com.loc;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import java.util.Hashtable;
import org.json.JSONObject;

public final class ed {
    static final class a {
        private dw a;
        private String b;

        protected a() {
            this.a = null;
            this.b = null;
        }

        public final dw a() {
        }

        public final void a(dw dw0) {
        }

        public final void a(String s) {
        }

        public final String b() {
        }
    }

    Hashtable a;
    boolean b;
    long c;
    String d;
    dz e;
    boolean f;
    boolean g;
    String h;
    private long i;
    private boolean j;
    private String k;
    private String l;
    private String m;
    private long n;

    private dw a(String s, StringBuilder stringBuilder0) {
    }

    private a a(StringBuilder stringBuilder0, String s) {
    }

    private String a(String s, StringBuilder stringBuilder0, Context context0) {
    }

    private void a(Context context0, String s) throws Exception {
        StringBuilder stringBuilder3;
        dw dw0;
        JSONObject jSONObject1;
        JSONObject jSONObject0;
        StringBuilder stringBuilder2;
        StringBuilder stringBuilder1;
        StringBuilder stringBuilder0;
        SQLiteDatabase sQLiteDatabase1;
        Cursor cursor0;
        SQLiteDatabase sQLiteDatabase0;
        if(!em.m()) {
            return;
        }
        if(context0 == null) {
            return;
        }
        try {
            sQLiteDatabase0 = context0.openOrCreateDatabase("hmdb", 0, null);
        }
        catch(Throwable throwable0) {
            cursor0 = null;
            sQLiteDatabase1 = null;
            goto label_109;
        }
        try {
            boolean z = et.a(sQLiteDatabase0, "hist");
        }
        catch(Throwable throwable0) {
            sQLiteDatabase1 = sQLiteDatabase0;
            cursor0 = null;
            goto label_109;
        }
        if(!z) {
            if(sQLiteDatabase0 != null) {
                try {
                    if(!sQLiteDatabase0.isOpen()) {
                        return;
                    }
                    sQLiteDatabase0.close();
                }
                catch(Throwable throwable0) {
                    cursor0 = null;
                    sQLiteDatabase1 = sQLiteDatabase0;
                    goto label_109;
                }
                return;
            }
            return;
        }
        try {
            stringBuilder0 = new StringBuilder();
            stringBuilder0.append("time >");
            stringBuilder0.append(et.a() - em.l());
        }
        catch(Throwable throwable0) {
            sQLiteDatabase1 = sQLiteDatabase0;
            cursor0 = null;
            goto label_109;
        }
        if(s != null) {
            try {
                stringBuilder0.append(" and feature = \'");
                stringBuilder0.append(s + "\'");
            }
            catch(Throwable throwable0) {
                cursor0 = null;
                sQLiteDatabase1 = sQLiteDatabase0;
                goto label_109;
            }
        }
        try {
            stringBuilder1 = stringBuilder0;
            cursor0 = sQLiteDatabase0.query("hist" + this.k, new String[]{"feature", " nb", "loc"}, stringBuilder0.toString(), null, null, null, "time ASC", null);
        }
        catch(Throwable throwable0) {
            sQLiteDatabase1 = sQLiteDatabase0;
            cursor0 = null;
            goto label_109;
        }
        try {
            stringBuilder2 = new StringBuilder();
            if(this.l == null) {
                this.l = ec.a("MD5", k.c(context0));
            }
            if(cursor0 != null && (cursor0.moveToFirst())) {
                while(true) {
                label_38:
                    boolean z1 = cursor0.getString(0).startsWith("{");
                    String s1 = ",access";
                    if(z1) {
                        jSONObject0 = new JSONObject(cursor0.getString(0));
                        stringBuilder2.delete(0, stringBuilder2.length());
                        if(TextUtils.isEmpty(cursor0.getString(1))) {
                            if(!et.a(jSONObject0, "mmac")) {
                                goto label_52;
                            }
                            stringBuilder2.append("#");
                            stringBuilder2.append(jSONObject0.getString("mmac"));
                        label_50:
                            stringBuilder2.append(s1);
                        }
                        else {
                            s1 = cursor0.getString(1);
                            goto label_50;
                        }
                    label_52:
                        jSONObject1 = new JSONObject(cursor0.getString(2));
                        if(et.a(jSONObject1, "type")) {
                            jSONObject1.put("type", "new");
                        }
                    }
                    else {
                        JSONObject jSONObject2 = new JSONObject(new String(ec.c(o.b(cursor0.getString(0)), this.l), "UTF-8"));
                        stringBuilder2.delete(0, stringBuilder2.length());
                        if(TextUtils.isEmpty(cursor0.getString(1))) {
                            if(!et.a(jSONObject2, "mmac")) {
                                goto label_67;
                            }
                            stringBuilder2.append("#");
                            stringBuilder2.append(jSONObject2.getString("mmac"));
                        label_65:
                            stringBuilder2.append(s1);
                        }
                        else {
                            s1 = new String(ec.c(o.b(cursor0.getString(1)), this.l), "UTF-8");
                            goto label_65;
                        }
                    label_67:
                        jSONObject1 = new JSONObject(new String(ec.c(o.b(cursor0.getString(2)), this.l), "UTF-8"));
                        if(et.a(jSONObject1, "type")) {
                            jSONObject1.put("type", "new");
                        }
                        jSONObject0 = jSONObject2;
                    }
                    dw0 = new dw("");
                    dw0.b(jSONObject1);
                    boolean z2 = et.a(jSONObject0, "mmac");
                    if(z2) {
                        if(!et.a(jSONObject0, "cgi")) {
                            goto label_86;
                        }
                        String s2 = jSONObject0.getString("cgi") + "#" + "network#";
                        if(jSONObject0.getString("cgi").contains("#")) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(s2);
                            stringBuilder3.append("cgiwifi");
                        }
                        else {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(s2);
                            stringBuilder3.append("wifi");
                        }
                    }
                    else {
                    label_86:
                        if(!et.a(jSONObject0, "cgi")) {
                            goto label_101;
                        }
                        String s3 = jSONObject0.getString("cgi") + "#" + "network#";
                        if(!jSONObject0.getString("cgi").contains("#")) {
                            goto label_101;
                        }
                        stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(s3);
                        stringBuilder3.append("cgi");
                    }
                    goto label_97;
                }
            }
            else {
                goto label_126;
            }
            goto label_127;
        }
        catch(Throwable throwable0) {
        }
        sQLiteDatabase1 = sQLiteDatabase0;
        goto label_109;
    label_97:
        StringBuilder stringBuilder4 = stringBuilder1;
        sQLiteDatabase1 = sQLiteDatabase0;
        try {
            this.a(stringBuilder3.toString(), stringBuilder2, dw0, context0, false);
            goto label_103;
        label_101:
            stringBuilder4 = stringBuilder1;
            sQLiteDatabase1 = sQLiteDatabase0;
        label_103:
            if(cursor0.moveToNext()) {
                stringBuilder1 = stringBuilder4;
                sQLiteDatabase0 = sQLiteDatabase1;
                goto label_38;
            }
            stringBuilder2.delete(0, stringBuilder2.length());
            stringBuilder4.delete(0, stringBuilder4.length());
            goto label_127;
        }
        catch(Throwable throwable0) {
        }
        try {
        label_109:
            en.a(throwable0, "DB", "fetchHist p2");
            goto label_117;
        }
        catch(Throwable throwable1) {
        }
        if(cursor0 != null) {
            cursor0.close();
        }
        if(sQLiteDatabase1 != null && (sQLiteDatabase1.isOpen())) {
            sQLiteDatabase1.close();
        }
        throw throwable1;
    label_117:
        if(cursor0 != null) {
            cursor0.close();
        }
        if(sQLiteDatabase1 != null && (sQLiteDatabase1.isOpen())) {
            sQLiteDatabase1.close();
        }
        return;
    label_126:
        sQLiteDatabase1 = sQLiteDatabase0;
    label_127:
        if(cursor0 != null) {
            cursor0.close();
        }
        if(sQLiteDatabase1 != null && (sQLiteDatabase1.isOpen())) {
            sQLiteDatabase1.close();
        }
    }

    private void a(String s, AMapLocation aMapLocation0, StringBuilder stringBuilder0, Context context0) throws Exception {
        if(context0 == null) {
            return;
        }
        if(this.l == null) {
            this.l = ec.a("MD5", k.c(context0));
        }
        String s1 = this.a(s, stringBuilder0, context0);
        StringBuilder stringBuilder1 = new StringBuilder();
        SQLiteDatabase sQLiteDatabase0 = null;
        try {
            sQLiteDatabase0 = context0.openOrCreateDatabase("hmdb", 0, null);
            stringBuilder1.append("CREATE TABLE IF NOT EXISTS hist");
            stringBuilder1.append(this.k);
            stringBuilder1.append(" (feature VARCHAR PRIMARY KEY, nb VARCHAR, loc VARCHAR, time VARCHAR);");
            sQLiteDatabase0.execSQL(stringBuilder1.toString());
            stringBuilder1.delete(0, stringBuilder1.length());
            stringBuilder1.append("REPLACE INTO ");
            stringBuilder1.append("hist");
            stringBuilder1.append(this.k);
            stringBuilder1.append(" VALUES (?, ?, ?, ?)");
            Object[] arr_object = new Object[4];
            arr_object[0] = s1;
            String s2 = this.l;
            arr_object[1] = ec.b(stringBuilder0.toString().getBytes("UTF-8"), s2);
            arr_object[2] = ec.b(aMapLocation0.toStr().getBytes("UTF-8"), this.l);
            arr_object[3] = aMapLocation0.getTime();
            for(int v = 1; v < 3; ++v) {
                arr_object[v] = o.b(((byte[])arr_object[v]));
            }
            sQLiteDatabase0.execSQL(stringBuilder1.toString(), arr_object);
            stringBuilder1.delete(0, stringBuilder1.length());
        }
        catch(Throwable throwable0) {
            try {
                en.a(throwable0, "DB", "updateHist");
            }
            catch(Throwable throwable1) {
                stringBuilder1.delete(0, stringBuilder1.length());
                if(sQLiteDatabase0 != null && (sQLiteDatabase0.isOpen())) {
                    sQLiteDatabase0.close();
                }
                throw throwable1;
            }
            stringBuilder1.delete(0, stringBuilder1.length());
            if(sQLiteDatabase0 != null && (sQLiteDatabase0.isOpen())) {
                sQLiteDatabase0.close();
            }
            return;
        }
        stringBuilder1.delete(0, stringBuilder1.length());
        if(sQLiteDatabase0 != null && (sQLiteDatabase0.isOpen())) {
            sQLiteDatabase0.close();
        }
    }

    private static void a(String s, Hashtable hashtable0) {
        if(TextUtils.isEmpty(s)) {
            return;
        }
        hashtable0.clear();
        String[] arr_s = s.split("#");
        for(int v = 0; v < arr_s.length; ++v) {
            String s1 = arr_s[v];
            if(!TextUtils.isEmpty(s1) && !s1.contains("|")) {
                hashtable0.put(s1, "");
            }
        }
    }

    private static double[] a(double[] arr_f, double[] arr_f1) {
        double[] arr_f2 = new double[3];
        double f = 0.0;
        double f1 = 0.0;
        double f2 = 0.0;
        int v2 = 0;
        int v3 = 0;
        for(int v1 = 0; v1 < arr_f.length; ++v1) {
            f1 += arr_f[v1] * arr_f[v1];
            f2 += arr_f1[v1] * arr_f1[v1];
            f += arr_f[v1] * arr_f1[v1];
            if(arr_f1[v1] == 1.0) {
                ++v3;
                if(arr_f[v1] == 1.0) {
                    ++v2;
                }
            }
        }
        arr_f2[0] = f / (Math.sqrt(f1) * Math.sqrt(f2));
        arr_f2[1] = ((double)v2) * 1.0 / ((double)v3);
        arr_f2[2] = (double)v2;
        for(int v = 0; v < 2; ++v) {
            if((arr_f2[v] > 1.0)) {
                arr_f2[v] = 1.0;
            }
        }
        return arr_f2;
    }

    public final dw a(Context context0, String s, StringBuilder stringBuilder0, boolean z) {
    }

    public final dw a(ea ea0, boolean z, dw dw0, eb eb0, StringBuilder stringBuilder0, String s, Context context0, boolean z1) {
    }

    public final void a() {
    }

    public final void a(Context context0) {
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption0) {
    }

    public final void a(dz dz0) {
    }

    public final void a(String s) {
    }

    public final void a(String s, StringBuilder stringBuilder0, dw dw0, Context context0, boolean z) {
    }

    private boolean b() {
    }

    public final void b(Context context0) {
    }

    private void c() {
    }
}

