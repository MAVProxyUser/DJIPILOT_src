package com.dji.industry.pilot.flightbase.setting.rc.buttons;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.widget.cell.TabListAdapter;
import java.util.List;

public class RcKeyMapAdapter extends TabListAdapter {
    protected Drawable cqb;
    private RcKeyMapItem ekt;
    private List list;
    private int resourceId;

    public RcKeyMapAdapter(List list0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabListAdapter
    public void IIllllll(Object object0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabListAdapter
    public void Kkkk(List list0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabListAdapter
    public void Kkkkk(List list0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, RcKeyMapItem rcKeyMap$RcKeyMapItem0, boolean z) {
    }

    @Override  // android.widget.Adapter
    public int getCount() {
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        boolean z = false;
        if(this.cqb == null) {
            this.cqb = viewGroup0.getResources().getDrawable(0x7F080402);  // drawable:ic_confirm
            this.cqb.setBounds(0, 0, this.cqb.getMinimumWidth(), this.cqb.getMinimumHeight());
        }
        if(view0 == null) {
            view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(this.resourceId, viewGroup0, false);
        }
        RcKeyMapItem rcKeyMap$RcKeyMapItem0 = (RcKeyMapItem)this.list.get(v);
        if(this.ekt == this.list.get(v)) {
            z = true;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TextView)view0), rcKeyMap$RcKeyMapItem0, z);
        this.notifyDataSetChanged();
        return view0;
    }
}

