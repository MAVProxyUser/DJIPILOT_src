package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Handler;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class be {
    public ArrayList a;
    private bp b;
    private Context c;

    public be(Context context0, Handler handler0) {
    }

    private void a(az az0, OfflineMapCity offlineMapCity0) {
    }

    private void a(az az0, OfflineMapProvince offlineMapProvince0) {
    }

    private void a(bk bk0) {
    }

    private void a(OfflineMapCity offlineMapCity0, OfflineMapCity offlineMapCity1) {
    }

    private void a(OfflineMapProvince offlineMapProvince0, OfflineMapProvince offlineMapProvince1) {
        offlineMapProvince0.setUrl(offlineMapProvince1.getUrl());
        offlineMapProvince0.setVersion(offlineMapProvince1.getVersion());
        offlineMapProvince0.setSize(offlineMapProvince1.getSize());
        offlineMapProvince0.setPinyin(offlineMapProvince1.getPinyin());
        offlineMapProvince0.setJianpin(offlineMapProvince1.getJianpin());
    }

    private boolean a(int v, int v1) {
    }

    private boolean a(OfflineMapProvince offlineMapProvince0) {
    }

    public OfflineMapCity a(String s) {
    }

    public ArrayList a() {
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = this.a;
        synchronized(arrayList1) {
            for(Object object0: this.a) {
                arrayList0.add(((OfflineMapProvince)object0));
            }
            return arrayList0;
        }
    }

    public void a(az az0) {
    }

    public void a(List list0) {
    }

    public boolean a(int v) {
    }

    private void b(az az0) {
        File[] arr_file = new File(eq.c(this.c)).listFiles();
        if(arr_file == null) {
            return;
        }
        for(int v = 0; v < arr_file.length; ++v) {
            File file0 = arr_file[v];
            if((file0.isFile()) && (file0.exists()) && (file0.getName().contains(az0.getAdcode())) && (file0.getName().endsWith(".zip.tmp.dt"))) {
                file0.delete();
            }
        }
    }

    private void b(bk bk0) {
    }

    private boolean b(int v) {
        return v == 4;
    }

    public OfflineMapCity b(String s) {
    }

    public ArrayList b() {
    }

    public OfflineMapProvince c(String s) {
        if(s != null && !"".equals(s)) {
            ArrayList arrayList0 = this.a;
            synchronized(arrayList0) {
                for(Object object0: this.a) {
                    OfflineMapProvince offlineMapProvince0 = (OfflineMapProvince)object0;
                    if(!offlineMapProvince0.getProvinceName().trim().equalsIgnoreCase(s.trim())) {
                        continue;
                    }
                    return offlineMapProvince0;
                }
                return null;
            }
        }
        return null;
    }

    public ArrayList c() {
    }

    public ArrayList d() {
    }

    public ArrayList e() {
        ArrayList arrayList0 = this.a;
        synchronized(arrayList0) {
            ArrayList arrayList1 = new ArrayList();
            Iterator iterator0 = this.a.iterator();
        label_4:
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                OfflineMapProvince offlineMapProvince0 = (OfflineMapProvince)object0;
                if(offlineMapProvince0 == null) {
                    continue;
                }
                Iterator iterator1 = offlineMapProvince0.getCityList().iterator();
                while(true) {
                label_9:
                    if(!iterator1.hasNext()) {
                        continue label_4;
                    }
                    Object object1 = iterator1.next();
                    OfflineMapCity offlineMapCity0 = (OfflineMapCity)object1;
                    if(!this.a(offlineMapCity0.getState())) {
                        goto label_9;
                    }
                    arrayList1.add(offlineMapCity0);
                }
            }
            return arrayList1;
        }
    }

    public ArrayList f() {
    }

    public void g() {
    }

    public void h() {
    }
}

