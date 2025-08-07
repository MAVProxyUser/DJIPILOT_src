package com.amap.api.mapcore.util;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;

public class bd extends Thread {
    private Context a;
    private bp b;

    public bd(Context context0) {
        this.a = context0;
        this.b = bp.a(context0);
    }

    private bk a(File file0) {
    }

    private bk a(String s) {
        if(s.equals("quanguo")) {
            s = "quanguogaiyaotu";
        }
        ba ba0 = ba.a(this.a);
        if(ba0 != null) {
            String s1 = ba0.f(s);
            File[] arr_file = new File(eq.c(this.a)).listFiles();
            if(arr_file == null) {
                return null;
            }
            bk bk0 = null;
            int v = 0;
            while(v < arr_file.length) {
                File file0 = arr_file[v];
                if(((file0.getName().contains(s1)) || (file0.getName().contains(s))) && (file0.getName().endsWith(".zip.tmp.dt"))) {
                    bk0 = this.a(file0);
                    if(bk0 == null || bk0.d() == null) {
                        goto label_16;
                    }
                    return bk0;
                }
            label_16:
                ++v;
            }
            return bk0;
        }
        return null;
    }

    private void a() {
    }

    private void a(ArrayList arrayList0, String s) {
    }

    private boolean a(String s, ArrayList arrayList0) {
    }

    private ArrayList b() {
    }

    // This method was un-flattened
    private void b(ArrayList arrayList0, String s) {
        File file0 = new File(eq.a(this.a) + s);
        if(!file0.exists()) {
            return;
        }
        File[] arr_file = file0.listFiles();
        if(arr_file == null) {
            return;
        }
        int v = 0;
        while(v < arr_file.length) {
            File file1 = arr_file[v];
            if(file1.isDirectory()) {
                String s1 = file1.getName();
                if(!TextUtils.isEmpty(s1)) {
                    String[] arr_s = file1.list();
                    if(arr_s != null && (arr_s.length >= 1 && !arrayList0.contains(s1))) {
                        if(s1.equals("a0")) {
                            int v1 = 0;
                            while(v1 < arr_s.length) {
                                if(!"m1.ans".equals(arr_s[v1])) {
                                    ++v1;
                                    continue;
                                }
                                arrayList0.add(s1);
                                break;
                            }
                        }
                        else {
                            int v3 = 0;
                            int v4 = 0;
                            for(int v2 = 0; v2 < arr_s.length; ++v2) {
                                String s2 = arr_s[v2];
                                if("m1.ans".equals(s2)) {
                                    v3 = 1;
                                }
                                if("m3.ans".equals(s2)) {
                                    v4 = 1;
                                }
                            }
                            if(v3 != 0 && v4 != 0) {
                                arrayList0.add(s1);
                            }
                        }
                    }
                }
            }
            ++v;
        }
    }

    @Override
    public void run() {
        try {
            this.a();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }
}

