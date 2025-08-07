package com.dji.industry.pandora.uikit.widget;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;

public abstract class FragmentPagerAdapter extends PagerAdapter {
    private static final boolean DEBUG;
    private static final String TAG;
    private final FragmentManager aqq;
    private FragmentTransaction aqr;
    private Fragment aqs;

    public FragmentPagerAdapter(FragmentManager fragmentManager0) {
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
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        if(this.aqr == null) {
            this.aqr = this.aqq.beginTransaction();
        }
        String s = FragmentPagerAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0.getId(), ((long)v));
        Object object0 = this.aqq.findFragmentByTag(s);
        if(object0 == null) {
            object0 = this.ac(v);
            this.aqr.add(viewGroup0.getId(), ((Fragment)object0), FragmentPagerAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0.getId(), ((long)v)));
        }
        else {
            this.aqr.attach(((Fragment)object0));
        }
        if(object0 != this.aqs) {
            ((Fragment)object0).setMenuVisibility(false);
            ((Fragment)object0).setUserVisibleHint(false);
        }
        return object0;
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable parcelable0, ClassLoader classLoader0) {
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
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
        return ((Fragment)object0).getView() == view0;
    }

    public abstract Fragment ac(int arg1);

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
    }

    public long getItemId(int v) {
    }
}

