package am.util.viewpager.adapter;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment.SavedState;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;

public abstract class FragmentRemovePagerAdapter extends PagerAdapter {
    private static final boolean DEBUG;
    private static final String TAG;
    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private final FragmentManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    static {
    }

    public FragmentRemovePagerAdapter(FragmentManager fragmentManager0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
        FragmentTransaction fragmentTransaction0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        if(fragmentTransaction0 != null) {
            fragmentTransaction0.commitNowAllowingStateLoss();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = null;
        }
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
        return "android:switcher:" + v + ":" + v1;
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public Parcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        Parcelable parcelable0;
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() > 0) {
            parcelable0 = new Bundle();
            SavedState[] arr_fragment$SavedState = new SavedState[this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size()];
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.toArray(arr_fragment$SavedState);
            ((Bundle)parcelable0).putParcelableArray("states", arr_fragment$SavedState);
        }
        else {
            parcelable0 = null;
        }
        int v = this.getCount();
        for(int v1 = 0; v1 < v; ++v1) {
            Fragment fragment0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Illllllllllllllllllllllllllll(FragmentRemovePagerAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww, ((long)v1)));
            if(fragment0 != null && (fragment0.isAdded())) {
                if(parcelable0 == null) {
                    parcelable0 = new Bundle();
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Bundle)parcelable0), "f" + ((long)v1), fragment0);
            }
        }
        return parcelable0;
    }

    public abstract Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1);

    @Override  // androidx.viewpager.widget.PagerAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable parcelable0, ClassLoader classLoader0) {
        if(parcelable0 != null) {
            ((Bundle)parcelable0).setClassLoader(classLoader0);
            Parcelable[] arr_parcelable = ((Bundle)parcelable0).getParcelableArray("states");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.clear();
            if(arr_parcelable != null) {
                for(int v = 0; v < arr_parcelable.length; ++v) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.add(((SavedState)arr_parcelable[v]));
                }
            }
            for(Object object0: ((Bundle)parcelable0).keySet()) {
                String s = (String)object0;
                if(!s.startsWith("f")) {
                    continue;
                }
                Fragment fragment0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Bundle)parcelable0), s);
                if(fragment0 != null) {
                    fragment0.setMenuVisibility(false);
                    continue;
                }
                Log.w(FragmentRemovePagerAdapter.TAG, "Bad fragment at key " + s);
            }
        }
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = viewGroup0.getId();
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.jY();
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Fragment)object0));
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
    }

    public long getItemId(int v) {
        return (long)v;
    }

    public void removeAll() {
    }
}

