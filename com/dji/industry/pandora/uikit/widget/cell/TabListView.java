package com.dji.industry.pandora.uikit.widget.cell;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.widget.DjiPopupWindow.OnViewListener;
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout.Tab;
import com.google.android.material.tabs.TabLayout;

public class TabListView extends LinearLayout {
    private TextView cfh;
    private TabLayout cql;
    private int cqm;
    private int cqn;
    private OnViewListener cqo;
    private ListView listView;
    private AdapterView.OnItemClickListener rw;

    public TabListView(Context context0) {
    }

    public TabListView(Context context0, AttributeSet attributeSet0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabListView tabListView0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Object object0) {
    }

    public Tab getSelectTab() {
    }

    public int getSelectedTabPosition() {
        return this.cql.getSelectedTabPosition();
    }

    private void initView() {

        class com.dji.industry.pandora.uikit.widget.cell.TabListView.1 implements OnTabSelectedListener {
            final TabListView cqp;

            com.dji.industry.pandora.uikit.widget.cell.TabListView.1() {
                TabListView.this = tabListView0;
                super();
            }

            @Override  // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
            public void onTabReselected(Tab tabLayout$Tab0) {
            }

            @Override  // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
            public void onTabSelected(Tab tabLayout$Tab0) {
            }

            @Override  // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
            public void onTabUnselected(Tab tabLayout$Tab0) {
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setAdapter(BaseAdapter baseAdapter0) {
        this.listView.setAdapter(baseAdapter0);
    }

    public void setListDefaultPos(int v) {
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener adapterView$OnItemClickListener0) {
    }

    public void setOnTabSelectedListener(OnTabSelectedListener tabLayout$OnTabSelectedListener0) {
    }

    public void setTabDefaultPos(int v) {
    }

    public void setTitle(String s) {
    }

    public void setViewListener(OnViewListener djiPopupWindow$OnViewListener0) {
    }
}

