package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;

public abstract class FragmentPagerAdapter extends PagerAdapter {
    private static final boolean DEBUG;
    private static final String TAG;
    private Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private final FragmentManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    public FragmentPagerAdapter(FragmentManager fragmentManager0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = null;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = null;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = fragmentManager0;
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public Parcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        return null;
    }

    public abstract Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1);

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
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.jY();
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Fragment)object0));
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
        return ((Fragment)object0).getView() == view0;
    }

    public long getItemId(int v) {
    }
}

