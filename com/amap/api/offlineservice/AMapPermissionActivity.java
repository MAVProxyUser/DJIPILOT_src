package com.amap.api.offlineservice;

import android.app.Activity;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.os.Build.VERSION;
import java.util.ArrayList;
import java.util.List;

public class AMapPermissionActivity extends Activity {
    private boolean a;
    protected String[] needPermissions;

    private int a(String s) {
    }

    private void a() {

        class com.amap.api.offlineservice.AMapPermissionActivity.1 implements DialogInterface.OnClickListener {
            final AMapPermissionActivity a;

            com.amap.api.offlineservice.AMapPermissionActivity.1(AMapPermissionActivity aMapPermissionActivity0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }


        class com.amap.api.offlineservice.AMapPermissionActivity.2 implements DialogInterface.OnClickListener {
            final AMapPermissionActivity a;

            com.amap.api.offlineservice.AMapPermissionActivity.2(AMapPermissionActivity aMapPermissionActivity0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
                try {
                    this.a.b();
                }
                catch(Throwable throwable0) {
                    throwable0.printStackTrace();
                }
            }
        }

    }

    private void a(String[] arr_s) {
    }

    private boolean a(int[] arr_v) {
    }

    private List b(String[] arr_s) {
        try {
            List list0 = new ArrayList();
            if(Build.VERSION.SDK_INT >= 23) {
                int v;
                for(v = 0; true; ++v) {
                label_3:
                    if(v >= arr_s.length) {
                        return list0;
                    }
                    String s = arr_s[v];
                    if(this.a(s) != 0 || (this.b(s))) {
                        list0.add(s);
                    }
                }
            }
            return list0;
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
        ++v;
        goto label_3;
    }

    private void b() {
    }

    private boolean b(String s) {
    }

    @Override  // android.app.Activity
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
    }

    @Override  // android.app.Activity
    protected void onResume() {
    }
}

