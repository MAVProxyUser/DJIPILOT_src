package com.amap.api.mapcore.util;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView.OnGroupCollapseListener;
import android.widget.ExpandableListView.OnGroupExpandListener;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import java.util.List;

public class fk extends BaseExpandableListAdapter implements ExpandableListView.OnGroupCollapseListener, ExpandableListView.OnGroupExpandListener {
    public final class a {
        public fo a;
        final fk b;

        public a(fk fk0) {
        }
    }

    private boolean[] a;
    private int b;
    private List c;
    private OfflineMapManager d;
    private Context e;

    public fk(List list0, OfflineMapManager offlineMapManager0, Context context0) {
    }

    private boolean a(int v) {
    }

    public void a() {
    }

    public void b() {
        this.b = 0;
        this.notifyDataSetChanged();
    }

    @Override  // android.widget.ExpandableListAdapter
    public Object getChild(int v, int v1) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public long getChildId(int v, int v1) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public View getChildView(int v, int v1, boolean z, View view0, ViewGroup viewGroup0) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public int getChildrenCount(int v) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public Object getGroup(int v) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public int getGroupCount() {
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
    }
}

