package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View.AccessibilityDelegate;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow.OnDismissListener;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.view.ActionProvider;

public class ActivityChooserView extends ViewGroup implements ActivityChooserModelClient {
    class ActivityChooserViewAdapter extends BaseAdapter {
        final ActivityChooserView mh;
        public static final int mi;
        public static final int mj;
        private static final int mk;
        private static final int ml;
        private static final int mm;
        private ActivityChooserModel mn;
        private int mo;
        private boolean mp;
        private boolean mq;
        private boolean mr;

        ActivityChooserViewAdapter(ActivityChooserView activityChooserView0) {
        }

        public boolean Cccccccc() {
            return this.mp;
        }

        public int Ccccccccc() {
        }

        public void Illllllllllllllllllllllllll(int v) {
            if(this.mo != v) {
                this.mo = v;
                this.notifyDataSetChanged();
            }
        }

        public void Wwwww(boolean z) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityChooserModel activityChooserModel0) {
        }

        public ResolveInfo Xx() {
        }

        public int Xxx() {
        }

        @Override  // android.widget.Adapter
        public int getCount() {
        }

        public ActivityChooserModel getDataModel() {
        }

        public int getHistorySize() {
        }

        @Override  // android.widget.Adapter
        public Object getItem(int v) {
        }

        @Override  // android.widget.Adapter
        public long getItemId(int v) {
        }

        @Override  // android.widget.BaseAdapter
        public int getItemViewType(int v) {
        }

        @Override  // android.widget.Adapter
        public View getView(int v, View view0, ViewGroup viewGroup0) {
        }

        @Override  // android.widget.BaseAdapter
        public int getViewTypeCount() {
        }
    }

    class Callbacks implements View.OnClickListener, View.OnLongClickListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener {
        final ActivityChooserView mh;

        Callbacks(ActivityChooserView activityChooserView0) {
        }

        private void Ccccccc() {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
            if(view0 == this.mh.lW) {
                this.mh.Zz();
                ResolveInfo resolveInfo0 = this.mh.lQ.Xx();
                Intent intent0 = this.mh.lQ.getDataModel().Kkk(this.mh.lQ.getDataModel().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resolveInfo0));
                if(intent0 == null) {
                    return;
                }
                intent0.addFlags(0x80000);
                this.mh.getContext().startActivity(intent0);
                return;
            }
            if(view0 == this.mh.lU) {
                this.mh.me = false;
                this.mh.Illlllllllllllllllllllllllll(this.mh.mf);
                return;
            }
            throw new IllegalArgumentException();
        }

        @Override  // android.widget.PopupWindow$OnDismissListener
        public void onDismiss() {
        }

        @Override  // android.widget.AdapterView$OnItemClickListener
        public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        }

        @Override  // android.view.View$OnLongClickListener
        public boolean onLongClick(View view0) {
        }
    }

    public static class InnerLayout extends LinearLayout {
        private static final int[] io;

        static {
        }

        public InnerLayout(Context context0, AttributeSet attributeSet0) {
        }
    }

    private static final String LOG_TAG;
    PopupWindow.OnDismissListener ie;
    final ActivityChooserViewAdapter lQ;
    private final Callbacks lR;
    private final View lS;
    private final Drawable lT;
    final FrameLayout lU;
    private final ImageView lV;
    final FrameLayout lW;
    private final ImageView lX;
    private final int lY;
    ActionProvider lZ;
    private boolean mIsAttachedToWindow;
    private final ViewTreeObserver.OnGlobalLayoutListener mOnGlobalLayoutListener;
    final DataSetObserver ma;
    private ListPopupWindow md;
    boolean me;
    int mf;
    private int mg;

    public ActivityChooserView(Context context0) {
    }

    public ActivityChooserView(Context context0, AttributeSet attributeSet0) {
    }

    public ActivityChooserView(Context context0, AttributeSet attributeSet0, int v) {

        class androidx.appcompat.widget.ActivityChooserView.3 extends View.AccessibilityDelegate {
            final ActivityChooserView mh;

            androidx.appcompat.widget.ActivityChooserView.3(ActivityChooserView activityChooserView0) {
            }

            @Override  // android.view.View$AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfo accessibilityNodeInfo0) {
            }
        }


        class androidx.appcompat.widget.ActivityChooserView.5 extends DataSetObserver {
            final ActivityChooserView mh;

            androidx.appcompat.widget.ActivityChooserView.5(ActivityChooserView activityChooserView0) {
            }

            @Override  // android.database.DataSetObserver
            public void onChanged() {
            }
        }


        class androidx.appcompat.widget.ActivityChooserView.4 extends ForwardingListener {
            final ActivityChooserView mh;

            androidx.appcompat.widget.ActivityChooserView.4(View view0) {
                ActivityChooserView.this = activityChooserView0;
                super(view0);
            }

            @Override  // androidx.appcompat.widget.ForwardingListener
            protected boolean Ssssssssss() {
            }

            @Override  // androidx.appcompat.widget.ForwardingListener
            public ShowableListMenu Sssssssssss() {
            }

            @Override  // androidx.appcompat.widget.ForwardingListener
            protected boolean Xxxxxxx() {
            }
        }

    }

    void Cccccccccc() {
    }

    public boolean Ccccccccccc() {
    }

    void Illlllllllllllllllllllllllll(int v) {
    }

    public boolean Zz() {
        if(this.Ccccccccccc()) {
            this.getListPopupWindow().dismiss();
            ViewTreeObserver viewTreeObserver0 = this.getViewTreeObserver();
            if(viewTreeObserver0.isAlive()) {
                viewTreeObserver0.removeGlobalOnLayoutListener(this.mOnGlobalLayoutListener);
            }
        }
        return true;
    }

    public boolean Zzz() {
    }

    public ActivityChooserModel getDataModel() {
    }

    ListPopupWindow getListPopupWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // androidx.appcompat.widget.ActivityChooserModel$ActivityChooserModelClient
    public void setActivityChooserModel(ActivityChooserModel activityChooserModel0) {
    }

    public void setDefaultActionButtonContentDescription(int v) {
    }

    public void setExpandActivityOverflowButtonContentDescription(int v) {
        String s = this.getContext().getString(v);
        this.lV.setContentDescription(s);
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable0) {
    }

    public void setInitialActivityCount(int v) {
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener popupWindow$OnDismissListener0) {
    }

    public void setProvider(ActionProvider actionProvider0) {
    }

    class androidx.appcompat.widget.ActivityChooserView.1 extends DataSetObserver {
        final ActivityChooserView mh;

        androidx.appcompat.widget.ActivityChooserView.1(ActivityChooserView activityChooserView0) {
        }

        @Override  // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            this.mh.lQ.notifyDataSetChanged();
        }

        @Override  // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }


    class androidx.appcompat.widget.ActivityChooserView.2 implements ViewTreeObserver.OnGlobalLayoutListener {
        final ActivityChooserView mh;

        androidx.appcompat.widget.ActivityChooserView.2(ActivityChooserView activityChooserView0) {
        }

        @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
        public void onGlobalLayout() {
        }
    }

}

