package com.dji.industry.pandora.uikit.widget.cell;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.dji.industry.pandora.R.drawable;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.dji.industry.pandora.uikit.widget.DjiPopupWindow.OnViewListener;
import com.dji.industry.pandora.uikit.widget.DjiPopupWindow;
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout.Tab;
import java.util.LinkedHashMap;

public class TabSpinnerCell extends DividerConstraintLayout implements OnViewListener, ITabSpinner {
    public interface OnTabListItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, View arg2, View arg3, int arg4, long arg5);

        void onTabSelected(Tab arg1);
    }

    protected TextView cpv;
    private int cqm;
    private int cqn;
    private DjiPopupWindow cqs;
    private TabListView cqt;
    private TabListAdapter cqu;
    private Object cqv;
    private LinkedHashMap cqw;
    private OnTabListItemClickListener cqx;
    protected TextView mContent;
    protected TextView mTitle;
    private Object tag;

    public TabSpinnerCell(Context context0) {
    }

    public TabSpinnerCell(Context context0, AttributeSet attributeSet0) {
    }

    public TabSpinnerCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void E(View view0) {
    }

    private void IIlllll(Object object0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.DjiPopupWindow$OnViewListener
    public void SU() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.DjiPopupWindow$OnViewListener
    public void SV() {
    }

    private void Tt() {
        this.cqt = new TabListView(this.getContext());
        this.cqt.setOnItemClickListener(new -..Lambda.TabSpinnerCell.UFRK1vcnrPrNnI6cI1R3CxcnNIo(this));
        this.cqt.setViewListener(this);
        this.cqt.setOnTabSelectedListener(new OnTabSelectedListener() {
            final TabSpinnerCell cqy;

            {
                TabSpinnerCell.this = tabSpinnerCell0;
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
        });
        this.cqs = new DjiPopupWindow(this.getContext());
        this.cqs.setAnchorView(this.mContent);
        this.cqs.av(true);
        this.cqs.setContentView(this.cqt);
        this.cqs.Kkkkkkkkk(this.getContext().getDrawable(drawable.spinner_drop_down_bg));
    }

    private void Tu() {
    }

    static OnTabListItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabSpinnerCell tabSpinnerCell0) {
        return tabSpinnerCell0.cqx;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdapterView adapterView0, View view0, int v, long v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabSpinnerCell tabSpinnerCell0, Object object0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.ITabSpinner
    public void Xxxx(int v, int v1) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.ITabSpinner
    public BaseAdapter getAdapter() {
    }

    public TabListAdapter getAdapter() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.ITabSpinner
    public LinkedHashMap getTabKeyValueMap() {
    }

    @Override  // android.view.View
    public Object getTag() {
    }

    private void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public static void lambda$UFRK1vcnrPrNnI6cI1R3CxcnNIo(TabSpinnerCell tabSpinnerCell0, AdapterView adapterView0, View view0, int v, long v1) {
        tabSpinnerCell0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(adapterView0, view0, v, v1);
    }

    public static void lambda$WhAmiZjz-u_uc7zlLW6X3YuCZTU(TabSpinnerCell tabSpinnerCell0) {
    }

    public static void lambda$znWbJC8IvuFHukc1KYAJPIi4ug0(TabSpinnerCell tabSpinnerCell0, View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.ITabSpinner
    public void setAdapter(BaseAdapter baseAdapter0) {
    }

    public void setAdapter(TabListAdapter tabListAdapter0) {
        this.cqu = tabListAdapter0;
        this.cqt.setAdapter(this.cqu);
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.ITabSpinner
    public void setContent(int v) {
    }

    public void setListItem(Object object0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.ITabSpinner
    public void setOnTabListItemClickListener(OnTabListItemClickListener tabSpinnerCell$OnTabListItemClickListener0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.ITabSpinner
    public void setTabKeyValueMap(LinkedHashMap linkedHashMap0) {
    }

    @Override  // android.view.View
    public void setTag(Object object0) {
    }
}

