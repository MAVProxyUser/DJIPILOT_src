package com.dji.industry.pilot.missionflight.library.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.dji.industry.pilot.R.id;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

public final class CreateWaypointOnFlyGuideFragment extends DialogFragment {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final DialogFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
        }

        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppCompatActivity appCompatActivity0, String s) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(appCompatActivity0, "activity");
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "params");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CreateWaypointOnFlyGuideFragment.Companion.route.1.fzk).show(appCompatActivity0.getSupportFragmentManager(), "CreateWaypointOnFlyGuideFragment");
        }
    }

    public static final class GuideAdapter extends FragmentStatePagerAdapter {
        private final ArrayList fzl;

        public GuideAdapter(FragmentManager fragmentManager0) {
        }

        @Override  // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
        }

        public final ArrayList bmp() {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
        }
    }

    static final KProperty[] $$delegatedProperties;
    private HashMap dwb;
    private final Lazy fzh;
    private Function0 fzi;
    public static final Companion fzj;

    static {
        CreateWaypointOnFlyGuideFragment.$$delegatedProperties = new KProperty[]{Reflection.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyReference1Impl(Reflection.Illlllllll(CreateWaypointOnFlyGuideFragment.class), "adapter", "getAdapter()Lcom/dji/industry/pilot/missionflight/library/fragment/CreateWaypointOnFlyGuideFragment$GuideAdapter;"))};
        CreateWaypointOnFlyGuideFragment.fzj = new Companion(null);
    }

    public static final Function0 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CreateWaypointOnFlyGuideFragment createWaypointOnFlyGuideFragment0) {
        return createWaypointOnFlyGuideFragment0.fzi;
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CreateWaypointOnFlyGuideFragment createWaypointOnFlyGuideFragment0, Function0 function00) {
    }

    private final void amR() {
    }

    public void asT() {
        HashMap hashMap0 = this.dwb;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    private final GuideAdapter bmn() {
    }

    public View nc(int v) {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        ViewPager viewPager0 = (ViewPager)this.nc(id.vpWaypointGuide);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(viewPager0, "vpWaypointGuide");
        viewPager0.setAdapter(this.bmn());
        ((ViewPager)this.nc(id.vpWaypointGuide)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CreateWaypointOnFlyGuideFragment.onActivityCreated.1(this));
        ((TabLayout)this.nc(id.tabDots)).setupWithViewPager(((ViewPager)this.nc(id.vpWaypointGuide)));
        ((TextView)this.nc(id.btnFinishGuide)).setOnClickListener(new CreateWaypointOnFlyGuideFragment.onActivityCreated.2(this));
        ((TextView)this.nc(id.tvCancel)).setOnClickListener(new CreateWaypointOnFlyGuideFragment.onActivityCreated.3(this));
    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(layoutInflater0, "inflater");
        return layoutInflater0.inflate(0x7F0D0127, null);  // layout:fragment_create_waypoint_on_fly_guide
    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onDestroyView() {
    }
}

