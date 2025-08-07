package dji.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.utils.AnalyticsUtils;
import java.util.ArrayList;

public abstract class BaseFrameLayout extends FrameLayout implements TrackableWidget {
    protected static final String TAG;
    protected Context context;
    protected ArrayList mss;
    protected final float mst;
    protected final float msu;
    protected final int[] msv;
    protected final int[] msw;
    protected CompositeSubscription subscription;

    public BaseFrameLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseWidgetAppearances baseWidgetAppearances0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseWidgetAppearances baseWidgetAppearances0, View view0, Appearance appearance0, int v, int v1, int v2, int v3) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseWidgetAppearances baseWidgetAppearances0) {
    }

    public void dXS() {
    }

    protected void dXT() {
    }

    @Override  // dji.ui.base.TrackableWidget
    public boolean dXU() {
    }

    public float dXV() {
        BaseWidgetAppearances baseWidgetAppearances0 = this.getWidgetAppearances();
        return baseWidgetAppearances0 == null ? 1.0f : baseWidgetAppearances0.dXV();
    }

    protected abstract BaseWidgetAppearances getWidgetAppearances();

    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        BaseWidgetAppearances baseWidgetAppearances0 = this.getWidgetAppearances();
        if(baseWidgetAppearances0 != null) {
            LayoutInflater layoutInflater0 = LayoutInflater.from(context0);
            this.removeAllViews();
            View view0 = baseWidgetAppearances0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(layoutInflater0, this);
            if(view0 != null) {
                this.mss = new ArrayList();
                Appearance[] arr_appearance = baseWidgetAppearances0.ebE();
                for(int v1 = 0; v1 < arr_appearance.length; ++v1) {
                    View view1 = view0.findViewById(arr_appearance[v1].ebu());
                    this.mss.add(view1);
                }
            }
        }
        if(!this.isInEditMode()) {
            AnalyticsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.FrameLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }
}

