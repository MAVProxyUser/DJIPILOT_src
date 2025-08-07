package com.dji.mapkit.amap.offlinemap;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView.OnGroupCollapseListener;
import android.widget.ExpandableListView.OnGroupExpandListener;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.dji.mapkit.core.offlinemaps.FilterResults.OnSearchListener;
import com.dji.mapkit.core.offlinemaps.FilterResults;
import java.util.List;

public class OfflineAmapListAdapter extends BaseExpandableListAdapter implements TextWatcher, ExpandableListView.OnGroupCollapseListener, ExpandableListView.OnGroupExpandListener {
    public final class ChildViewHolder {
        public OfflineAmapCity gSK;
        final OfflineAmapListAdapter gSL;

    }

    public final class GroupViewHolder {
        final OfflineAmapListAdapter gSL;
        public OfflineAmapProvince gSM;

        public GroupViewHolder(OfflineAmapListAdapter offlineAmapListAdapter0) {
        }
    }

    private String TAG;
    private boolean[] gSG;
    private AmapOfflineMapManager gSH;
    private boolean gSI;
    private OnSearchListener gSJ;
    private List gSf;
    private String[] gSg;
    private List gSp;
    private Context mContext;

    public OfflineAmapListAdapter(List list0, AmapOfflineMapManager amapOfflineMapManager0, Context context0) {
    }

    protected FilterResults Illlllllllllllllllllll(CharSequence charSequence0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterResults filterResults0) {
    }

    public OfflineMapCity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapProvince offlineMapProvince0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSearchListener filterResults$OnSearchListener0) {
        this.gSJ = filterResults$OnSearchListener0;
    }

    private boolean aA(int v, int v1) {
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    public List bRx() {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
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
        return (long)v;
    }

    @Override  // android.widget.ExpandableListAdapter
    public View getGroupView(int v, boolean z, View view0, ViewGroup viewGroup0) {
        View view2;
        ChildViewHolder offlineAmapListAdapter$ChildViewHolder0;
        View view1;
        GroupViewHolder offlineAmapListAdapter$GroupViewHolder0;
        if(!this.gSI) {
            if(view0 == null) {
                Log.d(this.TAG, "getGroupView: convertView == null");
                offlineAmapListAdapter$GroupViewHolder0 = new GroupViewHolder(this);
                OfflineAmapProvince offlineAmapProvince0 = new OfflineAmapProvince(this.mContext, this.gSH);
                view1 = offlineAmapProvince0.bRN();
                offlineAmapListAdapter$GroupViewHolder0.gSM = offlineAmapProvince0;
                view1.setTag(offlineAmapListAdapter$GroupViewHolder0);
            }
            else if((view0.getTag() instanceof GroupViewHolder)) {
                Log.d(this.TAG, "getGroupView: convertView != null holder instanceof  GroupViewHolder");
                offlineAmapListAdapter$GroupViewHolder0 = (GroupViewHolder)view0.getTag();
                view1 = view0;
            }
            else {
                Log.d(this.TAG, "getGroupView: convertView != null holder !instanceof  GroupViewHolder");
                offlineAmapListAdapter$GroupViewHolder0 = new GroupViewHolder(this);
                OfflineAmapProvince offlineAmapProvince1 = new OfflineAmapProvince(this.mContext, this.gSH);
                view1 = offlineAmapProvince1.bRN();
                offlineAmapListAdapter$GroupViewHolder0.gSM = offlineAmapProvince1;
                view1.setTag(offlineAmapListAdapter$GroupViewHolder0);
            }
            OfflineMapProvince offlineMapProvince0 = (OfflineMapProvince)this.gSf.get(v);
            if(this.gSG[v]) {
                offlineAmapListAdapter$GroupViewHolder0.gSM.lF(true);
            }
            else {
                offlineAmapListAdapter$GroupViewHolder0.gSM.lF(false);
            }
            offlineAmapListAdapter$GroupViewHolder0.gSM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(offlineMapProvince0);
            return view1;
        }
        if(view0 == null) {
            Log.d(this.TAG, "getGroupView: convertView == null onlyShowChild = " + this.gSI);
            offlineAmapListAdapter$ChildViewHolder0 = new ChildViewHolder(this);
            OfflineAmapCity offlineAmapCity0 = new OfflineAmapCity(this.mContext, this.gSH);
            view2 = offlineAmapCity0.bRN();
            offlineAmapListAdapter$ChildViewHolder0.gSK = offlineAmapCity0;
            view2.setTag(offlineAmapListAdapter$ChildViewHolder0);
        }
        else if(view0 != null && ((view0.getTag() instanceof ChildViewHolder))) {
            offlineAmapListAdapter$ChildViewHolder0 = (ChildViewHolder)view0.getTag();
            view2 = view0;
        }
        else {
            offlineAmapListAdapter$ChildViewHolder0 = new ChildViewHolder(this);
            OfflineAmapCity offlineAmapCity1 = new OfflineAmapCity(this.mContext, this.gSH);
            view2 = offlineAmapCity1.bRN();
            offlineAmapListAdapter$ChildViewHolder0.gSK = offlineAmapCity1;
            view2.setTag(offlineAmapListAdapter$ChildViewHolder0);
        }
        OfflineMapCity offlineMapCity0 = (OfflineMapCity)this.gSp.get(v);
        offlineAmapListAdapter$ChildViewHolder0.gSK.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, null);
        offlineAmapListAdapter$ChildViewHolder0.gSK.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(offlineMapCity0);
        return view2;
    }

    @Override  // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
    }

    @Override  // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int v, int v1) {
    }

    @Override  // android.widget.ExpandableListView$OnGroupCollapseListener
    public void onGroupCollapse(int v) {
        boolean[] arr_z = this.gSG;
        if(v > arr_z.length) {
            return;
        }
        arr_z[v] = false;
    }

    @Override  // android.widget.ExpandableListView$OnGroupExpandListener
    public void onGroupExpand(int v) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    public void yd(int v) {
    }

    private boolean ye(int v) {
        return v > 5;
    }
}

