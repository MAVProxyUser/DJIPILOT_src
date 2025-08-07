package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class ViewHolder {
    private final SparseArray cph;
    private View cpi;
    private int mPosition;

    private ViewHolder(Context context0, ViewGroup viewGroup0, int v, int v1) {
    }

    public ViewHolder Wwwwwwwwwwwwwwwww(int v, String s) {
    }

    public ViewHolder Wwwwwwwwwwwwwwwwww(int v, String s) {
        ((TextView)this.getView(v)).setText(s);
        return this;
    }

    public static ViewHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, View view0, ViewGroup viewGroup0, int v, int v1) {
    }

    public ViewHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Bitmap bitmap0) {
    }

    public ViewHolder Xxxxxx(int v, int v1) {
    }

    public View getConvertView() {
    }

    public int getPosition() {
    }

    public View getView(int v) {
        View view0 = (View)this.cph.get(v);
        if(view0 == null) {
            view0 = this.cpi.findViewById(v);
            this.cph.put(v, view0);
        }
        return view0;
    }
}

