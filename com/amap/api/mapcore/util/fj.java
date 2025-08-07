package com.amap.api.mapcore.util;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView.OnGroupCollapseListener;
import android.widget.ExpandableListView.OnGroupExpandListener;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import java.util.List;

public class fj extends BaseExpandableListAdapter implements ExpandableListView.OnGroupCollapseListener, ExpandableListView.OnGroupExpandListener {
    public final class a {
        public fo a;
        final fj b;

        public a(fj fj0) {
        }
    }

    List a;
    private boolean[] b;
    private Context c;
    private fo d;
    private List e;
    private fq f;
    private OfflineMapManager g;

    public fj(Context context0, fq fq0, OfflineMapManager offlineMapManager0, List list0) {
    }

    static fq a(fj fj0) {
    }

    public void a() {
    }

    public void b() {
    }

    @Override  // android.widget.ExpandableListAdapter
    public Object getChild(int v, int v1) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public long getChildId(int v, int v1) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public View getChildView(int v, int v1, boolean z, View view0, ViewGroup viewGroup0) {

        class com.amap.api.mapcore.util.fj.1 implements View.OnClickListener {
            final OfflineMapCity a;
            final fj b;

            com.amap.api.mapcore.util.fj.1(fj fj0, OfflineMapCity offlineMapCity0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // android.widget.ExpandableListAdapter
    public int getChildrenCount(int v) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public Object getGroup(int v) {
        return ((OfflineMapProvince)this.a.get(v)).getProvinceName();
    }

    @Override  // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.a.size();
    }

    @Override  // android.widget.ExpandableListAdapter
    public long getGroupId(int v) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public View getGroupView(int v, boolean z, View view0, ViewGroup viewGroup0) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
    }

    @Override  // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int v, int v1) {
    }

    @Override  // android.widget.ExpandableListView$OnGroupCollapseListener
    public void onGroupCollapse(int v) {
    }

    @Override  // android.widget.ExpandableListView$OnGroupExpandListener
    public void onGroupExpand(int v) {
        this.b[v] = true;
    }
}

