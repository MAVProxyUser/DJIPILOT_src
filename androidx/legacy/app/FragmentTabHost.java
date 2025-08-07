package androidx.legacy.app;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View.BaseSavedState;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TabHost.OnTabChangeListener;
import android.widget.TabHost.TabContentFactory;
import android.widget.TabHost.TabSpec;
import android.widget.TabHost;
import java.util.ArrayList;

public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {
    static class DummyTabFactory implements TabHost.TabContentFactory {
        private final Context mContext;

        public DummyTabFactory(Context context0) {
        }

        @Override  // android.widget.TabHost$TabContentFactory
        public View createTabContent(String s) {
            View view0 = new View(this.mContext);
            view0.setMinimumWidth(0);
            view0.setMinimumHeight(0);
            return view0;
        }
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        String aoU;

        static {
        }

        SavedState(Parcel parcel0) {
        }

        SavedState(Parcelable parcelable0) {
        }

        @Override
        public String toString() {
        }

        @Override  // android.view.View$BaseSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeString(this.aoU);
        }

        final class androidx.legacy.app.FragmentTabHost.SavedState.1 implements Parcelable.Creator {
            public SavedState Wwwwwwwwwwwwwwwwww(Parcel parcel0) {
            }

            public SavedState[] ad(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.Wwwwwwwwwwwwwwwwww(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.ad(v);
            }
        }

    }

    static final class TabInfo {
        final Class aoV;
        final Bundle aoW;
        Fragment aqu;
        final String tag;

        TabInfo(String s, Class class0, Bundle bundle0) {
            this.tag = s;
            this.aoV = class0;
            this.aoW = bundle0;
        }
    }

    private FrameLayout aoQ;
    private TabHost.OnTabChangeListener aoR;
    private boolean aoT;
    private FragmentManager aqq;
    private TabInfo aqt;
    private final ArrayList cZ;
    private int mContainerId;
    private Context mContext;

    public FragmentTabHost(Context context0) {
    }

    public FragmentTabHost(Context context0, AttributeSet attributeSet0) {
    }

    private void Kkkkkkkkkkkkkkkk(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, new int[]{0x10100F3}, 0, 0);
        this.mContainerId = typedArray0.getResourceId(0, 0);
        typedArray0.recycle();
        super.setOnTabChangedListener(this);
    }

    private FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FragmentTransaction fragmentTransaction0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FragmentManager fragmentManager0) {
        this.Kkkkkkkkkkkkkkkk(context0);
        super.setup();
        this.mContext = context0;
        this.aqq = fragmentManager0;
        this.kt();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FragmentManager fragmentManager0, int v) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabHost.TabSpec tabHost$TabSpec0, Class class0, Bundle bundle0) {
        tabHost$TabSpec0.setContent(new DummyTabFactory(this.mContext));
        String s = tabHost$TabSpec0.getTag();
        TabInfo fragmentTabHost$TabInfo0 = new TabInfo(s, class0, bundle0);
        if(this.aoT) {
            fragmentTabHost$TabInfo0.aqu = this.aqq.findFragmentByTag(s);
            if(fragmentTabHost$TabInfo0.aqu != null && !fragmentTabHost$TabInfo0.aqu.isDetached()) {
                FragmentTransaction fragmentTransaction0 = this.aqq.beginTransaction();
                fragmentTransaction0.detach(fragmentTabHost$TabInfo0.aqu);
                fragmentTransaction0.commit();
            }
        }
        this.cZ.add(fragmentTabHost$TabInfo0);
        this.addTab(tabHost$TabSpec0);
    }

    private void kt() {
    }

    @Override  // android.view.ViewGroup
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String s = this.getCurrentTabTag();
        FragmentTransaction fragmentTransaction0 = null;
        for(int v = 0; v < this.cZ.size(); ++v) {
            TabInfo fragmentTabHost$TabInfo0 = (TabInfo)this.cZ.get(v);
            fragmentTabHost$TabInfo0.aqu = this.aqq.findFragmentByTag(fragmentTabHost$TabInfo0.tag);
            if(fragmentTabHost$TabInfo0.aqu != null && !fragmentTabHost$TabInfo0.aqu.isDetached()) {
                if(fragmentTabHost$TabInfo0.tag.equals(s)) {
                    this.aqt = fragmentTabHost$TabInfo0;
                }
                else {
                    if(fragmentTransaction0 == null) {
                        fragmentTransaction0 = this.aqq.beginTransaction();
                    }
                    fragmentTransaction0.detach(fragmentTabHost$TabInfo0.aqu);
                }
            }
        }
        this.aoT = true;
        FragmentTransaction fragmentTransaction1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, fragmentTransaction0);
        if(fragmentTransaction1 != null) {
            fragmentTransaction1.commit();
            this.aqq.executePendingTransactions();
        }
    }

    @Override  // android.view.ViewGroup
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.aoT = false;
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.widget.TabHost$OnTabChangeListener
    public void onTabChanged(String s) {
    }

    @Override  // android.widget.TabHost
    public void setOnTabChangedListener(TabHost.OnTabChangeListener tabHost$OnTabChangeListener0) {
    }

    @Override  // android.widget.TabHost
    public void setup() {
    }
}

