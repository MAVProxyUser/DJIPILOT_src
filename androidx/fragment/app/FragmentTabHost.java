package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View.BaseSavedState;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TabHost.OnTabChangeListener;
import android.widget.TabHost.TabContentFactory;
import android.widget.TabHost.TabSpec;
import android.widget.TabHost;
import android.widget.TabWidget;
import java.util.ArrayList;

public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {
    static class DummyTabFactory implements TabHost.TabContentFactory {
        private final Context mContext;

        public DummyTabFactory(Context context0) {
        }

        @Override  // android.widget.TabHost$TabContentFactory
        public View createTabContent(String s) {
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
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.aoU + "}";
        }

        @Override  // android.view.View$BaseSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class androidx.fragment.app.FragmentTabHost.SavedState.1 implements Parcelable.Creator {
            public SavedState Wwwwwwwwwwwwwwwwwww(Parcel parcel0) {
            }

            public SavedState[] ab(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.Wwwwwwwwwwwwwwwwwww(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    static final class TabInfo {
        Fragment amS;
        final Class aoV;
        final Bundle aoW;
        final String tag;

        TabInfo(String s, Class class0, Bundle bundle0) {
        }
    }

    private FragmentManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private FrameLayout aoQ;
    private TabHost.OnTabChangeListener aoR;
    private TabInfo aoS;
    private boolean aoT;
    private final ArrayList cZ;
    private int mContainerId;
    private Context mContext;

    public FragmentTabHost(Context context0) {
    }

    public FragmentTabHost(Context context0, AttributeSet attributeSet0) {
    }

    private TabInfo Illlllllllllllllllllllllllll(String s) {
    }

    private void Kkkkkkkkkkkkkkkk(Context context0) {
        if(this.findViewById(0x1020013) == null) {
            LinearLayout linearLayout0 = new LinearLayout(context0);
            linearLayout0.setOrientation(1);
            this.addView(linearLayout0, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget0 = new TabWidget(context0);
            tabWidget0.setId(0x1020013);
            tabWidget0.setOrientation(0);
            linearLayout0.addView(tabWidget0, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout0 = new FrameLayout(context0);
            frameLayout0.setId(0x1020011);
            linearLayout0.addView(frameLayout0, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout1 = new FrameLayout(context0);
            this.aoQ = frameLayout1;
            this.aoQ.setId(this.mContainerId);
            linearLayout0.addView(frameLayout1, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    private FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FragmentTransaction fragmentTransaction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FragmentManager fragmentManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FragmentManager fragmentManager0, int v) {
        this.Kkkkkkkkkkkkkkkk(context0);
        super.setup();
        this.mContext = context0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = fragmentManager0;
        this.mContainerId = v;
        this.kt();
        this.aoQ.setId(v);
        if(this.getId() == -1) {
            this.setId(0x1020012);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabHost.TabSpec tabHost$TabSpec0, Class class0, Bundle bundle0) {
    }

    private void kt() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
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

