package com.dji.mapkit.core.offlinemaps;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class PopupMenuExtendAdapter extends BaseAdapter {
    final class ViewHolder {
        public TextView bMm;
        final PopupMenuExtendAdapter gWb;

        private ViewHolder(PopupMenuExtendAdapter popupMenuExtendAdapter0) {
        }

        ViewHolder(PopupMenuExtendAdapter popupMenuExtendAdapter0, com.dji.mapkit.core.offlinemaps.PopupMenuExtendAdapter.1 popupMenuExtendAdapter$10) {
        }
    }

    private List gWa;
    private final LayoutInflater inflater;

    public PopupMenuExtendAdapter(Context context0, List list0) {
    }

    @Override  // android.widget.Adapter
    public int getCount() {
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        return this.gWa.get(v);
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
    }

    class com.dji.mapkit.core.offlinemaps.PopupMenuExtendAdapter.1 {
    }

}

