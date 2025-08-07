package androidx.legacy.app;

import android.app.Fragment.SavedState;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;

public abstract class FragmentStatePagerAdapter extends PagerAdapter {
    private static final boolean DEBUG;
    private static final String TAG;
    private ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private ArrayList aoP;
    private final FragmentManager aqq;
    private FragmentTransaction aqr;
    private Fragment aqs;

    public FragmentStatePagerAdapter(FragmentManager fragmentManager0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public Parcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        Parcelable parcelable0;
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() > 0) {
            parcelable0 = new Bundle();
            Fragment.SavedState[] arr_fragment$SavedState = new Fragment.SavedState[this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size()];
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.toArray(arr_fragment$SavedState);
            ((Bundle)parcelable0).putParcelableArray("states", arr_fragment$SavedState);
        }
        else {
            parcelable0 = null;
        }
        for(int v = 0; v < this.aoP.size(); ++v) {
            Fragment fragment0 = (Fragment)this.aoP.get(v);
            if(fragment0 != null && (fragment0.isAdded())) {
                if(parcelable0 == null) {
                    parcelable0 = new Bundle();
                }
                this.aqq.putFragment(((Bundle)parcelable0), "f" + v, fragment0);
            }
        }
        return parcelable0;
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable parcelable0, ClassLoader classLoader0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
        if(this.aqr == null) {
            this.aqr = this.aqq.beginTransaction();
        }
        while(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() <= v) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.add(null);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.set(v, (((Fragment)object0).isAdded() ? this.aqq.saveFragmentInstanceState(((Fragment)object0)) : null));
        this.aoP.set(v, null);
        this.aqr.remove(((Fragment)object0));
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
    }

    @Deprecated
    public abstract Fragment ac(int arg1);
}

