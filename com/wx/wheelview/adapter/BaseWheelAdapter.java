package com.wx.wheelview.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.wx.wheelview.util.WheelUtils;
import java.util.List;

public abstract class BaseWheelAdapter extends BaseAdapter {
    protected List axe;
    protected boolean eVd;
    protected boolean gUW;
    protected int iLs;
    private int iLt;

    public BaseWheelAdapter() {
        this.axe = null;
        this.eVd = false;
        this.iLs = 3;
        this.gUW = false;
        this.iLt = -1;
    }

    public final void Ex(int v) {
    }

    public final BaseWheelAdapter Ey(int v) {
    }

    protected abstract View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, View arg2, ViewGroup arg3);

    @Override  // android.widget.BaseAdapter
    public boolean areAllItemsEnabled() {
    }

    public final BaseWheelAdapter eC(List list0) {
    }

    @Override  // android.widget.Adapter
    public final int getCount() {
    }

    @Override  // android.widget.Adapter
    public final Object getItem(int v) {
        return WheelUtils.isEmpty(this.axe) ? null : this.axe.get(v % this.axe.size());
    }

    @Override  // android.widget.Adapter
    public final long getItemId(int v) {
    }

    @Override  // android.widget.Adapter
    public final View getView(int v, View view0, ViewGroup viewGroup0) {
        int v1;
        if(this.eVd) {
            v1 = v % this.axe.size();
        }
        else {
            int v2 = this.iLs;
            if(v < v2 / 2) {
                v1 = -1;
            }
            else {
                v1 = v >= v2 / 2 + this.axe.size() ? -1 : v - this.iLs / 2;
            }
        }
        View view1 = v1 == -1 ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, view0, viewGroup0) : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, view0, viewGroup0);
        if(!this.eVd) {
            if(v1 == -1) {
                view1.setVisibility(4);
                return view1;
            }
            view1.setVisibility(0);
        }
        return view1;
    }

    @Override  // android.widget.BaseAdapter
    public boolean isEnabled(int v) {
    }

    @Override  // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
    }

    @Override  // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
    }

    public final BaseWheelAdapter pe(boolean z) {
    }

    public final BaseWheelAdapter pf(boolean z) {
    }
}

