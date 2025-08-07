package com.dji.industry.pilot.diagnostic.log.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.dji.industry.pilot.diagnostic.log.fragment.LogBaseFragment;
import java.util.List;

public class LogFragmentPagerAdapter extends FragmentPagerAdapter {
    private List dgs;
    private List dgt;
    private FragmentManager dgu;
    private LogBaseFragment dgv;
    private boolean dgw;
    private List dgx;

    public LogFragmentPagerAdapter(FragmentManager fragmentManager0, List list0, List list1) {
    }

    public void QQOO(List list0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    @Override  // androidx.fragment.app.FragmentPagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    @Override  // androidx.fragment.app.FragmentPagerAdapter
    public Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
    }

    @Override  // androidx.fragment.app.FragmentPagerAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    public LogBaseFragment amq() {
    }

    public void bY(boolean z) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public CharSequence cv(int v) {
        return (CharSequence)this.dgt.get(v);
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
    }

    @Override  // androidx.fragment.app.FragmentPagerAdapter
    public long getItemId(int v) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object object0) {
    }

    private long lK(int v) {
        return this.dgx == null || this.dgx.size() <= v ? ((long)v) : ((long)(((Long)this.dgx.get(v))));
    }
}

