package com.dji.industry.pilot.flightbase.setting.omniperception;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniCommonMenuView;
import com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniHorizontalMenuView;
import com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniPerceptionMenuViewPager;
import com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniPerceptionPagerAdapter;
import com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniVerticalDownMenuView;
import com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniVerticalUpMenuView;
import com.google.android.material.tabs.TabLayout.TabLayoutOnPageChangeListener;
import com.google.android.material.tabs.TabLayout.ViewPagerOnTabSelectedListener;
import com.google.android.material.tabs.TabLayout;
import dji.keysdk.DJIKey;
import java.util.ArrayList;
import java.util.List;

public class OmniPerceptionMenuFragment extends MenuFragment implements KeyView, View, OnClickSpanListener {
    private KeyPresenter drg;
    Presenter edK;
    private OmniPerceptionPagerAdapter edL;
    private final List edM;
    TabLayout mTabLayout;
    OmniPerceptionMenuViewPager mViewPager;

    public OmniPerceptionMenuFragment() {
        this.edM = new ArrayList(4);
    }

    private void EC() {
        this.mViewPager.setOffscreenPageLimit(2);
        this.mTabLayout.addOnTabSelectedListener(new ViewPagerOnTabSelectedListener(this.mViewPager));
        this.mViewPager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new TabLayoutOnPageChangeListener(this.mTabLayout));
        OmniVerticalUpMenuView omniVerticalUpMenuView0 = new OmniVerticalUpMenuView(this.getContext(), this.edK);
        OmniVerticalDownMenuView omniVerticalDownMenuView0 = new OmniVerticalDownMenuView(this.getContext(), this.edK);
        OmniHorizontalMenuView omniHorizontalMenuView0 = new OmniHorizontalMenuView(this.getContext(), this.edK);
        omniVerticalUpMenuView0.setSpanListener(this);
        omniVerticalDownMenuView0.setSpanListener(this);
        omniHorizontalMenuView0.setSpanListener(this);
        this.edM.add(omniHorizontalMenuView0);
        this.edM.add(omniVerticalUpMenuView0);
        this.edM.add(omniVerticalDownMenuView0);
        OmniCommonMenuView omniCommonMenuView0 = new OmniCommonMenuView(this.getContext(), this.edK);
        this.edM.add(omniCommonMenuView0);
        this.edL = new OmniPerceptionPagerAdapter(this.edM);
        this.mViewPager.setAdapter(this.edL);
        this.mViewPager.setScanScroll(false);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OnClickSpanListener
    public void aHA() {
    }

    private void ajs() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        DaggerOmniPerceptionMenuComponent.aHh().Wwwwww(this.UI().getAppComponent()).Wwwwwwwwwwwwwwwwwww(this.UI().getActivityModule()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OmniPerceptionMenuModule(this)).aHi().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onResume() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

