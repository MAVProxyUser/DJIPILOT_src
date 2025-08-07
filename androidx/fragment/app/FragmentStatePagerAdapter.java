package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;

public abstract class FragmentStatePagerAdapter extends PagerAdapter {
    private static final boolean DEBUG;
    private static final String TAG;
    private Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private final FragmentManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private ArrayList aoP;

    public FragmentStatePagerAdapter(FragmentManager fragmentManager0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
        Fragment fragment0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        if(((Fragment)object0) != fragment0) {
            if(fragment0 != null) {
                fragment0.setMenuVisibility(false);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setUserVisibleHint(false);
            }
            ((Fragment)object0).setMenuVisibility(true);
            ((Fragment)object0).setUserVisibleHint(true);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = (Fragment)object0;
        }
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public Parcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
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
            this.aoP.clear();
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
                int v1 = Integer.parseInt(s.substring(1));
                Fragment fragment0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Bundle)parcelable0), s);
                if(fragment0 != null) {
                    while(this.aoP.size() <= v1) {
                        this.aoP.add(null);
                    }
                    fragment0.setMenuVisibility(false);
                    this.aoP.set(v1, fragment0);
                    continue;
                }
                Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + s);
            }
        }
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
        if(viewGroup0.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.jY();
        }
        while(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() <= v) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.add(null);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.set(v, (((Fragment)object0).isAdded() ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwww(((Fragment)object0)) : null));
        this.aoP.set(v, null);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Fragment)object0));
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
    }
}

