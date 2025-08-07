package dji.ui.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import dji.ui.adapter.RecyclerAdapter.ChangeListener;
import dji.ui.adapter.RecyclerAdapter.KeyboardActionListener;
import dji.ui.adapter.RecyclerAdapter;
import dji.ui.internal.RecyclerListView;
import java.util.List;

public abstract class ListViewWidget extends OldFrameLayoutWidget implements ChangeListener, KeyboardActionListener, HeaderTitleClient {
    protected TextView mTitleView;
    private Animation mtA;
    private Animation mtB;
    private Animation mtC;
    protected String[] mtp;
    protected TypedArray mtq;
    public RecyclerListView mtv;
    public RecyclerAdapter mtw;
    protected int mtx;
    protected List mty;
    private Animation mtz;

    public ListViewWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$ChangeListener
    public void Illlllllllllllll(View view0, int v) {
    }

    protected void Kkkkkkkkk(int[] arr_v) {
    }

    @Override  // dji.ui.base.HeaderTitleClient
    public void Wwwwwwwwww(TextView textView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListViewWidget listViewWidget0) {
        if(listViewWidget0 != null) {
            listViewWidget0.setKeyIndex(this.keyIndex);
            listViewWidget0.Wwwwwwwwww(this.mTitleView);
            listViewWidget0.setLayoutParams(this.getLayoutParams());
            listViewWidget0.startAnimation(this.mtB);
            this.addView(listViewWidget0);
            if(this.mty.size() > 0) {
                ((View)this.mty.get(this.mty.size() - 1)).startAnimation(this.mtA);
                ((View)this.mty.get(this.mty.size() - 1)).setVisibility(4);
            }
            else {
                this.mtv.startAnimation(this.mtA);
                this.mtv.setVisibility(4);
            }
            this.mty.add(listViewWidget0);
            this.dYf();
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, TypedArray typedArray0) {
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$KeyboardActionListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, KeyEvent keyEvent0) {
    }

    protected void dYc() {
    }

    public void dYd() {
    }

    public boolean dYe() {
    }

    private void dYf() {
    }

    @Override  // dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
    }
}

