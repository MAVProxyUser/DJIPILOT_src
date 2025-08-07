package com.dji.industry.pilot.flightbase.setting.perception;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniPerceptionMenuViewPager;
import com.dji.industry.pilot.flightbase.setting.omniperception.view.PerceptionExplanationRadarView;
import com.dji.industry.pilot.flightbase.setting.omniperception.view.PerceptionExplanationVisualView;
import com.google.android.material.tabs.TabLayout.TabLayoutOnPageChangeListener;
import com.google.android.material.tabs.TabLayout.ViewPagerOnTabSelectedListener;
import com.google.android.material.tabs.TabLayout;
import dji.keysdk.DJIKey;
import dji.keysdk.RadarKey;
import java.util.ArrayList;
import java.util.List;

public class PerceptionExplanationFragment extends MenuFragment implements KeyView {
    static class PerceptionExplanationAdapter extends PagerAdapter {
        private List ehw;

        public PerceptionExplanationAdapter(List list0) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
        }
    }

    private boolean drZ;
    private KeyPresenter drg;
    private final DJIKey dsi;
    private final List ehw;
    TabLayout mTabLayout;
    OmniPerceptionMenuViewPager mViewPager;

    public PerceptionExplanationFragment() {
        this.ehw = new ArrayList(2);
        this.dsi = RadarKey.create("Connection");
    }

    private void aHF() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.mTabLayout.addOnTabSelectedListener(new ViewPagerOnTabSelectedListener(this.mViewPager));
        this.mViewPager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new TabLayoutOnPageChangeListener(this.mTabLayout));
        PerceptionExplanationVisualView perceptionExplanationVisualView0 = new PerceptionExplanationVisualView(this.getContext());
        this.ehw.add(perceptionExplanationVisualView0);
        PerceptionExplanationRadarView perceptionExplanationRadarView0 = new PerceptionExplanationRadarView(this.getContext());
        this.ehw.add(perceptionExplanationRadarView0);
        this.mViewPager.setAdapter(new PerceptionExplanationAdapter(this.ehw));
        this.mViewPager.setScanScroll(false);
        return view0;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onStart() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

