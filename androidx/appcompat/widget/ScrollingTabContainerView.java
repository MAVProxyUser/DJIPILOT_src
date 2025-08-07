package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.R.attr;
import androidx.appcompat.app.ActionBar.Tab;
import androidx.appcompat.view.ActionBarPolicy;

public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {
    class TabAdapter extends BaseAdapter {
        final ScrollingTabContainerView qt;

        TabAdapter(ScrollingTabContainerView scrollingTabContainerView0) {
        }

        @Override  // android.widget.Adapter
        public int getCount() {
            return this.qt.qi.getChildCount();
        }

        @Override  // android.widget.Adapter
        public Object getItem(int v) {
        }

        @Override  // android.widget.Adapter
        public long getItemId(int v) {
        }

        @Override  // android.widget.Adapter
        public View getView(int v, View view0, ViewGroup viewGroup0) {
        }
    }

    class TabClickListener implements View.OnClickListener {
        final ScrollingTabContainerView qt;

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }

    class TabView extends LinearLayout {
        private View dK;
        private ImageView mIconView;
        private TextView mTextView;
        final ScrollingTabContainerView qt;
        private final int[] qu;
        private Tab qv;

        public TabView(ScrollingTabContainerView scrollingTabContainerView0, Context context0, Tab actionBar$Tab0, boolean z) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0) {
        }

        public Tab Y() {
        }

        @Override  // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        }

        @Override  // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
            accessibilityNodeInfo0.setClassName(Tab.class.getName());
        }

        @Override  // android.widget.LinearLayout
        public void onMeasure(int v, int v1) {
        }

        @Override  // android.view.View
        public void setSelected(boolean z) {
        }

        public void update() {
        }
    }

    public class VisibilityAnimListener extends AnimatorListenerAdapter {
        private boolean jC;
        private int jD;
        final ScrollingTabContainerView qt;

        protected VisibilityAnimListener(ScrollingTabContainerView scrollingTabContainerView0) {
        }

        public VisibilityAnimListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimator viewPropertyAnimator0, int v) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationCancel(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationStart(Animator animator0) {
            this.qt.setVisibility(0);
            this.jC = false;
        }
    }

    private static final String TAG;
    private static final int jw;
    private int jz;
    Runnable qg;
    private TabClickListener qh;
    LinearLayoutCompat qi;
    private Spinner qj;
    private boolean qk;
    int ql;
    int qm;
    private int qn;
    protected ViewPropertyAnimator qo;
    protected final VisibilityAnimListener qp;
    private static final Interpolator qq;

    static {
    }

    public ScrollingTabContainerView(Context context0) {
        super(context0);
        this.qp = new VisibilityAnimListener(this);
        this.setHorizontalScrollBarEnabled(false);
        ActionBarPolicy actionBarPolicy0 = ActionBarPolicy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0);
        this.setContentHeight(actionBarPolicy0.O00());
        this.qm = actionBarPolicy0.OO000000000();
        this.qi = this.W();
        this.addView(this.qi, new ViewGroup.LayoutParams(-2, -1));
    }

    public void Illlllllllllllllll(int v) {
        ((TabView)this.qi.getChildAt(v)).update();
        Spinner spinner0 = this.qj;
        if(spinner0 != null) {
            ((TabAdapter)spinner0.getAdapter()).notifyDataSetChanged();
        }
        if(this.qk) {
            this.requestLayout();
        }
    }

    public void Kkkkkkkkk(int v) {
    }

    private boolean T() {
    }

    private void U() {
    }

    private boolean V() {
    }

    private LinearLayoutCompat W() {
        LinearLayoutCompat linearLayoutCompat0 = new LinearLayoutCompat(this.getContext(), null, attr.actionBarTabBarStyle);
        linearLayoutCompat0.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat0.setGravity(17);
        linearLayoutCompat0.setLayoutParams(new LayoutParams(-2, -1));
        return linearLayoutCompat0;
    }

    TabView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0, int v, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0, boolean z) {
        TabView scrollingTabContainerView$TabView0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionBar$Tab0, false);
        this.qi.addView(scrollingTabContainerView$TabView0, new LayoutParams(0, -1, 1.0f));
        Spinner spinner0 = this.qj;
        if(spinner0 != null) {
            ((TabAdapter)spinner0.getAdapter()).notifyDataSetChanged();
        }
        if(z) {
            scrollingTabContainerView$TabView0.setSelected(true);
        }
        if(this.qk) {
            this.requestLayout();
        }
    }

    private Spinner X() {
    }

    public void animateToTab(int v) {

        class androidx.appcompat.widget.ScrollingTabContainerView.1 implements Runnable {
            final View qr;
            final ScrollingTabContainerView qt;

            androidx.appcompat.widget.ScrollingTabContainerView.1(ScrollingTabContainerView scrollingTabContainerView0, View view0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable0 = this.qg;
        if(runnable0 != null) {
            this.post(runnable0);
        }
    }

    @Override  // android.view.View
    protected void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
    }

    @Override  // android.widget.HorizontalScrollView
    public void onMeasure(int v, int v1) {
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView0) {
    }

    public void removeAllTabs() {
    }

    public void removeTabAt(int v) {
    }

    public void setAllowCollapse(boolean z) {
    }

    public void setContentHeight(int v) {
        this.jz = v;
        this.requestLayout();
    }

    public void setTabSelected(int v) {
    }
}

