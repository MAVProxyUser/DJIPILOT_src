package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Message;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.amap.api.maps.offlinemap.DownloadProgressView;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;

public class fo implements View.OnClickListener {
    private int a;
    private Context b;
    private TextView c;
    private TextView d;
    private ImageView e;
    private TextView f;
    private OfflineMapManager g;
    private OfflineMapCity h;
    private boolean i;
    private Handler j;
    private View k;
    private DownloadProgressView l;

    public fo(Context context0, OfflineMapManager offlineMapManager0) {
        this.a = 0;
        this.i = false;
        this.j = new Handler() {
            final fo a;

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                super.handleMessage(message0);
                try {
                    fo.a(this.a, message0.arg1, message0.arg2);
                }
                catch(Exception exception0) {
                    exception0.printStackTrace();
                }
            }
        };
        this.b = context0;
        this.b();
        this.g = offlineMapManager0;
    }

    private void a(int v, int v1) throws Exception {
    }

    private void a(int v, int v1, boolean z) {
        OfflineMapCity offlineMapCity0 = this.h;
        if(offlineMapCity0 != null) {
            offlineMapCity0.setState(v);
            this.h.setCompleteCode(v1);
        }
        Message message0 = new Message();
        message0.arg1 = v;
        message0.arg2 = v1;
        this.j.sendMessage(message0);
    }

    static void a(fo fo0, int v, int v1) throws Exception {
        fo0.a(v, v1);
    }

    public View a() {
    }

    public void a(int v) {
    }

    public void a(OfflineMapCity offlineMapCity0) {
    }

    private void b() {
    }

    private void b(int v) {
        if(this.a == 1) {
            this.e.setVisibility(8);
            this.f.setVisibility(0);
            this.f.setText("等待中");
            this.f.setTextColor(Color.parseColor("#4287ff"));
            return;
        }
        this.f.setVisibility(0);
        this.e.setVisibility(8);
        this.f.setTextColor(Color.parseColor("#4287ff"));
        this.f.setText("等待中");
    }

    private void c() {
    }

    private void c(int v) {
        this.f.setVisibility(0);
        this.e.setVisibility(8);
        this.f.setTextColor(0xFF888888);
        this.f.setText("暂停");
    }

    private void d() {
    }

    private void d(int v) {
    }

    private void e() {
    }

    private void e(int v) {
    }

    private void f() {
    }

    private void g() {
    }

    private boolean h() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        try {
            if(!eq.d(this.b)) {
                Toast.makeText(this.b, "无网络连接", 0).show();
                return;
            }
            if(this.h != null) {
                int v = this.h.getcompleteCode();
                switch(this.h.getState()) {
                    case 0: {
                        this.g();
                        this.c(v);
                        return;
                    }
                    case 1: 
                    case 4: {
                        return;
                    }
                    default: {
                        if(this.h()) {
                            this.b(v);
                            return;
                        }
                        this.e();
                        return;
                    }
                }
            }
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return;
        }
    }
}

