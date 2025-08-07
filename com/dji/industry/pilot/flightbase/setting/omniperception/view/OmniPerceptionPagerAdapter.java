package com.dji.industry.pilot.flightbase.setting.omniperception.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.List;

public class OmniPerceptionPagerAdapter extends PagerAdapter {
    public List edM;

    public OmniPerceptionPagerAdapter(List list0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        Object object0 = this.getView(v);
        viewGroup0.addView(((View)object0));
        return object0;
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
        return view0 == object0;
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.edM.size();
    }

    private View getView(int v) {
    }
}

