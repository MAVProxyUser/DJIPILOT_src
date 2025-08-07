package com.amap.api.mapcore.util;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AbsListView;
import android.widget.AutoCompleteTextView;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.amap.api.maps.offlinemap.DownLoadExpandListView;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager.OfflineLoadedListener;
import com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.amap.api.offlineservice.a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class fq extends a implements TextWatcher, View.OnTouchListener, AbsListView.OnScrollListener, OfflineLoadedListener, OfflineMapDownloadListener {
    private ImageView b;
    private RelativeLayout c;
    private DownLoadExpandListView d;
    private ListView e;
    private ExpandableListView f;
    private ImageView g;
    private ImageView h;
    private AutoCompleteTextView i;
    private RelativeLayout j;
    private RelativeLayout k;
    private ImageView l;
    private ImageView m;
    private RelativeLayout n;
    private List o;
    private fk p;
    private OfflineMapManager q;
    private fj r;
    private fl s;
    private boolean t;
    private boolean u;
    private int v;
    private long w;
    private fm x;
    private boolean y;

    public fq() {
        this.o = new ArrayList();
        this.q = null;
        this.t = true;
        this.u = true;
        this.v = -1;
        this.w = 0L;
        this.y = true;
    }

    static AutoCompleteTextView a(fq fq0) {
    }

    @Override  // com.amap.api.offlineservice.a
    public void a() {

        class com.amap.api.mapcore.util.fq.1 implements View.OnClickListener {
            final fq a;

            com.amap.api.mapcore.util.fq.1(fq fq0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // com.amap.api.offlineservice.a
    public void a(View view0) {
    }

    public void a(OfflineMapCity offlineMapCity0) {
    }

    public void a(boolean z) {
        int v = 0;
        if(z) {
            this.j.setVisibility(8);
            this.k.setVisibility(8);
            this.d.setVisibility(8);
            this.f.setVisibility(8);
            this.n.setVisibility(8);
            this.e.setVisibility(0);
            return;
        }
        this.j.setVisibility(0);
        this.k.setVisibility(0);
        this.n.setVisibility(0);
        this.d.setVisibility((this.u ? 0 : 8));
        ExpandableListView expandableListView0 = this.f;
        if(!this.t) {
            v = 8;
        }
        expandableListView0.setVisibility(v);
        this.e.setVisibility(8);
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    static ImageView b(fq fq0) {
        return fq0.l;
    }

    @Override  // com.amap.api.offlineservice.a
    public boolean b() {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    static ImageView c(fq fq0) {
    }

    @Override  // com.amap.api.offlineservice.a
    public RelativeLayout c() {
        if(this.c == null) {
            this.c = (RelativeLayout)fs.a(this.a, 0x7F030004, null);  // array:area_format_array
        }
        return this.c;
    }

    @Override  // com.amap.api.offlineservice.a
    public void d() {
    }

    public void i() {
    }

    private void j() {
    }

    private void k() {
        this.l();
        this.s = new fl(this.o, this.q, this.a);
        this.e.setAdapter(this.s);
    }

    private void l() {
    }

    private void m() {
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineMapDownloadListener
    public void onCheckUpdate(boolean z, String s) {
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineMapDownloadListener
    public void onDownload(int v, int v1, String s) {
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineMapDownloadListener
    public void onRemove(boolean z, String s, String s1) {
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public void onScroll(AbsListView absListView0, int v, int v1, int v2) {
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public void onScrollStateChanged(AbsListView absListView0, int v) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {

        class com.amap.api.mapcore.util.fq.2 implements Comparator {
            final fq a;

            com.amap.api.mapcore.util.fq.2(fq fq0) {
            }

            public int a(OfflineMapCity offlineMapCity0, OfflineMapCity offlineMapCity1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        this.m();
        if(view0.getId() == 0x7F070018) {  // dimen:abc_control_corner_material
            this.j();
        }
        return false;
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineLoadedListener
    public void onVerifyComplete() {
    }
}

