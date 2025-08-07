package dji.ui.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ExpandableListView.OnGroupClickListener;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import dji.ui.R.layout;
import dji.ui.adapter.ExpandableListAdapter.OnSbChangedListener;
import dji.ui.adapter.ExpandableListAdapter;
import dji.ui.model.ExpandableChildListItem;
import dji.ui.model.ExpandableGroupListItem;
import java.util.Iterator;

public abstract class ExpandableListViewWidget extends OldFrameLayoutWidget implements HeaderTitleClient {
    protected ExpandableListView.OnGroupClickListener gTp;
    protected ExpandableListAdapter mtk;
    protected View.OnClickListener mtl;
    protected OnSbChangedListener mtm;
    public int mtn;
    public int mto;
    protected String[] mtp;
    protected TypedArray mtq;
    protected LinearLayout mtr;
    protected int[][] mts;
    protected ExpandableListView mtt;

    public ExpandableListViewWidget(Context context0) {
    }

    public ExpandableListViewWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ExpandableListViewWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Illlll(int v, int v1, int v2) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0, ExpandableChildListItem expandableChildListItem0) {
    }

    protected abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableListView arg1, View arg2, int arg3, long arg4);

    private void bhX() {

        class dji.ui.base.ExpandableListViewWidget.1 implements ExpandableListView.OnGroupClickListener {
            final ExpandableListViewWidget mtu;

            dji.ui.base.ExpandableListViewWidget.1() {
                ExpandableListViewWidget.this = expandableListViewWidget0;
                super();
            }

            @Override  // android.widget.ExpandableListView$OnGroupClickListener
            public boolean onGroupClick(ExpandableListView expandableListView0, View view0, int v, long v1) {
            }
        }


        class dji.ui.base.ExpandableListViewWidget.2 implements View.OnClickListener {
            final ExpandableListViewWidget mtu;

            dji.ui.base.ExpandableListViewWidget.2(ExpandableListViewWidget expandableListViewWidget0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class dji.ui.base.ExpandableListViewWidget.3 implements OnSbChangedListener {
            final ExpandableListViewWidget mtu;

            dji.ui.base.ExpandableListViewWidget.3(ExpandableListViewWidget expandableListViewWidget0) {
            }

            @Override  // dji.ui.adapter.ExpandableListAdapter$OnSbChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0, ExpandableChildListItem expandableChildListItem0) {
            }

            @Override  // dji.ui.adapter.ExpandableListAdapter$OnSbChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0, ExpandableChildListItem expandableChildListItem0) {
                this.mtu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(expandableGroupListItem0, expandableChildListItem0);
            }

            @Override  // dji.ui.adapter.ExpandableListAdapter$OnSbChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0, ExpandableChildListItem expandableChildListItem0, boolean z) {
            }
        }

    }

    public void dYa() {
    }

    public void dYb() {
        this.setEnabled(true);
        Iterator iterator0 = this.mtk.dXN().iterator();
    label_2:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            ((ExpandableGroupListItem)object0).enabled = true;
            Iterator iterator1 = ((ExpandableGroupListItem)object0).mLg.iterator();
            while(true) {
                if(!iterator1.hasNext()) {
                    continue label_2;
                }
                Object object1 = iterator1.next();
                ((ExpandableChildListItem)object1).enabled = true;
            }
        }
        this.mtk.notifyDataSetChanged();
    }

    protected void fr(Object object0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        ((LayoutInflater)context0.getSystemService("layout_inflater")).inflate(layout.widget_expandable_list_view, this);
        this.bhX();
    }

    protected boolean isGroupExpanded(int v) {
    }
}

